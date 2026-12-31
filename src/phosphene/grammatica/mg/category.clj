(ns phosphene.grammatica.mg.category
  "Derivational Structure, Category Projection, and Finite-State Regularity.
   Formalizes Kobele (2019, Section 5.2.2) and Michaelis (2001):
     1. Category Projection cat(e) := pi_2(phi_1), ..., pi_2(phi_i) = [delta_1, ..., delta_i].
     2. Functionality of cat(op): Applicability of Select, Merge, Move is completely
        determined by category sequences alone, independent of phonetic strings.
     3. Monotonic feature non-growth: |delta'| <= |delta| under all operations.
     4. Finite state space: Upper bound on unchecked features = k * n
        where k = |Feat| and n = max lexical bundle length.
     5. Derivation tree regular automaton transition table."
  (:require [clojure.spec.alpha :as s]
            [phosphene.grammatica.mg.chain :as chain]))

;; ============================================================================
;; 1. CATEGORY PROJECTION SPECIFICATIONS
;; ============================================================================

;; A category c is a sequence of feature bundles [delta_1, ..., delta_i]
(s/def :cat/bundle :chain/delta)
(s/def :cat/category (s/coll-of :cat/bundle :kind vector? :min-count 1))

(defn cat-of
  "Category projection function cat(e) := [pi_2(phi_1), ..., pi_2(phi_i)].
   Extracts the sequence of feature bundles from an expression."
  [expr]
  (mapv :delta expr))

(defn total-unchecked-features
  "Counts total number of unchecked features in category c."
  [cat]
  (reduce + 0 (map count cat)))

;; ============================================================================
;; 2. UPPER BOUND CAPACITY INVARIANTS (Salvati 2011, Footnote 6)
;; ============================================================================

(defn smc-max-unchecked-bound
  "Computes the theoretical Salvati/Michaelis upper bound on unchecked features:
   bound = k * n
   where k = |Feat| and n = max lexical bundle length."
  [k-features n-max-lex-bundle]
  (* k-features n-max-lex-bundle))

(defn satisfies-capacity-bound?
  "Verifies that category c does not exceed the theoretical SMC capacity bound."
  [cat k-features n-max-lex-bundle]
  (let [bound (smc-max-unchecked-bound k-features n-max-lex-bundle)
        actual (total-unchecked-features cat)]
    (and (<= (count cat) (inc k-features))
         (<= actual bound))))

;; ============================================================================
;; 3. FUNCTIONALITY OF cat(op): ABSTRACT CATEGORY DEDUCTIONS
;; ============================================================================

(defn cat-smc?
  "SMC predicate defined purely over categories [delta_1, delta_2, ...].
   Moving bundles delta_2 ... delta_i must have pairwise distinct leading features."
  [cat]
  (let [moving-deltas (rest cat)
        leading (map first moving-deltas)]
    (= (count leading) (count (set leading)))))

(defn cat-merge-1
  "Abstract category transition for Merge_1:
   cat([<u, =x gamma>, ...]) x cat([<v, x>, ...]) -> cat([<uv, gamma>, ...])."
  [c1 c2]
  (when (and (seq c1) (seq c2))
    (let [delta1 (first c1)
          delta2 (first c2)
          [f1 & gamma] delta1]
      (when (and (s/valid? :chain.feature/selector f1)
                 (= 1 (count delta2))
                 (= (chain/base-feat f1) (chain/base-feat (first delta2))))
        (let [res (into [(vec gamma)] (concat (rest c1) (rest c2)))]
          (when (cat-smc? res)
            res))))))

(defn cat-merge-2
  "Abstract category transition for Merge_2:
   Extracts second category as a moving bundle."
  [c1 c2]
  (when (and (seq c1) (seq c2))
    (let [delta1 (first c1)
          delta2 (first c2)
          [f1 & gamma] delta1
          [f2 & rem2] delta2]
      (when (and (s/valid? :chain.feature/selector f1)
                 (s/valid? :chain.feature/category f2)
                 (seq rem2)
                 (= (chain/base-feat f1) (chain/base-feat f2)))
        (let [res (vec (concat [(vec gamma)] (rest c1) [(vec rem2)] (rest c2)))]
          (when (cat-smc? res)
            res))))))

(defn cat-move-1
  "Abstract category transition for Move_1:
   Final discharge of moving bundle."
  [c]
  (when (seq c)
    (let [delta1 (first c)
          [licensor & gamma] delta1]
      (when (s/valid? :chain.feature/licensor licensor)
        (let [target-feat (keyword (str "-" (name (chain/base-feat licensor))))
              moving (vec (rest c))
              idx (first (keep-indexed (fn [i d] (when (= [target-feat] d) i)) moving))]
          (when idx
            (let [rem-moving (vec (concat (subvec moving 0 idx)
                                          (subvec moving (inc idx))))
                  res (into [(vec gamma)] rem-moving)]
              (when (cat-smc? res)
                res))))))))

(defn cat-merge [c1 c2]
  (or (cat-merge-1 c1 c2)
      (cat-merge-2 c1 c2)))

(defn cat-move [c]
  (cat-move-1 c))

;; ============================================================================
;; 4. HOMOMORPHIC COMMUTATIVITY: cat(op(e)) == op_cat(cat(e))
;; ============================================================================

(defn verify-functionality-homomorphism
  "Verifies Kobele's core theorem: cat(op(e1, ...)) == cat-op(cat(e1), ...).
   Syntactic applicability is purely functional over categories."
  ([op cat-op e1]
   (let [res-expr (op e1)
         res-cat  (cat-op (cat-of e1))]
     (if (nil? res-expr)
       (nil? res-cat)
       (= (cat-of res-expr) res-cat))))
  ([op cat-op e1 e2]
   (let [res-expr (op e1 e2)
         res-cat  (cat-op (cat-of e1) (cat-of e2))]
     (if (nil? res-expr)
       (nil? res-cat)
       (= (cat-of res-expr) res-cat)))))
