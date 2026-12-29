(ns phosphene.grammatica.core
  "phosphene/grammatica: Grammar formalization and structures of formedness.
   Provides top-level abstractions for grammar triples G = <X, R, Omega_G>
   and proof-carrying witness evaluation."
  (:require [clojure.spec.alpha :as s]))

;; ============================================================================
;; 1. TOP-LEVEL GRAMMAR & FORMEDNESS SPECIFICATIONS
;; ============================================================================

(s/def :gram/id keyword?)
(s/def :gram/formedness-kind
  #{:derivational
    :relational
    :proof-theoretic
    :order-theoretic
    :algebraic-derivative
    :measure-theoretic
    :circuit-geometric})

(s/def :gram/carrier-space any?)
(s/def :gram/rules (s/coll-of any? :kind vector?))

(s/def :gram/grammar-triple
  (s/keys :req [:gram/id
                :gram/formedness-kind
                :gram/carrier-space
                :gram/rules]))

;; ============================================================================
;; 2. PROOF-CARRYING WITNESS SPECIFICATIONS
;; ============================================================================

(s/def :witness/valid? boolean?)
(s/def :witness/formedness-value any?)
(s/def :witness/anatomy (s/nilable map?))
(s/def :witness/failure-reason (s/nilable keyword?))

(s/def :gram/witness
  (s/keys :req [:witness/valid?
                :witness/formedness-value]
          :opt [:witness/anatomy
                :witness/failure-reason]))

(defn make-witness
  "Constructs a proof-carrying formedness witness."
  [valid? formedness-value & {:keys [anatomy failure-reason]}]
  {:witness/valid? valid?
   :witness/formedness-value formedness-value
   :witness/anatomy anatomy
   :witness/failure-reason failure-reason})
