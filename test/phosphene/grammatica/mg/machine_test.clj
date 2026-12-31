(ns phosphene.grammatica.mg.machine-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.spec.alpha :as s]
            [phosphene.grammatica.mg.machine :as machine]))

(deftest syntactic-object-specs-test
  (testing "Syntactic Object (SO) Leaf, Set Merge, and Pair Merge constructors"
    (let [n-book (machine/make-leaf "book" :N #{:!case})
          d-the  (machine/make-leaf "the" :D #{:def})
          dp     (machine/set-merge d-the n-book :D)
          adj    (machine/make-leaf "quickly" :Adv #{:adjunct})
          vp     (machine/pair-merge adj dp)]
      (is (s/valid? :so/object n-book))
      (is (s/valid? :so/object d-the))
      (is (s/valid? :so/object dp))
      (is (= :set (:so/kind dp)))
      (is (= :D (:so/label dp)))
      (is (s/valid? :so/object vp))
      (is (= :pair (:so/kind vp)))
      (is (= :D (:so/label vp))))))

(deftest machine-state-and-esm-test
  (testing "Tripartite machine state M = (SO, K, LIs) and External Set Merge (ESM)"
    (let [so-obj (machine/make-leaf "who" :D #{:!wh})
          v-see  (machine/make-leaf "see" :V #{:transitive})
          state0 (machine/make-machine-state so-obj [v-see])]
      (is (s/valid? :machine/state state0))
      (is (= 1 (count (:machine/k-stack state0))) "Unvalued !wh pushed to K stack")
      (is (= 1 (count (:machine/lis state0))))
      
      ;; Apply ESM
      (let [state1 (machine/apply-esm state0 :V)]
        (is (some? state1))
        (is (s/valid? :machine/state state1))
        (is (= :set (:so/kind (:machine/so state1))))
        (is (= :V (:so/label (:machine/so state1))))
        (is (empty? (:machine/lis state1)))))))

(deftest machine-ism-and-stack-non-deletion-test
  (testing "Internal Set Merge (ISM) preserves non-deletion stack invariant"
    (let [so-wh  (machine/make-leaf "who" :D #{:!wh})
          c-head (machine/make-leaf "C" :C #{:probe-wh})
          state0 {:machine/so c-head
                  :machine/k-stack [so-wh]
                  :machine/lis []}
          state1 (machine/apply-ism state0 (fn [b] (contains? (:so/features b) :!wh)) :C)]
      (is (some? state1))
      (is (= :set (:so/kind (:machine/so state1))))
      (is (= [so-wh] (:machine/k-stack state1)) "Stack non-deletion: K is preserved for further operations"))))

(deftest machine-epm-adjunction-test
  (testing "External Pair Merge (EPM) creates asymmetric <adjunct, head> structure"
    (let [vp-so  (machine/make-leaf "read books" :VP #{:predicate})
          adv-li (machine/make-leaf "quietly" :Adv #{:adjunct})
          state0 (machine/make-machine-state vp-so [adv-li])
          state1 (machine/apply-epm state0)]
      (is (some? state1))
      (is (= :pair (:so/kind (:machine/so state1))))
      (is (= :VP (:so/label (:machine/so state1))))
      (is (= "quietly" (:so/token (:so/first (:machine/so state1))))))))

(deftest decision-procedure-p-run-test
  (testing "Deterministic decision procedure P resolves transition sequence to HALT"
    (let [dp-who (machine/make-leaf "who" :D #{:!wh})
          v-did  (machine/make-leaf "see" :V #{:transitive})
          c-comp (machine/make-leaf "did" :C #{:probe-wh})
          state0 (machine/make-machine-state dp-who [v-did c-comp])
          result (machine/run-machine state0)]
      (is (s/valid? :machine/state result))
      (is (:machine/halted result))
      (is (not (:machine/crashed result))))))
