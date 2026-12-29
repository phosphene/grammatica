(ns phosphene.grammatica.mg.core
  "Computational Minimalist Grammar (MG) Engine & Shortest Move Constraint (SMC).
   Grounded in Stabler (1997, 2011), Michaelis (2001), and Harkema (2001).
   Demonstrates production-grade Clojure spec axiomatics, de-complecting Sense
   from Presence, and proof-carrying derivation witnesses."
  (:require [clojure.spec.alpha :as s]
            [clojure.string :as str]
            [phosphene.grammatica.core :as gram]))

;; ============================================================================
;; 1. FEATURE SYSTEM SPECIFICATIONS
;; ============================================================================

(s/def :mg.feature/selector (s/and keyword? #(str/starts-with? (name %) "=")))
(s/def :mg.feature/licensor (s/and keyword? #(str/starts-with? (name %) "+")))
(s/def :mg.feature/licensee (s/and keyword? #(str/starts-with? (name %) "-")))
(s/def :mg.feature/category (s/and keyword? #(not (#{\= \+ \-} (first (name %))))))

(s/def :mg/feature
  (s/or :selector :mg.feature/selector
        :licensor :mg.feature/licensor
        :licensee :mg.feature/licensee
        :category :mg.feature/category))

(s/def :mg/features (s/coll-of :mg/feature :kind vector?))
(s/def :mg/token string?)
(s/def :mg/lexical-item (s/keys :req [:mg/token :mg/features]))

(defn feature-type
  "Returns :selector, :licensor, :licensee, or :category for a feature keyword."
  [f]
  (let [n (name f)]
    (case (first n)
      \= :selector
      \+ :licensor
      \- :licensee
      :category)))

(defn base-feature
  "Extracts the base symbol stripping =, +, or - prefixes."
  [f]
  (let [n (name f)]
    (if (#{\= \+ \-} (first n))
      (keyword (subs n 1))
      f)))

;; ============================================================================
;; 2. SHORTEST MOVE CONSTRAINT (SMC) WORKSPACE INVARIANT
;; ============================================================================

(defn smc-valid?
  "Evaluates the Shortest Move Constraint over active moving chains:
   no two distinct moving chains may begin with the identical licensee feature (-f)."
  [moving-chains]
  (let [leading (map (comp base-feature first :gamma) moving-chains)]
    (= (count leading) (count (set leading)))))

;; ============================================================================
;; 3. PROOF-CARRYING DEDUCTION OPERATORS (MERGE & MOVE)
;; ============================================================================

(defn make-lex
  "Constructs an initial lexical item."
  [token gamma]
  {:head {:str token :dot :simple :gamma (vec gamma)}
   :moving []
   :derivation {:op :lex :token token :gamma (vec gamma)}})

(defn mg-merge
  "Applies Minimalist Merge to expressions e1 (selector) and e2 (category).
   Returns the combined expression with derivation tree, or nil if invalid/SMC-blocked."
  [e1 e2]
  (let [f1 (first (get-in e1 [:head :gamma]))
        f2 (first (get-in e2 [:head :gamma]))]
    (when (and (= :selector (feature-type f1))
               (= :category (feature-type f2))
               (= (base-feature f1) (base-feature f2)))
      (let [new-gamma1 (subvec (get-in e1 [:head :gamma]) 1)
            gamma2 (get-in e2 [:head :gamma])
            is-simple? (= :simple (get-in e1 [:head :dot]))
            s1 (get-in e1 [:head :str])
            s2 (get-in e2 [:head :str])]
        (if (> (count gamma2) 1)
          ;; e2 has remaining licensee features -> extracted into moving chains
          (let [extracted {:str s2 :gamma (subvec gamma2 1)}
                new-moving (conj (vec (concat (:moving e1) (:moving e2))) extracted)
                new-str (if is-simple? s1 (str s2 " " s1))]
            (when (smc-valid? new-moving)
              {:head {:str (str/trim new-str) :dot :complex :gamma new-gamma1}
               :moving new-moving
               :derivation {:op :merge-extract
                            :selector f1
                            :left (:derivation e1)
                            :right (:derivation e2)}}))
          ;; e2 has no licensee features -> linearized into head string
          (let [new-moving (vec (concat (:moving e1) (:moving e2)))
                new-str (if is-simple? (str s1 " " s2) (str s2 " " s1))]
            (when (smc-valid? new-moving)
              {:head {:str (str/trim new-str) :dot :complex :gamma new-gamma1}
               :moving new-moving
               :derivation {:op :merge-linearize
                            :selector f1
                            :left (:derivation e1)
                            :right (:derivation e2)}})))))))

(defn mg-move
  "Applies Minimalist Move to expression e.
   Matches a licensor (+f) on the head with the uniquely matching licensee (-f)
   chain in the moving pool."
  [e]
  (let [f (first (get-in e [:head :gamma]))]
    (when (= :licensor (feature-type f))
      (let [target-base (base-feature f)
            moving (:moving e)
            matching (filter #(= target-base (base-feature (first (:gamma %)))) moving)]
        (when (= 1 (count matching))
          (let [target (first matching)
                remaining-moving (vec (remove #(identical? % target) moving))
                new-gamma-head (subvec (get-in e [:head :gamma]) 1)
                new-gamma-target (subvec (:gamma target) 1)
                new-str (str (:str target) " " (get-in e [:head :str]))]
            (if (empty? new-gamma-target)
              ;; Target chain discharged completely
              {:head {:str (str/trim new-str) :dot :complex :gamma new-gamma-head}
               :moving remaining-moving
               :derivation {:op :move-discharge
                            :licensor f
                            :moved-str (:str target)
                            :sub (:derivation e)}}
              ;; Target chain has further licensee requirements
              (let [re-extracted {:str (:str target) :gamma new-gamma-target}
                    updated-moving (conj remaining-moving re-extracted)]
                (when (smc-valid? updated-moving)
                  {:head {:str (str/trim (get-in e [:head :str])) :dot :complex :gamma new-gamma-head}
                   :moving updated-moving
                   :derivation {:op :move-reextract
                                :licensor f
                                :moved-str (:str target)
                                :sub (:derivation e)}})))))))))

(defn mg-converged?
  "An expression is converged iff its head has target category c,
   all licensor/selector features are canceled, and no moving chains remain."
  [e target-cat]
  (and (= [target-cat] (get-in e [:head :gamma]))
       (empty? (:moving e))))

(defn evaluate-derivation
  "Returns a proof-carrying witness for a completed MG derivation."
  [e target-cat]
  (if (mg-converged? e target-cat)
    (gram/make-witness true (get-in e [:head :str])
                       :anatomy {:derivation (:derivation e)
                                 :head-features (get-in e [:head :gamma])})
    (gram/make-witness false nil
                       :failure-reason :derivation-not-converged
                       :anatomy {:head-features (get-in e [:head :gamma])
                                 :remaining-moving (:moving e)})))
