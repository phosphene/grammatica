(ns phosphene.grammatica.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.spec.alpha :as s]
            [phosphene.grammatica.core :as gram]))

(deftest witness-contract-test
  (testing "Proof-carrying formedness witness conforms to spec"
    (let [w (gram/make-witness true "the cat arrived"
                               :anatomy {:step 1}
                               :failure-reason nil)]
      (is (s/valid? :gram/witness w))
      (is (= true (:witness/valid? w)))
      (is (= "the cat arrived" (:witness/formedness-value w))))))

(deftest grammar-triple-contract-test
  (testing "Top-level grammar triple conforms to spec"
    (let [g {:gram/id :test-mg
             :gram/formedness-kind :proof-theoretic
             :gram/carrier-space :trees
             :gram/rules [:merge :move]}]
      (is (s/valid? :gram/grammar-triple g)))))
