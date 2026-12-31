(ns phosphene.grammatica.mg.derivation-tree-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.spec.alpha :as s]
            [phosphene.grammatica.mg.core :as mg]
            [phosphene.grammatica.mg.derivation-tree :as dtree]))

(deftest dtree-node-specs-test
  (testing "Derivation tree node specifications (Sigma_der = Lex U {merge, move})"
    (let [lex-who  (dtree/dtree-lex "who" [:d :-wh])
          lex-see  (dtree/dtree-lex "see" [:=d :v])
          t-merge  (dtree/dtree-merge lex-see lex-who)
          t-move   (dtree/dtree-move t-merge :+wh)]
      (is (s/valid? :mg.tree/node lex-who))
      (is (s/valid? :mg.tree/node lex-see))
      (is (s/valid? :mg.tree/node t-merge))
      (is (s/valid? :mg.tree/node t-move)))))

(deftest smc-profile-and-salvati-regime-test
  (testing "Workspace SMC profile and Salvati complexity regime classification"
    ;; 1. Satisfied SMC workspace (distinct licensees)
    (let [chains-valid [{:str "who" :gamma [:-wh]}
                        {:str "every problem" :gamma [:-foc]}]
          prof-valid   (dtree/moving-chains-profile chains-valid)]
      (is (= :smc-satisfied (:mg.smc/status prof-valid)))
      (is (empty? (:mg.smc/conflicting-features prof-valid)))
      (is (s/valid? :mg.smc/profile prof-valid))
      (is (= :mildly-context-sensitive (dtree/complexity-regime true))))

    ;; 2. Violated SMC workspace (conflicting -wh licensees)
    (let [chains-invalid [{:str "who" :gamma [:-wh]}
                          {:str "which problem" :gamma [:-wh]}]
          prof-invalid   (dtree/moving-chains-profile chains-invalid)]
      (is (= :smc-violated (:mg.smc/status prof-invalid)))
      (is (= [:wh] (:mg.smc/conflicting-features prof-invalid)))
      (is (s/valid? :mg.smc/profile prof-invalid))
      (is (= :mell-intractable (dtree/complexity-regime false))))))

(deftest dtree-evaluation-homomorphism-test
  (testing "Evaluating a complete derivation tree into an expression and surface yield"
    ;; Tree: move(merge(lex(did, [=v +wh c]), merge(lex(see, [=d v]), lex(who, [d -wh]))))
    (let [lex-who (dtree/dtree-lex "who" [:d :-wh])
          lex-see (dtree/dtree-lex "see" [:=d :v])
          vp      (dtree/dtree-merge lex-see lex-who)
          lex-did (dtree/dtree-lex "did" [:=v :+wh :c])
          cp-pre  (dtree/dtree-merge lex-did vp)
          cp-tree (dtree/dtree-move cp-pre :+wh)]
      
      ;; Verify evaluation
      (let [result-expr (dtree/eval-dtree cp-tree)]
        (is (some? result-expr))
        (is (s/valid? :mg/expression result-expr))
        (is (= "who did see" (:str (mg/get-head result-expr))))
        (is (= [:c] (:gamma (mg/get-head result-expr))))
        (is (empty? (:moving result-expr))))

      ;; Verify yield homomorphism
      (let [yield (dtree/dtree-yield cp-tree :c)]
        (is (= "who did see" yield))))))

(deftest dtree-smc-failure-evaluation-test
  (testing "Derivation tree containing SMC violation fails to evaluate (returns nil)"
    ;; Attempting to merge a VP that accumulates two -wh moving chains
    (let [lex-who1 (dtree/dtree-lex "who" [:d :-wh])
          lex-who2 (dtree/dtree-lex "which" [:d :-wh])
          lex-v    (dtree/dtree-lex "introduce" [:=d :=d :v])
          vp-bad   (dtree/dtree-merge (dtree/dtree-merge lex-v lex-who1) lex-who2)]
      (is (nil? (dtree/eval-dtree vp-bad)))
      (is (nil? (dtree/dtree-yield vp-bad :v))))))
