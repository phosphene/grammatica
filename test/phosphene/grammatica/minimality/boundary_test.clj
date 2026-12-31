(ns phosphene.grammatica.minimality.boundary-test
  (:require [clojure.test :refer [deftest is testing]]
            [phosphene.grammatica.minimality.boundary :as bnd]))

(deftest boundary-specimen-separation-test
  (testing "GRAM-ARCH-007: Constructive separation between Hierarchical M1 and Stabler SMC"
    (let [res (bnd/evaluate-boundary-specimen)]
      ;; Under Hierarchical M1: Sibling z does not command y, so Int(z; x, y) is false
      (is (:m1/admissible? res) "Hierarchical M1 permits non-commanding sibling")
      (is (= :v/one (:m1/val4 res)))
      (is (empty? (:m1/blockers res)))

      ;; Under Workspace SMC: Two concurrent -wh chains trigger 1-SMC violation
      (is (:smc/blocked? res) "Stabler SMC rejects concurrent wh-chains regardless of hierarchy")
      (is (= 1 (count (:smc/blockers res)))))))
