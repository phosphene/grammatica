(ns phosphene.grammatica.mg.bilattice-category
  "Coupling Minimalist Grammar Category Algebra with the Fourfold Bilattice (M1).
   Implements Axis A of the Minimality Architecture:
     1. Fourfold Category Transition Witnesses: Replacing nil-collapsing (pi_2^-)
        with proof-carrying Omega_M1 formedness records.
     2. Value Mappings:
        - :v/one  - Clean transition satisfying all selection and SMC invariants.
        - :v/zero - Categorical feature/selector mismatch or ill-typed trigger.
        - :v/bot  - Unsaturated open feature slot awaiting derivation saturation.
        - :v/top  - Explicit SMC clash witness (identifying colliding feature & chain indices)
                    or contradictory valence discharge.
     3. Preserves Category Homomorphism cat(op(e)) == op_cat(cat(e))."
  (:require [clojure.spec.alpha :as s]
            [phosphene.grammatica.minimality.bilattice :as bi]
            [phosphene.grammatica.mg.chain :as chain]
            [phosphene.grammatica.mg.category :as cat]))

;; ============================================================================
;; 1. FOURFOLD CATEGORY TRANSITION WITNESS SPECIFICATION
;; ============================================================================

(s/def :cat.witness/val4 :val/v4)
(s/def :cat.witness/status #{:admissible :mismatch :unsaturated :clash})
(s/def :cat.witness/category (s/nilable :cat/category))
(s/def :cat.witness/clash-features (s/coll-of keyword? :kind vector?))
(s/def :cat.witness/reason (s/nilable keyword?))

(s/def :cat.witness/record
  (s/keys :req [:cat.witness/val4
                :cat.witness/status]
          :opt [:cat.witness/category
                :cat.witness/clash-features
                :cat.witness/reason]))

(defn make-witness
  [val4 status category & {:keys [clash-features reason]}]
  (cond-> {:cat.witness/val4 val4
           :cat.witness/status status
           :cat.witness/category category}
    clash-features (assoc :cat.witness/clash-features (vec clash-features))
    reason         (assoc :cat.witness/reason reason)))

;; ============================================================================
;; 2. FOURFOLD SMC CLASH & UNSATURATED EVALUATOR
;; ============================================================================

(defn eval-cat-smc
  "Evaluates moving chains in category c = [delta_1, delta_2, ...].
   Returns a pair [val4, conflicts]:
     - :v/one  if all leading features are pairwise distinct.
     - :v/top  if two or more moving chains share identical leading licensee (-f).
     - :v/bot  if any moving chain has leading feature :v/bot (open unsaturated variable)."
  [moving-deltas]
  (let [leading (map first moving-deltas)]
    (cond
      ;; Open variable present in leading features
      (some #(= :v/bot %) leading)
      [:v/bot []]

      ;; Pairwise distinct check
      (= (count leading) (count (set leading)))
      [:v/one []]

      ;; Clash detected: locate conflicting features
      :else
      (let [freqs (frequencies leading)
            conflicts (vec (keep (fn [[f cnt]] (when (> cnt 1) f)) freqs))]
        [:v/top conflicts]))))

;; ============================================================================
;; 3. AXIS A: FOURFOLD DEDUCTIVE CATEGORY OPERATORS
;; ============================================================================

(defn deduce-cat-merge-1
  "Fourfold deduction for Merge_1 (Linear Head Concatenation).
   c1 = [delta1, ...] where delta1 begins with =x.
   c2 = [delta2] where delta2 = [x] (single category bundle)."
  [c1 c2]
  (if-not (and (seq c1) (seq c2))
    (make-witness :v/zero :mismatch nil :reason :empty-operand)
    (let [delta1 (first c1)
          delta2 (first c2)
          [f1 & gamma] delta1]
      (cond
        ;; Check for unsaturated selector
        (= :v/bot f1)
        (make-witness :v/bot :unsaturated nil :reason :unsaturated-selector)

        ;; Check for unsaturated argument category
        (= [:v/bot] delta2)
        (make-witness :v/bot :unsaturated nil :reason :unsaturated-argument)

        ;; Selector must be =x and argument category must be x
        (not (and (s/valid? :chain.feature/selector f1)
                  (= 1 (count delta2))
                  (= (chain/base-feat f1) (chain/base-feat (first delta2)))))
        (make-witness :v/zero :mismatch nil :reason :selector-mismatch)

        ;; Check resulting moving chains under SMC
        :else
        (let [moving-deltas (concat (rest c1) (rest c2))
              [smc-val conflicts] (eval-cat-smc moving-deltas)]
          (case smc-val
            :v/one
            (make-witness :v/one :admissible (into [(vec gamma)] moving-deltas))

            :v/bot
            (make-witness :v/bot :unsaturated nil :reason :unsaturated-moving-chain)

            :v/top
            (make-witness :v/top :clash nil :clash-features conflicts :reason :smc-clash)))))))

(defn deduce-cat-merge-2
  "Fourfold deduction for Merge_2 (Moving Chain Extraction).
   c1 = [delta1, ...] where delta1 begins with =x.
   c2 = [delta2, ...] where delta2 = [x, ...rem2]."
  [c1 c2]
  (if-not (and (seq c1) (seq c2))
    (make-witness :v/zero :mismatch nil :reason :empty-operand)
    (let [delta1 (first c1)
          delta2 (first c2)
          [f1 & gamma] delta1
          [f2 & rem2] delta2]
      (cond
        ;; Unsaturated selector
        (= :v/bot f1)
        (make-witness :v/bot :unsaturated nil :reason :unsaturated-selector)

        ;; Unsaturated argument head
        (= :v/bot f2)
        (make-witness :v/bot :unsaturated nil :reason :unsaturated-argument)

        ;; Mismatch or no remaining features (should be Merge_1)
        (not (and (s/valid? :chain.feature/selector f1)
                  (s/valid? :chain.feature/category f2)
                  (seq rem2)
                  (= (chain/base-feat f1) (chain/base-feat f2))))
        (make-witness :v/zero :mismatch nil :reason :selector-or-chain-mismatch)

        ;; Check resulting moving chains under SMC
        :else
        (let [new-moving (vec (concat (rest c1) [(vec rem2)] (rest c2)))
              [smc-val conflicts] (eval-cat-smc new-moving)]
          (case smc-val
            :v/one
            (make-witness :v/one :admissible (vec (concat [(vec gamma)] new-moving)))

            :v/bot
            (make-witness :v/bot :unsaturated nil :reason :unsaturated-moving-chain)

            :v/top
            (make-witness :v/top :clash nil :clash-features conflicts :reason :smc-clash)))))))

(defn deduce-cat-move-1
  "Fourfold deduction for Move_1 (Final Movement Discharge).
   Head licensor +x discharges licensee -x with no remaining features."
  [c]
  (if-not (seq c)
    (make-witness :v/zero :mismatch nil :reason :empty-operand)
    (let [delta1 (first c)
          [licensor & gamma] delta1]
      (cond
        (= :v/bot licensor)
        (make-witness :v/bot :unsaturated nil :reason :unsaturated-licensor)

        (not (s/valid? :chain.feature/licensor licensor))
        (make-witness :v/zero :mismatch nil :reason :non-licensor-head)

        :else
        (let [target-feat (keyword (str "-" (name (chain/base-feat licensor))))
              moving (vec (rest c))
              matches (keep-indexed (fn [i d] (when (= [target-feat] d) i)) moving)]
          (cond
            ;; No matching licensee chain
            (empty? matches)
            (make-witness :v/zero :mismatch nil :reason :no-matching-licensee)

            ;; Multiple matching chains (contradictory double match / SMC violation)
            (> (count matches) 1)
            (make-witness :v/top :clash nil :clash-features [target-feat] :reason :multiple-matching-licensees)

            ;; Unique valid match
            :else
            (let [idx (first matches)
                  rem-moving (vec (concat (subvec moving 0 idx)
                                          (subvec moving (inc idx))))]
              (make-witness :v/one :admissible (into [(vec gamma)] rem-moving)))))))))

;; ============================================================================
;; 4. VERIFICATION OF CONSERVATIVE EXTENSION & HOMOMORPHISM
;; ============================================================================

(defn project-to-boolean-category
  "Projects a fourfold witness back to the bare boolean category via pi_2^-:
   Returns category if :v/one, else nil."
  [witness]
  (when (= :v/one (:cat.witness/val4 witness))
    (:cat.witness/category witness)))
