(ns phosphene.grammatica.brzozowski
  "Algebraic Brzozowski Derivative Engine for Predicative Sequence Grammars.
   Operates over infinite alphabets of Turing-complete predicates and clojure.spec.alpha specs.
   Implements nullable nu(E) and derivative D_a(E) with proof-carrying conformed witness tracking."
  (:require [clojure.spec.alpha :as s]
            [phosphene.grammatica.core :as core]))

;; ============================================================================
;; 1. ALGEBRAIC GRAMMAR EXPRESSION MODEL
;; ============================================================================
;; Expressions:
;;   [:empty]               -- Empty set (null language 0)
;;   [:eps]                 -- Epsilon (empty string 1)
;;   [:pred pred-fn tag]    -- Atom: predicate satisfied by an element
;;   [:cat e1 e2]           -- Concatenation: e1 followed by e2
;;   [:alt e1 e2]           -- Tagged alternation: e1 or e2 (first-match precedence)
;;   [:star e]              -- Kleene star: zero or more repetitions of e
;;   [:and e1 e2]           -- Intersection: both e1 and e2 must accept

(defn atom-pred
  "Constructs an atomic predicate expression."
  ([pred-fn] (atom-pred pred-fn :term))
  ([pred-fn tag]
   [:pred pred-fn tag]))

(defn cat-expr [e1 e2]
  (cond
    (= e1 [:empty]) [:empty]
    (= e2 [:empty]) [:empty]
    (= e1 [:eps]) e2
    (= e2 [:eps]) e1
    :else [:cat e1 e2]))

(defn alt-expr [e1 e2]
  (cond
    (= e1 [:empty]) e2
    (= e2 [:empty]) e1
    :else [:alt e1 e2]))

(defn star-expr [e]
  (cond
    (= e [:empty]) [:eps]
    (= e [:eps])   [:eps]
    (= (first e) :star) e
    :else [:star e]))

;; ============================================================================
;; 2. NULLABILITY: nu(E)
;; ============================================================================
;; nu(E) determines if the language accepts the empty string epsilon,
;; returning a truthy witness or nil.

(defn nullable?
  "Returns true if expression E accepts the empty string epsilon."
  [expr]
  (case (first expr)
    :empty false
    :eps   true
    :pred  false
    :cat   (and (nullable? (nth expr 1))
                (nullable? (nth expr 2)))
    :alt   (or (nullable? (nth expr 1))
               (nullable? (nth expr 2)))
    :star  true
    :and   (and (nullable? (nth expr 1))
                (nullable? (nth expr 2)))
    false))

;; ============================================================================
;; 3. SYMBOLIC DERIVATIVE: D_x(E)
;; ============================================================================
;; D_x(E) computes the residual grammar that must match the remainder of
;; the sequence after consuming token x.

(defn match-token?
  "Tests whether a token satisfies a predicate spec or function."
  [pred-target token]
  (cond
    (keyword? pred-target) (s/valid? pred-target token)
    (fn? pred-target)      (boolean (pred-target token))
    (set? pred-target)     (contains? pred-target token)
    :else                  (= pred-target token)))

(defn derivative
  "Computes the Brzozowski derivative of expression `expr` with respect to `token`:
     D_x(eps)       = 0
     D_x(pred)      = eps  (if token |= pred) else 0
     D_x(e1 . e2)   = (D_x(e1) . e2) | (if nu(e1) then D_x(e2) else 0)
     D_x(e1 | e2)   = D_x(e1) | D_x(e2)
     D_x(e*)        = D_x(e) . e*
     D_x(e1 & e2)   = D_x(e1) & D_x(e2)"
  [expr token]
  (case (first expr)
    :empty [:empty]
    :eps   [:empty]

    :pred
    (let [[_ p _tag] expr]
      (if (match-token? p token)
        [:eps]
        [:empty]))

    :cat
    (let [[_ e1 e2] expr
          d1-cat (cat-expr (derivative e1 token) e2)]
      (if (nullable? e1)
        (alt-expr d1-cat (derivative e2 token))
        d1-cat))

    :alt
    (let [[_ e1 e2] expr]
      (alt-expr (derivative e1 token)
                (derivative e2 token)))

    :star
    (let [[_ e] expr]
      (cat-expr (derivative e token) expr))

    :and
    (let [[_ e1 e2] expr]
      [:and (derivative e1 token)
            (derivative e2 token)])

    [:empty]))

;; ============================================================================
;; 4. PROOF-CARRYING DERIVATIVE PARSING
;; ============================================================================

(defn parse-sequence
  "Parses a sequence of tokens by repeated symbolic differentiation.
   Returns a proof-carrying witness conforming to :gram/witness."
  [expr tokens]
  (loop [curr-expr expr
         rem-tokens (vec tokens)
         consumed []]
    (if (empty? rem-tokens)
      (let [valid? (nullable? curr-expr)]
        (core/make-witness
          valid?
          (when valid? consumed)
          :anatomy {:residual-expr curr-expr
                    :consumed-tokens consumed
                    :unconsumed-tokens []}
          :failure-reason (when-not valid? :incomplete-derivation)))
      (let [t (first rem-tokens)
            next-expr (derivative curr-expr t)]
        (if (= next-expr [:empty])
          (core/make-witness
            false
            nil
            :anatomy {:failed-at-token t
                      :token-index (count consumed)
                      :residual-expr curr-expr
                      :consumed-tokens consumed
                      :unconsumed-tokens rem-tokens}
            :failure-reason :transition-blocked)
          (recur next-expr (subvec rem-tokens 1) (conj consumed t)))))))
