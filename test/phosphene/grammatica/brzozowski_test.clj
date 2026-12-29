(ns phosphene.grammatica.brzozowski-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.spec.alpha :as s]
            [phosphene.grammatica.core :as core]
            [phosphene.grammatica.brzozowski :as brz]))

;; Define sample predicative specs
(s/def :test/determiner #{"the" "a" "every"})
(s/def :test/noun #{"cat" "dog" "philosopher"})
(s/def :test/verb #{"saw" "heard" "doubted"})

(deftest nullability-algebra-test
  (testing "Algebraic nullability properties"
    (is (false? (brz/nullable? [:empty])))
    (is (true? (brz/nullable? [:eps])))
    (is (false? (brz/nullable? (brz/atom-pred :test/noun))))
    (is (true? (brz/nullable? (brz/star-expr (brz/atom-pred :test/noun)))))
    (is (false? (brz/nullable? (brz/cat-expr (brz/atom-pred :test/determiner)
                                             (brz/atom-pred :test/noun)))))
    (is (true? (brz/nullable? (brz/alt-expr [:eps]
                                            (brz/atom-pred :test/noun)))))))

(deftest sequence-differentiation-test
  (testing "Parsing complex predicative sequence: Det Noun Verb Det Noun"
    (let [np (brz/cat-expr (brz/atom-pred :test/determiner :det)
                           (brz/atom-pred :test/noun :n))
          vp (brz/cat-expr (brz/atom-pred :test/verb :v)
                           np)
          clause (brz/cat-expr np vp)
          valid-stream ["the" "philosopher" "doubted" "every" "dog"]
          invalid-stream ["the" "philosopher" "doubted" "every" "rapidly"]]
      
      ;; 1. Valid sequence parses to full nullable residual
      (let [w1 (brz/parse-sequence clause valid-stream)]
        (is (true? (:witness/valid? w1)))
        (is (= valid-stream (:witness/formedness-value w1)))
        (is (nil? (:witness/failure-reason w1)))
        (is (s/valid? :gram/witness w1)))

      ;; 2. Invalid sequence localizes exact failing token and residual state
      (let [w2 (brz/parse-sequence clause invalid-stream)]
        (is (false? (:witness/valid? w2)))
        (is (= :transition-blocked (:witness/failure-reason w2)))
        (is (= "rapidly" (get-in w2 [:witness/anatomy :failed-at-token])))
        (is (= 4 (get-in w2 [:witness/anatomy :token-index])))
        (is (s/valid? :gram/witness w2))))))
