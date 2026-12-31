(ns phosphene.grammatica.minimality.saturation
  "Information Monotonicity & Valence Saturation Model for Minimality Structures.
   Implements:
     1. Theorem 4.2: Information Monotonicity under Pointwise Saturation (M1 <=_k M1').
     2. Theorem 4.3: Binary Valence Slot Saturation Model inside 4:
        Val(z) subset of K x 4, positive discharge (+) 1, negative discharge (+) 0,
        contradictory double discharge yielding top (feature clash)."
  (:require [clojure.spec.alpha :as s]
            [phosphene.grammatica.minimality.bilattice :as bi]
            [phosphene.grammatica.minimality.kernel :as k]))

;; ============================================================================
;; 1. VALENCE SLOTS & SATURATION MECHANICS (THEOREM 4.3)
;; ============================================================================

(s/def :valence/feature keyword?)
(s/def :valence/val :val/v4)
(s/def :valence/slot (s/keys :req-un [:valence/feature :valence/val]))
(s/def :valence/slots (s/map-of :valence/feature :val/v4))

(defn init-valence-slot
  "Initializes an unsaturated open binary valence slot at bot."
  [feat]
  {feat :v/bot})

(defn discharge-slot
  "Discharges or saturates a valence slot via information join (+) in 4:
   - positive discharge: val (+) 1
   - negative discharge: val (+) 0
   If slot was bot:
     bot (+) 1 = 1 (positive saturation)
     bot (+) 0 = 0 (negative saturation)
   If slot was already 1 and discharged with 0:
     1 (+) 0 = top (explicit contradictory feature clash!)."
  [current-val discharge-val]
  (bi/join-k current-val discharge-val))

(defn discharge-feature
  "Updates node's valence slots for feature `feat` with `discharge-val`."
  [slots feat discharge-val]
  (let [curr (get slots feat :v/bot)]
    (assoc slots feat (discharge-slot curr discharge-val))))

;; ============================================================================
;; 2. POINTWISE INFORMATION ORDER (M1 <=_k M1') (THEOREM 4.2)
;; ============================================================================

(defn info-le?
  "Checks u <=_k v in the Belnap-Dunn information order:
   bot <=_k {0, 1, top, bot}
   0 <=_k {0, top}
   1 <=_k {1, top}
   top <=_k {top}."
  [u v]
  (= v (bi/join-k u v)))

(defn m1-info-le?
  "Evaluates whether structure m1 <=_k m1' pointwise:
   forall z in V, forall k in K, Comp4(z, k) <=_k Comp4'(z, k)."
  [m1 m1']
  (and (= (:nodes m1) (:nodes m1'))
       (= (:command m1) (:command m1'))
       (= (:kinds m1) (:kinds m1'))
       (every? (fn [z]
                 (every? (fn [k]
                           (let [v1 ((:comp4 m1) z k)
                                 v2 ((:comp4 m1') z k)]
                             (info-le? v1 v2)))
                         (:kinds m1)))
               (:nodes m1))))

(defn verify-admissibility-monotonicity
  "Verifies Theorem 4.2 for candidate dependency (x, y, k):
   M1 <=_k M1' ==> Adm_4^M1(x, y, k) <=_k Adm_4^M1'(x, y, k)."
  [m1 m1' x y k]
  (let [w1 (k/eval-1 m1 x y k)
        w2 (k/eval-1 m1' x y k)
        adm1 (:witness/val4 w1)
        adm2 (:witness/val4 w2)]
    {:adm1 adm1
     :adm2 adm2
     :monotonic? (info-le? adm1 adm2)}))
