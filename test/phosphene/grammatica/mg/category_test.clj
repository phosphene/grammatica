(ns phosphene.grammatica.mg.category-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.spec.alpha :as s]
            [phosphene.grammatica.mg.chain :as chain]
            [phosphene.grammatica.mg.category :as cat]))

(deftest category-projection-and-monotonicity-test
  (testing "Kobele (2019, Section 5.2.2) Category projection and monotonic non-growth"
    (let [e1 (chain/rule-select {:w "see" :delta [:=d :v]})
          e2 (chain/rule-select {:w "Mary" :delta [:d]})
          c1 (cat/cat-of e1)
          c2 (cat/cat-of e2)]
      (is (= [[:=d :v]] c1))
      (is (= [[:d]] c2))
      (is (= 2 (cat/total-unchecked-features c1)))
      (is (= 1 (cat/total-unchecked-features c2)))

      ;; Apply Merge1
      (let [res (chain/rule-merge-1 e1 e2)
            c-res (cat/cat-of res)]
        (is (= [[:v]] c-res))
        (is (= 1 (cat/total-unchecked-features c-res)))
        (is (< (cat/total-unchecked-features c-res)
               (+ (cat/total-unchecked-features c1)
                  (cat/total-unchecked-features c2)))
            "Feature count strictly decreases upon rule application")))))

(deftest salvage-capacity-bound-test
  (testing "Salvati (2011, Footnote 6) unchecked feature capacity bound"
    (let [k-features 4   ;; #{d, =d, +wh, -wh}
          n-bundle 3     ;; max lexical length
          cat-valid [[:c] [:-wh]]
          cat-invalid (vec (repeat 10 [:-wh]))]
      (is (= 12 (cat/smc-max-unchecked-bound k-features n-bundle)))
      (is (cat/satisfies-capacity-bound? cat-valid k-features n-bundle))
      (is (not (cat/satisfies-capacity-bound? cat-invalid k-features n-bundle))))))

(deftest functionality-homomorphism-test
  (testing "cat(op) is functional: cat(op(e1, e2)) == cat-op(cat(e1), cat(e2))"
    ;; Merge1
    (let [e1 (chain/rule-select {:w "see" :delta [:=d :v]})
          e2 (chain/rule-select {:w "Mary" :delta [:d]})]
      (is (cat/verify-functionality-homomorphism chain/rule-merge-1 cat/cat-merge-1 e1 e2)))

    ;; Merge2
    (let [e1 (chain/rule-select {:w "see" :delta [:=d :v]})
          e2 (chain/rule-select {:w "who" :delta [:d :-wh]})]
      (is (cat/verify-functionality-homomorphism chain/rule-merge-2 cat/cat-merge-2 e1 e2)))

    ;; Move1
    (let [lex-see (chain/rule-select {:w "see" :delta [:=d :v]})
          lex-who (chain/rule-select {:w "who" :delta [:d :-wh]})
          vp      (chain/rule-merge-2 lex-see lex-who)
          lex-c   (chain/rule-select {:w "did" :delta [:=v :+wh :c]})
          cp-pre  (chain/rule-merge-1 lex-c vp)]
      (is (cat/verify-functionality-homomorphism chain/rule-move-1 cat/cat-move-1 cp-pre)))))
