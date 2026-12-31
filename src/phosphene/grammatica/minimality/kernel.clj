(ns phosphene.grammatica.minimality.kernel
  "Minimal Formal Kernel of Minimality: M0 (Bare Binary) and M1 (Fourfold Bilattice Lift).
   Provides structural intervention predicates int-node?, domain partitioning,
   witness-carrying evaluation Omega_M0 and Omega_M1, and conservative extension theorems."
  (:refer-clojure :exclude [int?])
  (:require [clojure.spec.alpha :as s]
            [phosphene.grammatica.minimality.bilattice :as bi]))

;; ============================================================================
;; 1. STRUCTURAL COMMAND & THREE-TUPLE INTERVENTION PREDICATES
;; ============================================================================

(s/def :min/node keyword?)
(s/def :min/nodes (s/coll-of :min/node :kind set?))
(s/def :min/kind keyword?)
(s/def :min/kinds (s/coll-of :min/kind :kind set?))

;; Command relation C subset of V x V
(s/def :min/command-pair (s/tuple :min/node :min/node))
(s/def :min/command (s/coll-of :min/command-pair :kind set?))

(defn irreflexive?
  "Checks axiom Ax-C1: forall x in V, not C(x, x)."
  [v c]
  (every? (fn [x] (not (contains? c [x x]))) v))

(defn int?
  "Structural Intervention Predicate Int(z; x, y):
   z != x and z != y and C(z, y) and not C(z, x).
   Reads: z commands origin y without commanding target x."
  [c z x y]
  (and (not= z x)
       (not= z y)
       (contains? c [z y])
       (not (contains? c [z x]))))

(defn intervention-domain
  "The intervention domain I(x, y) = { z in V | Int(z; x, y) }."
  [v c x y]
  (set (filter (fn [z] (int? c z x y)) v)))

;; ============================================================================
;; 2. BARE BINARY KERNEL (M0)
;; ============================================================================

(s/def :m0/comp (s/fspec :args (s/cat :node :min/node :kind :min/kind)
                        :ret  :val/v2))

(s/def :m0/structure
  (s/and (s/keys :req-un [:min/nodes :min/command :min/kinds :m0/comp])
         (fn [{:keys [nodes command]}] (irreflexive? nodes command))))

(defn blockers-0
  "Binary blocker witness set: Block_0(x, y, k) = { z in I(x, y) | Comp(z, k) = 1 }."
  [m x y k]
  (let [int-domain (intervention-domain (:nodes m) (:command m) x y)]
    (set (filter (fn [z] (= :v/one ((:comp m) z k))) int-domain))))

(defn eval-0
  "Proof-carrying evaluation for M0:
   Returns witness with status :status/no-command, :status/admissible, or :status/blocked."
  [m x y k]
  (let [c (:command m)
        cmd? (contains? c [x y])]
    (if (not cmd?)
      {:witness/status :status/no-command
       :witness/command? false
       :witness/blockers #{}}
      (let [blks (blockers-0 m x y k)]
        (if (empty? blks)
          {:witness/status :status/admissible
           :witness/command? true
           :witness/blockers #{}}
          {:witness/status :status/blocked
           :witness/command? true
           :witness/blockers blks})))))

;; ============================================================================
;; 3. FOURFOLD BILATTICE LIFT (M1)
;; ============================================================================

(s/def :m1/comp4 (s/fspec :args (s/cat :node :min/node :kind :min/kind)
                          :ret  :val/v4))

(s/def :m1/structure
  (s/and (s/keys :req-un [:min/nodes :min/command :min/kinds :m1/comp4])
         (fn [{:keys [nodes command]}] (irreflexive? nodes command))))

(s/def :witness.m1/record
  (s/keys :req-un [:witness/command?
                   :witness/val4
                   :witness/b1
                   :witness/b0
                   :witness/bbot
                   :witness/btop]))

(defn eval-1
  "Proof-carrying fourfold evaluation for M1.
   Computes fourfold partition I(x, y) = B_1 U B_0 U B_bot U B_top
   and aggregates global admissibility Adm_4 = /\\^t not_t Comp_4(z, k)."
  [m x y k]
  (let [c (:command m)
        cmd? (contains? c [x y])]
    (if (not cmd?)
      {:witness/command? false
       :witness/val4 :v/zero
       :witness/b1 #{}
       :witness/b0 #{}
       :witness/bbot #{}
       :witness/btop #{}}
      (let [int-nodes (intervention-domain (:nodes m) c x y)
            comp4 (:comp4 m)
            part (group-by (fn [z] (comp4 z k)) int-nodes)
            b1   (set (get part :v/one #{}))
            b0   (set (get part :v/zero #{}))
            bbot (set (get part :v/bot #{}))
            btop (set (get part :v/top #{}))
            val4 (reduce (fn [acc z]
                           (bi/meet-t acc (bi/neg-t (comp4 z k))))
                         :v/one
                         int-nodes)]
        {:witness/command? true
         :witness/val4 val4
         :witness/b1 b1
         :witness/b0 b0
         :witness/bbot bbot
         :witness/btop btop}))))

(defn lift-m0->m1
  "Lifts a binary M0 structure into an M1 structure via canonical embedding iota."
  [m0]
  {:nodes (:nodes m0)
   :command (:command m0)
   :kinds (:kinds m0)
   :comp4 (fn [z k] (bi/iota-2->4 ((:comp m0) z k)))})
