(ns phosphene.grammatica.minimality.bilattice
  "Valuation Algebras: 2 (Binary), 3 (Kleene Unsaturated), and 4 (Belnap-Dunn Bilattice).
   Provides truth/admissibility ordering (<=_t), information/saturation ordering (<=_k),
   algebraic operations (meet-t, join-t, neg-t, join-k, meet-k), embedding iota,
   and lossy binary projection policies (strict, pessimistic, optimistic)."
  (:require [clojure.spec.alpha :as s]))

;; ============================================================================
;; 1. CARRIERS & SPECS
;; ============================================================================

(s/def :val/v2 #{:v/zero :v/one})
(s/def :val/v3 #{:v/bot :v/zero :v/one})
(s/def :val/v4 #{:v/bot :v/zero :v/one :v/top})

;; ============================================================================
;; 2. FOURFOLD BILATTICE (4) ALGEBRAIC OPERATIONS
;; ============================================================================

(defn neg-t
  "Truth-lattice negation in 4.
   Inverts the truth axis (0 <-> 1) while fixing the information axis (bot, top)."
  [v]
  (case v
    :v/zero :v/one
    :v/one  :v/zero
    :v/bot  :v/bot
    :v/top  :v/top))

(defn meet-t
  "Truth meet (logical AND / admissibility intersection) in (4, <=_t):
   0 <_t bot <_t 1,  0 <_t top <_t 1,  bot ||_t top.
   Note: bot /\\ top = 0."
  [u v]
  (cond
    (= u v) u
    (or (= u :v/zero) (= v :v/zero)) :v/zero
    (= u :v/one) v
    (= v :v/one) u
    ;; u and v are :v/bot and :v/top in some order
    :else :v/zero))

(defn join-t
  "Truth join (logical OR / admissibility union) in (4, <=_t):
   Note: bot \\/ top = 1."
  [u v]
  (cond
    (= u v) u
    (or (= u :v/one) (= v :v/one)) :v/one
    (= u :v/zero) v
    (= v :v/zero) u
    ;; u and v are :v/bot and :v/top in some order
    :else :v/one))

(defn join-k
  "Information join (merge / consensus addition) in (4, <=_k):
   bot <_k 0 <_k top,  bot <_k 1 <_k top,  0 ||_k 1.
   Note: 0 (+) 1 = top, bot is identity."
  [u v]
  (cond
    (= u v) u
    (= u :v/bot) v
    (= v :v/bot) u
    :else :v/top))

(defn meet-k
  "Information meet (consensus shared information) in (4, <=_k):
   Note: 0 (x) 1 = bot, top is identity."
  [u v]
  (cond
    (= u v) u
    (= u :v/top) v
    (= v :v/top) u
    :else :v/bot))

;; ============================================================================
;; 3. COUPLING MORPHISMS: EMBEDDING (iota) AND PROJECTION (pi_2)
;; ============================================================================

(defn iota-2->4
  "Injective lattice homomorphism iota: 2 -> 4."
  [v2]
  v2)

(defn iota-3->4
  "Injective lattice homomorphism iota: 3 -> 4."
  [v3]
  v3)

(defn project-pi2
  "Lossy binary projection pi_2: 4 -> 2 under parameterized closure policy:
   :strict      - Partial map: undefined on #{:v/bot :v/top} (returns nil)
   :pessimistic - Closed-world (pi_2^-): bot -> 0, top -> 0, 1 -> 1
   :optimistic  - Permissive (pi_2^+): 0 -> 0, {1, bot, top} -> 1"
  [policy v4]
  (case policy
    :strict
    (case v4
      :v/zero :v/zero
      :v/one  :v/one
      (:v/bot :v/top) nil)

    :pessimistic
    (if (= v4 :v/one) :v/one :v/zero)

    :optimistic
    (if (= v4 :v/zero) :v/zero :v/one)))
