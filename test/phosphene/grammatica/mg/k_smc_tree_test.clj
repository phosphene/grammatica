(ns phosphene.grammatica.mg.k-smc-tree-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.spec.alpha :as s]
            [phosphene.grammatica.mg.derivation-tree :as dtree]
            [phosphene.grammatica.mg.k-smc-tree :as ktree]))

(deftest k-smc-capacity-and-validation-test
  (testing "Relaxed k-SMC preserves finite bound and allows up to k concurrent chains"
    (let [moving-chains [[[:-wh]] [[:-wh]]] ;; 2 concurrent -wh chains
          bound-1 (ktree/k-smc? 1 moving-chains)
          bound-2 (ktree/k-smc? 2 moving-chains)]
      (is (false? bound-1) "1-SMC rejects 2 concurrent -wh chains")
      (is (true? bound-2)  "2-SMC admits 2 concurrent -wh chains")
      
      ;; Verify Salvati finite capacity bound for k=2
      (let [cap-2 (ktree/k-smc-capacity-bound 2 4 3)]
        (is (= (* (inc (* 2 4)) 3) cap-2) "Finite state capacity (2*4+1)*3 = 27")))))

(deftest derivation-tree-c-command-test
  (testing "Derivation tree indexing and c-command relation"
    ;; Tree: merge(lex("see", [=d, v]), lex("who", [d, -wh]))
    (let [t (dtree/dtree-merge (dtree/dtree-lex "see" [:=d :v])
                               (dtree/dtree-lex "who" [:d :-wh]))
          indexed (ktree/index-tree-nodes t)]
      (is (= #{:root :root-l :root-r} (set (keys indexed))))
      (let [c (ktree/tree-c-command indexed)]
        ;; Sisters c-command each other
        (is (contains? c [:root-l :root-r]))
        (is (contains? c [:root-r :root-l]))))))

(deftest axis-b-m1-over-derivation-tree-test
  (testing "Axis B: Derivation tree M1 evaluation separates genuine intervener from sibling"
    ;; Tree structure with an intervening node:
    ;; Target X is at root-l
    ;; Intervener Z is at root-r-l
    ;; Origin Y is at root-r-r
    (let [y-leaf (dtree/dtree-lex "y" [:d])
          z-leaf (dtree/dtree-lex "z" [:d])
          x-leaf (dtree/dtree-lex "x" [:=d :c])
          vp (dtree/dtree-merge z-leaf y-leaf)
          tree (dtree/dtree-merge x-leaf vp)
          indexed (ktree/index-tree-nodes tree)]
      
      (is (contains? indexed :root-l))     ;; X
      (is (contains? indexed :root-r-l))   ;; Z
      (is (contains? indexed :root-r-r))   ;; Y

      ;; Set up feature map: Z is a blocker for :k/wh (Comp4 = 1)
      (let [fmap {:root-r-l {:k/wh :v/one}}
            res  (ktree/eval-dtree-minimality tree [:k/wh] fmap :root-l :root-r-r :k/wh)]
        ;; Z c-commands Y (:root-r-l -> :root-r-r) and does not c-command X (:root-l)
        ;; So Z is a genuine hierarchical intervener: Int(Z; X, Y) holds!
        (is (:witness/command? res))
        (is (= :v/zero (:witness/val4 res)) "Blocked by intervening Z in derivation tree")
        (is (= #{:root-r-l} (:witness/b1 res)))))))
