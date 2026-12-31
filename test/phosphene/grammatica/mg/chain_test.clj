(ns phosphene.grammatica.mg.chain-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.spec.alpha :as s]
            [phosphene.grammatica.mg.chain :as chain]))

(deftest feature-classification-test
  (testing "Kobele (2019, Section 5.2.1) feature taxonomy"
    (is (= :attractor-selection (chain/feature-type :=d)))
    (is (= :attractee-selection (chain/feature-type :d)))
    (is (= :attractor-licensing (chain/feature-type :+wh)))
    (is (= :attractee-licensing (chain/feature-type :-wh)))
    (is (= :d (chain/base-feat :=d)))
    (is (= :wh (chain/base-feat :+wh)))))

(deftest select-and-merge1-test
  (testing "Select and Merge1: head-complement linear concatenation"
    (let [lex-see (chain/rule-select {:w "see" :delta [:=d :v]})
          lex-mary (chain/rule-select {:w "Mary" :delta [:d]})
          vp (chain/rule-merge-1 lex-see lex-mary)]
      (is (some? vp))
      (is (= 1 (count vp)))
      (is (= "see Mary" (:w (first vp))))
      (is (= [:v] (:delta (first vp)))))))

(deftest merge2-and-move1-test
  (testing "Merge2 (extract moving chain) and Move1 (final movement discharge)"
    ;; Lexical items
    (let [lex-see (chain/rule-select {:w "see" :delta [:=d :v]})
          lex-who (chain/rule-select {:w "who" :delta [:d :-wh]})
          
          ;; Merge2 applies because who has remaining features [-wh]
          vp (chain/rule-merge-2 lex-see lex-who)]
      (is (some? vp))
      (is (= 2 (count vp)) "VP contains head 'see' and moving chain 'who'")
      (is (= "see" (:w (first vp))))
      (is (= [:v] (:delta (first vp))))
      (is (= "who" (:w (second vp))))
      (is (= [:-wh] (:delta (second vp))))

      ;; Merge C head: did [=v +wh c]
      (let [lex-c (chain/rule-select {:w "did" :delta [:=v :+wh :c]})
            cp-pre (chain/rule-merge-1 lex-c vp)]
        (is (some? cp-pre))
        (is (= 2 (count cp-pre)))
        (is (= "did see" (:w (first cp-pre))))
        (is (= [:+wh :c] (:delta (first cp-pre))))
        (is (= "who" (:w (second cp-pre))))

        ;; Move1 applies to discharge +wh and -wh
        (let [cp (chain/rule-move-1 cp-pre)]
          (is (some? cp))
          (is (= 1 (count cp)))
          (is (= "who did see" (:w (first cp))))
          (is (= [:c] (:delta (first cp)))))))))

(deftest smc-enforcement-test
  (testing "SMC partiality: operations return nil if output violates pairwise distinctness"
    ;; Merge two distinct moving chains both bearing -wh
    (let [lex-intro (chain/rule-select {:w "introduce" :delta [:=d :=d :v]})
          lex-who1 (chain/rule-select {:w "who" :delta [:d :-wh]})
          lex-who2 (chain/rule-select {:w "which" :delta [:d :-wh]})
          vp1 (chain/rule-merge-2 lex-intro lex-who1)
          ;; Attempting to merge second -wh chain should fail SMC
          vp2 (chain/rule-merge-2 vp1 lex-who2)]
      (is (some? vp1))
      (is (nil? vp2) "Merge2 returns nil when SMC is violated"))))
