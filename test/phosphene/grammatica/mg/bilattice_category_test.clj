(ns phosphene.grammatica.mg.bilattice-category-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.spec.alpha :as s]
            [phosphene.grammatica.mg.bilattice-category :as bcat]
            [phosphene.grammatica.mg.category :as cat]))

(deftest axis-a-fourfold-witness-differentiation-test
  (testing "Axis A: Fourfold categorization of Merge_1 and Merge_2"
    ;; 1. Clean Admissible Transition (:v/one)
    (let [c1 [[:=d :v]]
          c2 [[:d]]
          w1 (bcat/deduce-cat-merge-1 c1 c2)]
      (is (= :v/one (:cat.witness/val4 w1)))
      (is (= :admissible (:cat.witness/status w1)))
      (is (= [[:v]] (:cat.witness/category w1)))
      ;; Preserves bare category result
      (is (= (cat/cat-merge-1 c1 c2) (bcat/project-to-boolean-category w1))))

    ;; 2. Categorical Selector Mismatch (:v/zero)
    (let [c1 [[:=v :c]]
          c2 [[:d]]
          w0 (bcat/deduce-cat-merge-1 c1 c2)]
      (is (= :v/zero (:cat.witness/val4 w0)))
      (is (= :mismatch (:cat.witness/status w0)))
      (is (= :selector-mismatch (:cat.witness/reason w0)))
      (is (nil? (bcat/project-to-boolean-category w0))))

    ;; 3. Unsaturated Selector / Open Variable (:v/bot)
    (let [c1 [[:v/bot :v]]
          c2 [[:d]]
          wbot (bcat/deduce-cat-merge-1 c1 c2)]
      (is (= :v/bot (:cat.witness/val4 wbot)))
      (is (= :unsaturated (:cat.witness/status wbot)))
      (is (= :unsaturated-selector (:cat.witness/reason wbot)))
      (is (nil? (bcat/project-to-boolean-category wbot))))

    ;; 4. Explicit SMC Clash Witness (:v/top)
    ;; Merging who2 [d -wh] into a VP that already accumulates who1 [d -wh]
    (let [c-vp [[:=d :v] [:-wh]]
          c-who [[:d :-wh]]
          wtop (bcat/deduce-cat-merge-2 c-vp c-who)]
      (is (= :v/top (:cat.witness/val4 wtop)))
      (is (= :clash (:cat.witness/status wtop)))
      (is (= :smc-clash (:cat.witness/reason wtop)))
      (is (= [:-wh] (:cat.witness/clash-features wtop)))
      (is (nil? (bcat/project-to-boolean-category wtop))))))

(deftest axis-a-move-clash-test
  (testing "Axis A: Move_1 distinguishes mismatch from multiple matching licensees"
    ;; Clean move
    (let [c [[:+wh :c] [:-wh]]
          w (bcat/deduce-cat-move-1 c)]
      (is (= :v/one (:cat.witness/val4 w)))
      (is (= [[:c]] (:cat.witness/category w))))

    ;; No matching licensee (:v/zero)
    (let [c [[:+wh :c] [:-foc]]
          w (bcat/deduce-cat-move-1 c)]
      (is (= :v/zero (:cat.witness/val4 w)))
      (is (= :mismatch (:cat.witness/status w)))
      (is (= :no-matching-licensee (:cat.witness/reason w))))

    ;; Multiple matching licensees (:v/top)
    (let [c [[:+wh :c] [:-wh] [:-wh]]
          w (bcat/deduce-cat-move-1 c)]
      (is (= :v/top (:cat.witness/val4 w)))
      (is (= :clash (:cat.witness/status w)))
      (is (= :multiple-matching-licensees (:cat.witness/reason w)))
      (is (= [:-wh] (:cat.witness/clash-features w))))))
