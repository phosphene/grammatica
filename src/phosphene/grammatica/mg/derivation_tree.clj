(ns phosphene.grammatica.mg.derivation-tree
  "Formal Specifications for Minimalist Grammar Derivation Trees and the Salvati SMC Bound.

   Grounded in Berwick & Stabler (2019, Chapter 1), Kobele et al. (2007),
   Michaelis (1998, 2001), Harkema (2001), and Salvati (2011).

   This namespace models the formal properties established in the close read:
     1. Derivation Trees vs Derived Trees: Derivation trees are regular tree languages
        over the alphabet Sigma_der = Lex U {merge, move}.
     2. The Shortest Move Constraint (SMC) as a Workspace Capacity Bound:
        |{alpha in moving | first(alpha) = -f}| <= 1.
     3. The Salvati Complexity Invariant:
        Derivations adhering to SMC inhabit Mildly Context-Sensitive Languages (LCFRS/MCFG)
        with polynomial parsing time. Relaxing SMC causes non-elementary MELL intractability.
     4. Tree Yield & Evaluation Homomorphism: Mapping derivation trees to surface strings."
  (:require [clojure.spec.alpha :as s]
            [clojure.string :as str]
            [phosphene.grammatica.core :as gram]
            [phosphene.grammatica.mg.core :as mg]))

;; ============================================================================
;; 1. DERIVATION TREE NODE SIGNATURES (Sigma_der = Lex U {merge, move})
;; ============================================================================
;; In an MG, the derivation tree (the true AST) is composed of:
;;   - Leaf nodes: Lexical items from Lex
;;   - Binary internal nodes: :merge (Merge operation)
;;   - Unary internal nodes: :move (Move operation)

(s/def :mg.tree/op #{:lex :merge :move})

;; Lexical leaf node
(s/def :mg.tree/token string?)
(s/def :mg.tree/features (s/coll-of :mg/feature :kind vector?))

(s/def :mg.tree/leaf
  (s/keys :req [:mg.tree/op :mg.tree/token :mg.tree/features]))

;; Binary Merge node (recursive structure checked via map?/spec)
(s/def :mg.tree/left (s/or :node (s/spec (fn [n] (s/valid? :mg.tree/node n)))))
(s/def :mg.tree/right (s/or :node (s/spec (fn [n] (s/valid? :mg.tree/node n)))))

(s/def :mg.tree/merge-node
  (s/keys :req [:mg.tree/op :mg.tree/left :mg.tree/right]))

;; Unary Move node
(s/def :mg.tree/child (s/or :node (s/spec (fn [n] (s/valid? :mg.tree/node n)))))
(s/def :mg.tree/licensor :mg.feature/licensor)

(s/def :mg.tree/move-node
  (s/keys :req [:mg.tree/op :mg.tree/child]
          :opt [:mg.tree/licensor]))

(s/def :mg.tree/node
  (s/or :leaf  :mg.tree/leaf
        :merge :mg.tree/merge-node
        :move  :mg.tree/move-node))

;; ============================================================================
;; 2. DERIVATION TREE CONSTRUCTORS
;; ============================================================================

(defn dtree-lex
  "Constructs a lexical leaf node in an MG derivation tree."
  [token features]
  {:mg.tree/op :lex
   :mg.tree/token token
   :mg.tree/features (vec features)})

(defn dtree-merge
  "Constructs a binary Merge node in an MG derivation tree."
  [left right]
  {:mg.tree/op :merge
   :mg.tree/left left
   :mg.tree/right right})

(defn dtree-move
  "Constructs a unary Move node in an MG derivation tree."
  ([child]
   (dtree-move child nil))
  ([child licensor]
   (cond-> {:mg.tree/op :move
            :mg.tree/child child}
     licensor (assoc :mg.tree/licensor licensor))))

;; ============================================================================
;; 3. SMC INVARIANT & THE SALVATI COMPLEXITY REGIME SPECIFICATION
;; ============================================================================

(s/def :mg.smc/status #{:smc-satisfied :smc-violated})
(s/def :mg.smc/max-moving-chains nat-int?)

;; The workspace moving-chain profile across a derivation step.
(s/def :mg.smc/conflicting-features (s/coll-of keyword? :kind vector?))

(s/def :mg.smc/profile
  (s/keys :req [:mg.smc/status
                :mg.smc/max-moving-chains]
          :opt [:mg.smc/conflicting-features]))

(defn moving-chains-profile
  "Evaluates moving chains under the Shortest Move Constraint.
   Returns a profile specifying whether SMC is preserved, the peak chain count,
   and any conflicting licensee features."
  [moving-chains]
  (let [leading-features (map (comp mg/base-feature first :gamma) moving-chains)
        freqs (frequencies leading-features)
        conflicts (vec (keep (fn [[feat cnt]] (when (> cnt 1) feat)) freqs))
        satisfied? (empty? conflicts)]
    {:mg.smc/status (if satisfied? :smc-satisfied :smc-violated)
     :mg.smc/max-moving-chains (count moving-chains)
     :mg.smc/conflicting-features conflicts}))

;; The theoretical complexity class of an MG language under Stabler / Salvati:
;;   :mildly-context-sensitive - When SMC holds: L(MG) = LCFRS = MCFG (polynomial parsing).
;;   :mell-intractable         - When SMC is removed: complexity becomes equivalent to
;;                              provability in Multiplicative Exponential Linear Logic (MELL).
(s/def :mg.salvati/complexity-regime
  #{:mildly-context-sensitive :mell-intractable})

(defn complexity-regime
  "Returns the language-theoretic complexity regime dictated by the presence of SMC.
   
   Theorem (Salvati 2011; Berwick & Stabler 2019, p. 22):
     If SMC is satisfied, the language is mildly context-sensitive (MCFG/LCFRS)
     with polynomial-time parsing. If SMC is violated/removed, parsing is intractable
     (MELL provability)."
  [smc-enforced?]
  (if smc-enforced?
    :mildly-context-sensitive
    :mell-intractable))

;; ============================================================================
;; 4. EVALUATION HOMOMORPHISM (Derivation Tree -> Expression / Surface String)
;; ============================================================================

(defn eval-dtree
  "Recursively evaluates an MG derivation tree into an MG expression.
   Applies lexical lookup, mg-merge, and mg-move.
   Returns an MG expression or nil if any step is illicit or violates SMC."
  [dtree]
  (when dtree
    (case (:mg.tree/op dtree)
      :lex
      (mg/make-lex (:mg.tree/token dtree) (:mg.tree/features dtree))

      :merge
      (let [left-expr (eval-dtree (:mg.tree/left dtree))
            right-expr (eval-dtree (:mg.tree/right dtree))]
        (when (and left-expr right-expr)
          (mg/mg-merge left-expr right-expr)))

      :move
      (let [child-expr (eval-dtree (:mg.tree/child dtree))]
        (when child-expr
          (mg/mg-move child-expr)))

      nil)))

(defn dtree-yield
  "Extracts the surface string yield from a derivation tree.
   Returns the string if the derivation converges to target-cat, else nil."
  [dtree target-cat]
  (when-let [expr (eval-dtree dtree)]
    (when (mg/mg-converged? expr target-cat)
      (:str (mg/get-head expr)))))

;; ============================================================================
;; 5. TRIPARTITE SPECIFICATION CONTRACTS (s/fdef)
;; ============================================================================

(s/fdef eval-dtree
  :args (s/cat :dtree :mg.tree/node)
  :ret  (s/nilable :mg/expression)
  :fn   (fn [{:keys [ret]}]
          (if (nil? ret)
            true
            ;; Invariant: Evaluated expression must satisfy the SMC invariant
            (s/valid? :mg/smc-moving (:moving ret)))))

(s/fdef moving-chains-profile
  :args (s/cat :moving-chains :mg/moving)
  :ret  :mg.smc/profile
  :fn   (fn [{:keys [args ret]}]
          ;; Invariant: status is :smc-satisfied iff conflicting-features is empty
          (= (= :smc-satisfied (:mg.smc/status ret))
             (empty? (:mg.smc/conflicting-features ret)))))
