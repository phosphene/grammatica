(ns phosphene.grammatica.minimality.saturation-test
  (:require [clojure.test :refer [deftest is testing]]
            [phosphene.grammatica.minimality.saturation :as sat]
            [phosphene.grammatica.minimality.kernel :as k]))

(def chain-3-nodes #{:n/x :n/z :n/y})
(def chain-3-command #{[:n/x :n/z] [:n/x :n/y] [:n/z :n/y]})
(def chain-3-kinds #{:k/wh :k/arg})

(deftest theorem-4-3-valence-slot-saturation-test
  (testing "Theorem 4.3: Binary valence slot saturation mechanics in 4"
    (let [init-slots (sat/init-valence-slot :k/wh)]
      (is (= {:k/wh :v/bot} init-slots) "Open slot initialized at bot")

      ;; Positive discharge
      (let [sat-pos (sat/discharge-feature init-slots :k/wh :v/one)]
        (is (= :v/one (get sat-pos :k/wh)) "bot (+) 1 = 1")
        
        ;; Idempotent re-discharge
        (is (= :v/one (get (sat/discharge-feature sat-pos :k/wh :v/one) :k/wh)))

        ;; Contradictory double discharge -> explicit top (clash!)
        (let [clash (sat/discharge-feature sat-pos :k/wh :v/zero)]
          (is (= :v/top (get clash :k/wh)) "1 (+) 0 = top (feature clash)"))))))

(deftest theorem-4-2-information-monotonicity-test
  (testing "Theorem 4.2: Information monotonicity under variable saturation"
    ;; M1 has unsaturated intervener z: Comp4(z, wh) = bot
    (let [comp-bot {[:n/z :k/wh] :v/bot}
          m1       {:nodes chain-3-nodes
                    :command chain-3-command
                    :kinds chain-3-kinds
                    :comp4 (fn [node kind] (get comp-bot [node kind] :v/zero))}
          
          ;; M1' saturates z positively: Comp4'(z, wh) = 1 (strict blocker)
          comp-pos {[:n/z :k/wh] :v/one}
          m1-prime {:nodes chain-3-nodes
                    :command chain-3-command
                    :kinds chain-3-kinds
                    :comp4 (fn [node kind] (get comp-pos [node kind] :v/zero))}]
      
      (is (sat/m1-info-le? m1 m1-prime) "M1 <=_k M1'")

      (let [res (sat/verify-admissibility-monotonicity m1 m1-prime :n/x :n/y :k/wh)]
        (is (= :v/bot (:adm1 res)) "Unsaturated evaluation is bot")
        (is (= :v/zero (:adm2 res)) "Saturated blocker evaluation is 0")
        (is (:monotonic? res) "bot <=_k 0 satisfies information monotonicity")))))
