(ns phosphene.grammatica.mg.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.spec.alpha :as s]
            [phosphene.grammatica.mg.core :as mg]))

(deftest feature-classification-test
  (testing "Feature type identification and base extraction"
    (is (= :selector (mg/feature-type :=d)))
    (is (= :licensor (mg/feature-type :+wh)))
    (is (= :licensee (mg/feature-type :-k)))
    (is (= :category (mg/feature-type :v)))
    (is (= :d (mg/base-feature :=d)))
    (is (= :wh (mg/base-feature :+wh)))
    (is (= :k (mg/base-feature :-k)))))

(deftest smc-invariant-test
  (testing "SMC validates disjoint licensee leading features"
    (is (mg/smc-valid? [{:str "who" :gamma [:-wh]}
                        {:str "what" :gamma [:-k]}]))
    (is (not (mg/smc-valid? [{:str "who" :gamma [:-wh]}
                            {:str "which" :gamma [:-wh]}])))))

(deftest simple-merge-and-move-test
  (testing "Basic transitive VP and wh-movement derivation"
    ;; Lexicon:
    ;; C: selects =t, licenses +wh, projects category c
    ;; T: selects =v, selects =d (subject), projects category t
    ;; V: selects =d (object), projects category v
    (let [c (mg/make-lex "" [:=t :+wh :c])
          t (mg/make-lex "" [:=v :=d :t])
          v (mg/make-lex "praised" [:=d :v])
          d-obj (mg/make-lex "whom" [:d :-wh])
          d-subj (mg/make-lex "John" [:d])
          ;; 1. Merge transitive verb with moving wh-object
          vp (mg/mg-merge v d-obj)
          _ (is (some? vp))
          _ (is (= 1 (count (:moving vp))))
          ;; 2. Merge T head with VP
          t-bar (mg/mg-merge t vp)
          _ (is (some? t-bar))
          ;; 3. Merge subject John into specifier of TP
          tp (mg/mg-merge t-bar d-subj)
          _ (is (some? tp))
          ;; 4. Merge C head with TP
          cp-pre (mg/mg-merge c tp)
          _ (is (some? cp-pre))
          ;; 5. Move wh-object to spec of CP
          cp-final (mg/mg-move cp-pre)
          _ (is (some? cp-final))
          witness (mg/evaluate-derivation cp-final :c)]
      (is (= true (:witness/valid? witness)))
      (is (= "whom John praised" (:witness/formedness-value witness)))
      (is (= :move-discharge (get-in witness [:witness/anatomy :derivation :op]))))))
