(ns phosphene.grammatica.mg.core
  "Computational Minimalist Grammar (MG) Engine & Shortest Move Constraint (SMC).
   Grounded in Stabler (1997, 2011), Michaelis (2001), and Harkema (2001).
   Demonstrates production-grade Clojure spec axiomatics, de-complecting Sense
   from Presence, structural destructuring via spec regex, and proof-carrying
   derivation witnesses."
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

(s/def :mg/gamma (s/coll-of :mg/feature :kind vector?))
(s/def :mg/token string?)
(s/def :mg/dot #{:simple :complex})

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
  "Extracts the base symbol stripping =, +, or - prefixes.
   Supports both raw keywords and conformed tagged pairs [:selector :=d]."
  [f]
  (let [raw (if (and (vector? f) (= 2 (count f))) (second f) f)
        n (name raw)]
    (if (#{\= \+ \-} (first n))
      (keyword (subs n 1))
      raw)))

;; ============================================================================
;; 2. SPEC-DRIVEN CHAIN & EXPRESSION STRUCTURAL CONTRACTS
;; ============================================================================

(s/def :mg.chain/str string?)
(s/def :mg.chain/gamma :mg/gamma)
(s/def :mg.chain/dot :mg/dot)

(s/def :mg/head-chain
  (s/keys :req-un [:mg.chain/str :mg.chain/gamma :mg.chain/dot]))

(s/def :mg/moving-chain
  (s/keys :req-un [:mg.chain/str :mg.chain/gamma]))

(s/def :mg/moving (s/coll-of :mg/moving-chain :kind vector?))
(s/def :mg/derivation map?)

;; Canonical helper to access head whether nested or flat
(defn get-head [e] (or (:head e) (:head-chain e)))

(s/def :mg/expression
  (s/and (s/keys :req-un [:mg/moving :mg/derivation])
         (fn [e] (or (contains? e :head) (contains? e :head-chain)))
         (fn [e] (s/valid? :mg/head-chain (get-head e)))))

;; ============================================================================
;; 3. THE SHORTEST MOVE CONSTRAINT (SMC) AS AN ACTIVE SPECIFICATION
;; ============================================================================

(defn smc-valid?
  "Evaluates the Shortest Move Constraint over active moving chains:
   no two distinct moving chains may begin with the identical licensee feature (-f)."
  [moving-chains]
  (let [leading (map (comp base-feature first :gamma) moving-chains)]
    (= (count leading) (count (set leading)))))

(s/def :mg/smc-moving
  (s/and :mg/moving smc-valid?))

;; ============================================================================
;; 4. SPEC REGEXES FOR TRIGGERING AND CONSTRAINING MOVE & MERGE
;; ============================================================================

;; Move configuration: Head feature sequence MUST begin with a licensor (+f),
;; followed by arbitrary rest features.
(s/def :mg.spec/licensor-trigger
  (s/cat :trigger :mg.feature/licensor
         :rest-features (s/* any?)))

;; Merge configuration: Head feature sequence MUST begin with a selector (=f),
;; followed by arbitrary rest features.
(s/def :mg.spec/selector-trigger
  (s/cat :trigger :mg.feature/selector
         :rest-features (s/* any?)))

;; Category configuration: Head feature sequence begins with category (f)
(s/def :mg.spec/category-trigger
  (s/cat :trigger :mg.feature/category
         :rest-features (s/* any?)))

(defn make-lex
  "Constructs an initial lexical item."
  [token gamma]
  {:head {:str token :dot :simple :gamma (vec gamma)}
   :moving []
   :derivation {:op :lex :token token :gamma (vec gamma)}})

;; ============================================================================
;; 5. PREDICATIVE DEDUCTION OPERATORS (MERGE & MOVE)
;; ============================================================================

(defn mg-merge
  "Applies Minimalist Merge to expressions e1 (selector) and e2 (category).
   Returns the combined expression with derivation tree, or nil if invalid/SMC-blocked."
  [e1 e2]
  (let [head1 (get-head e1)
        head2 (get-head e2)
        conf1 (s/conform :mg.spec/selector-trigger (:gamma head1))
        conf2 (s/conform :mg.spec/category-trigger (:gamma head2))]
    (when (and (not (s/invalid? conf1))
               (not (s/invalid? conf2))
               (= (base-feature (:trigger conf1))
                  (base-feature (:trigger conf2))))
      (let [new-gamma1 (vec (:rest-features conf1))
            gamma2 (:gamma head2)
            is-simple? (= :simple (:dot head1))
            s1 (:str head1)
            s2 (:str head2)]
        (if (> (count gamma2) 1)
          ;; e2 has remaining licensee features -> extracted into moving chains
          (let [extracted {:str s2 :gamma (subvec gamma2 1)}
                new-moving (conj (vec (concat (:moving e1) (:moving e2))) extracted)
                new-str (if is-simple? s1 (str s2 " " s1))]
            (when (s/valid? :mg/smc-moving new-moving)
              {:head {:str (str/trim new-str) :dot :complex :gamma new-gamma1}
               :moving new-moving
               :derivation {:op :merge-extract
                            :selector (:trigger conf1)
                            :left (:derivation e1)
                            :right (:derivation e2)}}))
          ;; e2 has no licensee features -> linearized into head string
          (let [new-moving (vec (concat (:moving e1) (:moving e2)))
                new-str (if is-simple? (str s1 " " s2) (str s2 " " s1))]
            (when (s/valid? :mg/smc-moving new-moving)
              {:head {:str (str/trim new-str) :dot :complex :gamma new-gamma1}
               :moving new-moving
               :derivation {:op :merge-linearize
                            :selector (:trigger conf1)
                            :left (:derivation e1)
                            :right (:derivation e2)}})))))))

(defn mg-move
  "Applies Minimalist Move to expression e.
   Conforms head against :mg.spec/licensor-trigger, extracts target base feature,
   and resolves matching licensee (-f) chain under the Shortest Move Constraint."
  [e]
  (let [head (get-head e)
        conformed (s/conform :mg.spec/licensor-trigger (:gamma head))]
    (when-not (s/invalid? conformed)
      (let [target-base (base-feature (:trigger conformed))
            moving (:moving e)
            matching (filter #(= target-base (base-feature (first (:gamma %)))) moving)]
        ;; Move is deterministic: SMC guarantees at most one matching chain
        (when (= 1 (count matching))
          (let [target (first matching)
                remaining-moving (vec (remove #(identical? % target) moving))
                new-gamma-head (vec (:rest-features conformed))
                new-gamma-target (subvec (:gamma target) 1)
                new-str (str (:str target) " " (:str head))]
            (if (empty? new-gamma-target)
              ;; Target chain discharged completely
              {:head {:str (str/trim new-str) :dot :complex :gamma new-gamma-head}
               :moving remaining-moving
               :derivation {:op :move-discharge
                            :licensor (:trigger conformed)
                            :moved-str (:str target)
                            :sub (:derivation e)}}
              ;; Target chain has further licensee requirements -> re-extract
              (let [re-extracted {:str (:str target) :gamma new-gamma-target}
                    updated-moving (conj remaining-moving re-extracted)]
                (when (s/valid? :mg/smc-moving updated-moving)
                  {:head {:str (str/trim (:str head)) :dot :complex :gamma new-gamma-head}
                   :moving updated-moving
                   :derivation {:op :move-reextract
                                :licensor (:trigger conformed)
                                :moved-str (:str target)
                                :sub (:derivation e)}})))))))))

;; ============================================================================
;; 6. CONVERGENCE & PROOF-CARRYING WITNESS
;; ============================================================================

(defn mg-converged?
  "An expression is converged iff its head has target category c,
   all licensor/selector features are canceled, and no moving chains remain."
  [e target-cat]
  (let [head (get-head e)]
    (and (= [target-cat] (:gamma head))
         (empty? (:moving e)))))

(defn evaluate-derivation
  "Returns a proof-carrying witness for a completed MG derivation."
  [e target-cat]
  (let [head (get-head e)]
    (if (mg-converged? e target-cat)
      (gram/make-witness true (:str head)
                         :anatomy {:derivation (:derivation e)
                                   :head-features (:gamma head)})
      (gram/make-witness false nil
                         :failure-reason :derivation-not-converged
                         :anatomy {:head-features (:gamma head)
                                   :remaining-moving (:moving e)}))))

;; ============================================================================
;; 7. TRIPARTITE FUNCTION CONTRACTS (s/fdef)
;; ============================================================================

(s/fdef mg-move
  :args (s/cat :expr :mg/expression)
  :ret  (s/nilable :mg/expression)
  :fn   (fn [{:keys [args ret]}]
          (if (nil? ret)
            true
            ;; Invariant 1: Resulting moving chains must satisfy SMC
            (and (s/valid? :mg/smc-moving (:moving ret))
                 ;; Invariant 2: Head licensor feature was popped
                 (= (rest (:gamma (get-head (:expr args))))
                    (:gamma (get-head ret)))))))

(s/fdef mg-merge
  :args (s/cat :e1 :mg/expression :e2 :mg/expression)
  :ret  (s/nilable :mg/expression)
  :fn   (fn [{:keys [args ret]}]
          (if (nil? ret)
            true
            ;; Invariant: Resulting moving chains must satisfy SMC
            (s/valid? :mg/smc-moving (:moving ret)))))
