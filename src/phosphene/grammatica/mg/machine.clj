(ns phosphene.grammatica.mg.machine
  "Fong & Ginsburg (2019, Chapter 2) Minimalist Machine Architecture.
   Formalizes the tripartite machine state M = (SO, K, LIs), fundamental operations
   (ESM, ISM, EPM), stack non-deletion semantics, and the locally deterministic
   decision procedure P."
  (:require [clojure.spec.alpha :as s]
            [clojure.string :as str]
            [phosphene.grammatica.core :as gram]))

;; ============================================================================
;; 1. SYNTACTIC OBJECT (SO) SPECIFICATIONS
;; ============================================================================

(s/def :so/kind #{:leaf :set :pair})
(s/def :so/label keyword?)
(s/def :so/features (s/coll-of keyword? :kind set?))
(s/def :so/token (s/nilable string?))

;; Set Merge object: {alpha, beta} (symmetric)
;; Pair Merge object: <alpha, beta> (asymmetric adjunct-head pair)
(s/def :so/first (s/or :node (s/spec (fn [n] (s/valid? :so/object n)))))
(s/def :so/second (s/or :node (s/spec (fn [n] (s/valid? :so/object n)))))

(s/def :so/object
  (s/keys :req [:so/kind :so/label :so/features]
          :opt [:so/token :so/first :so/second]))

(defn make-leaf
  "Constructs a lexical leaf syntactic object."
  [token label features]
  {:so/kind :leaf
   :so/token token
   :so/label label
   :so/features (set features)})

(defn set-merge
  "External or Internal Set Merge: forms symmetric {alpha, beta} labeled by head."
  [alpha beta head-label]
  {:so/kind :set
   :so/label head-label
   :so/features (:so/features (if (= (:so/label alpha) head-label) alpha beta))
   :so/first alpha
   :so/second beta})

(defn pair-merge
  "External Pair Merge: forms asymmetric <adjunct, head> labeled by head."
  [adjunct head]
  {:so/kind :pair
   :so/label (:so/label head)
   :so/features (:so/features head)
   :so/first adjunct
   :so/second head})

;; ============================================================================
;; 2. TRIPARTITE MACHINE STATE M = (SO, K, LIs)
;; ============================================================================

;; K: Unvalued feature (!F) stack
(s/def :machine/k-stack (s/coll-of :so/object :kind vector?))

;; LIs: Ordered input stream of lexical items
(s/def :machine/lis (s/coll-of :so/object :kind vector?))

;; Full Machine State
(s/def :machine/state
  (s/keys :req [:machine/so :machine/k-stack :machine/lis]))

(defn make-machine-state
  "Constructs an initial machine state (SO, K, LIs)."
  [initial-so lis]
  {:machine/so initial-so
   :machine/k-stack (if (some #(str/starts-with? (name %) "!") (:so/features initial-so))
                      [initial-so]
                      [])
   :machine/lis (vec lis)})

;; ============================================================================
;; 3. FUNDAMENTAL MACHINE OPERATIONS (ESM, ISM, EPM)
;; ============================================================================

(s/def :machine/op #{:esm :ism :epm :halt :crash})

(defn has-unvalued-feature?
  "Returns true if the syntactic object possesses an unvalued feature (!F)."
  [so]
  (boolean (some #(str/starts-with? (name %) "!") (:so/features so))))

(defn apply-esm
  "External Set Merge: (alpha, K, [H | rest]) |-> ({alpha, H}, K', rest).
   K' = push alpha onto K if alpha has !F, else K."
  [state label]
  (when-let [h (first (:machine/lis state))]
    (let [so (:machine/so state)
          k (:machine/k-stack state)
          new-k (if (has-unvalued-feature? so) (conj k so) k)
          new-so (set-merge so h label)]
      {:machine/so new-so
       :machine/k-stack new-k
       :machine/lis (subvec (:machine/lis state) 1)})))

(defn apply-ism
  "Internal Set Merge: (alpha, K, rest) |-> ({beta, alpha}, K, rest) where beta in K.
   Stack non-deletion invariant: stack elements are not deleted when valued.
   Discharges the probe feature on the head."
  [state pred label]
  (let [k (:machine/k-stack state)
        beta (first (filter pred k))]
    (when beta
      (let [so (:machine/so state)
            discharged-features (disj (:so/features so) :probe-wh)
            new-so (assoc (set-merge beta so label) :so/features discharged-features)]
        {:machine/so new-so
         :machine/k-stack k ;; Stack preserved per Fong & Ginsburg (p. 40)
         :machine/lis (:machine/lis state)}))))

(defn apply-epm
  "External Pair Merge (Adjunction): (alpha, K, [H | rest]) |-> (<H, alpha>, K, rest)."
  [state]
  (when-let [h (first (:machine/lis state))]
    {:machine/so (pair-merge h (:machine/so state))
     :machine/k-stack (:machine/k-stack state)
     :machine/lis (subvec (:machine/lis state) 1)}))

;; ============================================================================
;; 4. DECISION PROCEDURE P & TRANSITION EVALUATOR
;; ============================================================================

(defn default-decision-procedure
  "A minimal decision procedure P deciding locally on state alone.
   Selects ISM if head probes an unvalued feature matching K stack;
   selects EPM if next LI is marked as adjunct;
   selects ESM if next LI is available;
   halts when LIs empty and no unvalued features remain."
  [state]
  (let [so (:machine/so state)
        lis (:machine/lis state)
        k (:machine/k-stack state)]
    (cond
      ;; Internal Merge probe
      (and (seq k) (contains? (:so/features so) :probe-wh))
      :ism

      ;; External Pair Merge (adjunct check)
      (and (seq lis) (contains? (:so/features (first lis)) :adjunct))
      :epm

      ;; External Set Merge
      (seq lis)
      :esm

      ;; Convergence termination check
      (and (empty? lis) (not (has-unvalued-feature? so)))
      :halt

      :else
      :crash)))

(defn step
  "Executes a single step of the Minimalist Machine under decision procedure P."
  ([state]
   (step state default-decision-procedure))
  ([state p]
   (let [action (p state)]
     (case action
       :esm   (apply-esm state (:so/label (or (first (:machine/lis state)) (:machine/so state))))
       :epm   (apply-epm state)
       :ism   (apply-ism state (fn [b] (contains? (:so/features b) :!wh)) (:so/label (:machine/so state)))
       :halt  (assoc state :machine/halted true)
       :crash (assoc state :machine/crashed true :machine/reason :crash-unresolvable-state)))))

(defn run-machine
  "Runs the Minimalist Machine until halt or crash (bounded by max-steps)."
  ([state]
   (run-machine state default-decision-procedure 20))
  ([state p max-steps]
   (loop [curr state
          steps 0]
     (cond
       (:machine/halted curr)  curr
       (:machine/crashed curr) curr
       (>= steps max-steps)    (assoc curr :machine/crashed true :machine/reason :max-steps-exceeded)
       :else                   (recur (step curr p) (inc steps))))))

;; ============================================================================
;; 5. TRIPARTITE FUNCTION CONTRACTS (s/fdef)
;; ============================================================================

(s/fdef make-machine-state
  :args (s/cat :initial-so :so/object :lis (s/coll-of :so/object))
  :ret  :machine/state)

(s/fdef apply-esm
  :args (s/cat :state :machine/state :label keyword?)
  :ret  (s/nilable :machine/state))

(s/fdef apply-epm
  :args (s/cat :state :machine/state)
  :ret  (s/nilable :machine/state))
