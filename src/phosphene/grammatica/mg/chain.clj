(ns phosphene.grammatica.mg.chain
  "Stabler & Keenan (2003) / Kobele (2019, Chapter 5) Chain-Based Minimalist Grammar.
   Formalizes:
     1. Feat := {f, =f, +f, -f : f in AtFeat} (attractor vs attractee, selector vs licensor).
     2. Chains phi = <w, delta> and Minimalist Expressions E = [phi_1, ..., phi_k].
     3. Deductive Inference Rules: Select_l, Merge_1, Merge_2, Move_1, Move_2.
     4. Pairwise Distinctness Shortest Move Constraint (SMC):
        SMC(<w_1, f_1 delta_1>, ..., <w_i, f_i delta_i>) iff f_1, ..., f_i are pairwise distinct.
     5. Category projection cat(e) and bottom-up tree automaton regularity."
  (:require [clojure.spec.alpha :as s]
            [clojure.string :as str]
            [phosphene.grammatica.core :as gram]))

;; ============================================================================
;; 1. FEATURE SYSTEM SPECIFICATIONS
;; ============================================================================

(s/def :chain.feature/atomic keyword?)

(s/def :chain.feature/selector
  (s/and keyword? #(str/starts-with? (name %) "=")))

(s/def :chain.feature/category
  (s/and keyword? #(re-matches #"^[a-zA-Z0-9]+$" (name %))))

(s/def :chain.feature/licensor
  (s/and keyword? #(str/starts-with? (name %) "+")))

(s/def :chain.feature/licensee
  (s/and keyword? #(str/starts-with? (name %) "-")))

(s/def :chain/feature
  (s/or :selector :chain.feature/selector
        :category :chain.feature/category
        :licensor :chain.feature/licensor
        :licensee :chain.feature/licensee))

(defn base-feat [f]
  (keyword (str/replace (name f) #"^[=+ -]" "")))

(defn feature-type [f]
  (cond
    (s/valid? :chain.feature/selector f) :attractor-selection
    (s/valid? :chain.feature/licensor f) :attractor-licensing
    (s/valid? :chain.feature/category f) :attractee-selection
    (s/valid? :chain.feature/licensee f) :attractee-licensing))

;; ============================================================================
;; 2. CHAINS AND EXPRESSIONS
;; ============================================================================

;; A feature bundle delta is a non-empty vector of features
(s/def :chain/delta (s/coll-of :chain/feature :kind vector? :min-count 1))
(s/def :chain/w string?)

;; Chain phi = <w, delta>
(s/def :chain/phi
  (s/keys :req-un [:chain/w :chain/delta]))

(defn make-chain [w delta]
  {:w w :delta (vec delta)})

;; An expression E is a sequence of chains [phi_1, ..., phi_k]
(s/def :chain/expression (s/coll-of :chain/phi :kind vector? :min-count 1))

;; ============================================================================
;; 3. THE SHORTEST MOVE CONSTRAINT (SMC) OVER CHAIN EXPRESSIONS
;; ============================================================================

(defn smc?
  "The SMC holds of an expression E = [<w_1, f_1 delta_1>, ...]
   if all moving chains have pairwise distinct first features.
   In chain-based MGs (Kobele p. 113), the head chain is at index 0,
   and moving chains phi_2 ... phi_k must have pairwise distinct leading features."
  [expr]
  (let [moving-chains (rest expr)
        leading-features (map (comp first :delta) moving-chains)]
    (= (count leading-features) (count (set leading-features)))))

(s/def :chain/smc-expression
  (s/and :chain/expression smc?))

;; Category projection cat(E) := [delta_1, ..., delta_k]
(defn cat-expr [expr]
  (mapv :delta expr))

;; ============================================================================
;; 4. INFERENCE RULES: SELECT, MERGE_1, MERGE_2, MOVE_1, MOVE_2
;; ============================================================================

(defn rule-select
  "Select_l: |-- <w, delta> for l in Lex."
  [lex-item]
  [(make-chain (:w lex-item) (:delta lex-item))])

(defn rule-merge-1
  "Merge_1: applies when the selector =x in head chain <u, =x gamma>
   matches category x in an atomic head chain <v, x> (whose delta has count 1).
   Cancels =x and x, concatenating strings into <uv, gamma>."
  [e1 e2]
  (when (and (seq e1) (seq e2))
    (let [head1 (first e1)
          head2 (first e2)
          [f1 & gamma] (:delta head1)
          delta2 (:delta head2)]
      (when (and (s/valid? :chain.feature/selector f1)
                 (= 1 (count delta2))
                 (= (base-feat f1) (base-feat (first delta2))))
        (let [new-head (make-chain (str/trim (str (:w head1) " " (:w head2))) (vec gamma))
              res (into [new-head] (concat (rest e1) (rest e2)))]
          (when (smc? res)
            res))))))

(defn rule-merge-2
  "Merge_2: applies when the selector =x in head chain <u, =x gamma>
   matches category x in a chain <v, x delta> where delta has length >= 1.
   Cancels =x and category x, keeping <v, delta> as an independent moving chain!"
  [e1 e2]
  (when (and (seq e1) (seq e2))
    (let [head1 (first e1)
          head2 (first e2)
          [f1 & gamma] (:delta head1)
          [f2 & delta] (:delta head2)]
      (when (and (s/valid? :chain.feature/selector f1)
                 (s/valid? :chain.feature/category f2)
                 (seq delta)
                 (= (base-feat f1) (base-feat f2)))
        (let [new-head (make-chain (:w head1) (vec gamma))
              moving-chain (make-chain (:w head2) (vec delta))
              res (vec (concat [new-head] (rest e1) [moving-chain] (rest e2)))]
          (when (smc? res)
            res))))))

(defn rule-move-1
  "Move_1: applies when head chain has licensor +x, and some moving chain phi_i
   has matching licensee -x with NO remaining features (delta empty).
   Discharges +x and -x, prepending string v to u: <vu, gamma>."
  [e]
  (when (seq e)
    (let [head (first e)
          [licensor & gamma] (:delta head)]
      (when (s/valid? :chain.feature/licensor licensor)
        (let [target-feat (keyword (str "-" (name (base-feat licensor))))
              chains (vec (rest e))
              match-idx (first (keep-indexed (fn [idx c]
                                               (when (= [target-feat] (:delta c))
                                                 idx))
                                             chains))]
          (when match-idx
            (let [matched (nth chains match-idx)
                  rem-chains (vec (concat (subvec chains 0 match-idx)
                                          (subvec chains (inc match-idx))))
                  new-head (make-chain (str/trim (str (:w matched) " " (:w head))) (vec gamma))
                  res (into [new-head] rem-chains)]
              (when (smc? res)
                res))))))))

(defn rule-move-2
  "Move_2: applies when head chain has licensor +x, and some moving chain phi_i
   has matching licensee -x with REMAINING features delta.
   Discharges +x and -x, prepending string v to u: <vu, gamma>,
   while chain remains moving with features delta."
  [e]
  (when (seq e)
    (let [head (first e)
          [licensor & gamma] (:delta head)]
      (when (s/valid? :chain.feature/licensor licensor)
        (let [target-base (base-feat licensor)
              chains (vec (rest e))
              match-idx (first (keep-indexed (fn [idx c]
                                               (let [first-f (first (:delta c))]
                                                 (when (and (s/valid? :chain.feature/licensee first-f)
                                                            (= target-base (base-feat first-f))
                                                            (> (count (:delta c)) 1))
                                                   idx)))
                                             chains))]
          (when match-idx
            (let [matched (nth chains match-idx)
                  rem-delta (vec (rest (:delta matched)))
                  updated-chain (make-chain (:w matched) rem-delta)
                  rem-chains (vec (concat (subvec chains 0 match-idx)
                                          [updated-chain]
                                          (subvec chains (inc match-idx))))
                  new-head (make-chain (:w head) (vec gamma))
                  res (into [new-head] rem-chains)]
              (when (smc? res)
                res))))))))

;; ============================================================================
;; 5. GENERAL MERGE AND MOVE DISPATCHERS
;; ============================================================================

(defn mg-merge [e1 e2]
  (or (rule-merge-1 e1 e2)
      (rule-merge-2 e1 e2)))

(defn mg-move [e]
  (or (rule-move-1 e)
      (rule-move-2 e)))
