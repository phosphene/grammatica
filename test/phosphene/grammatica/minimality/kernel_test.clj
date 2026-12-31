(ns phosphene.grammatica.minimality.kernel-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.spec.alpha :as s]
            [phosphene.grammatica.minimality.bilattice :as bi]
            [phosphene.grammatica.minimality.kernel :as k]))

(deftest bilattice-algebra-test
  (testing "Belnap-Dunn 4 truth and information lattice operations"
    ;; Truth negation
    (is (= :v/one (bi/neg-t :v/zero)))
    (is (= :v/zero (bi/neg-t :v/one)))
    (is (= :v/bot (bi/neg-t :v/bot)))
    (is (= :v/top (bi/neg-t :v/top)))

    ;; Truth meet and join
    (is (= :v/zero (bi/meet-t :v/zero :v/one)))
    (is (= :v/zero (bi/meet-t :v/bot :v/top)) "bot /\\ top = 0")
    (is (= :v/one  (bi/join-t :v/bot :v/top)) "bot \\/ top = 1")
    (is (= :v/bot  (bi/meet-t :v/bot :v/one)))
    (is (= :v/top  (bi/meet-t :v/top :v/one)))

    ;; Information join (merge / consensus)
    (is (= :v/top (bi/join-k :v/zero :v/one)) "0 (+) 1 = top")
    (is (= :v/zero (bi/join-k :v/bot :v/zero)) "bot is identity for (+)")
    (is (= :v/one (bi/join-k :v/bot :v/one)))
    (is (= :v/bot (bi/meet-k :v/zero :v/one)) "0 (x) 1 = bot")))

(deftest lossy-binary-projection-test
  (testing "Binary projection policies pi_2: 4 -> 2"
    ;; Strict
    (is (= :v/zero (bi/project-pi2 :strict :v/zero)))
    (is (= :v/one  (bi/project-pi2 :strict :v/one)))
    (is (nil?      (bi/project-pi2 :strict :v/bot)))
    (is (nil?      (bi/project-pi2 :strict :v/top)))

    ;; Pessimistic (closed-world)
    (is (= :v/zero (bi/project-pi2 :pessimistic :v/bot)))
    (is (= :v/zero (bi/project-pi2 :pessimistic :v/top)))
    (is (= :v/one  (bi/project-pi2 :pessimistic :v/one)))

    ;; Optimistic (permissive)
    (is (= :v/one  (bi/project-pi2 :optimistic :v/bot)))
    (is (= :v/one  (bi/project-pi2 :optimistic :v/top)))
    (is (= :v/zero (bi/project-pi2 :optimistic :v/zero)))))

;; Canonical 3-node chain fixture: x -> z -> y
(def chain-3-nodes #{:n/x :n/z :n/y})
(def chain-3-command #{[:n/x :n/z] [:n/x :n/y] [:n/z :n/y]})
(def chain-3-kinds #{:k/wh :k/arg :k/head})

(deftest canonical-diagnostic-suite-m0-and-m1-test
  (testing "Canonical 3-node diagnostic suite (Section 6 of formal kernel)"
    ;; Case 1: Pure Binary Admissible (z is 0)
    (let [comp4 {[:n/z :k/wh] :v/zero}
          m1    {:nodes chain-3-nodes
                 :command chain-3-command
                 :kinds chain-3-kinds
                 :comp4 (fn [node kind] (get comp4 [node kind] :v/zero))}
          w1    (k/eval-1 m1 :n/x :n/y :k/wh)]
      (is (:witness/command? w1))
      (is (= :v/one (:witness/val4 w1)))
      (is (= #{:n/z} (:witness/b0 w1)))
      (is (empty? (:witness/b1 w1))))

    ;; Case 2: Pure Binary Blocked (z is 1)
    (let [comp4 {[:n/z :k/wh] :v/one}
          m1    {:nodes chain-3-nodes
                 :command chain-3-command
                 :kinds chain-3-kinds
                 :comp4 (fn [node kind] (get comp4 [node kind] :v/zero))}
          w1    (k/eval-1 m1 :n/x :n/y :k/wh)]
      (is (:witness/command? w1))
      (is (= :v/zero (:witness/val4 w1)))
      (is (= #{:n/z} (:witness/b1 w1)))
      (is (empty? (:witness/b0 w1))))

    ;; Case 3: Unsaturated Variable / Unknown (z is bot)
    (let [comp4 {[:n/z :k/wh] :v/bot}
          m1    {:nodes chain-3-nodes
                 :command chain-3-command
                 :kinds chain-3-kinds
                 :comp4 (fn [node kind] (get comp4 [node kind] :v/zero))}
          w1    (k/eval-1 m1 :n/x :n/y :k/wh)]
      (is (:witness/command? w1))
      (is (= :v/bot (:witness/val4 w1)))
      (is (= #{:n/z} (:witness/bbot w1)))
      ;; Under binary projections:
      (is (= :v/zero (bi/project-pi2 :pessimistic (:witness/val4 w1))))
      (is (= :v/one  (bi/project-pi2 :optimistic (:witness/val4 w1))))
      (is (nil?      (bi/project-pi2 :strict (:witness/val4 w1)))))

    ;; Case 4: Overdetermined / Graded Conflict (z is top)
    (let [comp4 {[:n/z :k/wh] :v/top}
          m1    {:nodes chain-3-nodes
                 :command chain-3-command
                 :kinds chain-3-kinds
                 :comp4 (fn [node kind] (get comp4 [node kind] :v/zero))}
          w1    (k/eval-1 m1 :n/x :n/y :k/wh)]
      (is (:witness/command? w1))
      (is (= :v/top (:witness/val4 w1)))
      (is (= #{:n/z} (:witness/btop w1))))

    ;; Case 5: Non-Intervening Sibling (z commands neither y nor x)
    ;; C' = {[:n/x :n/y], [:n/x :n/z]} -> I(x, y) = empty -> vacuous admissibility (:v/one)
    (let [c-sibling #{[:n/x :n/y] [:n/x :n/z]}
          comp4     {[:n/z :k/wh] :v/one}
          m1        {:nodes chain-3-nodes
                     :command c-sibling
                     :kinds chain-3-kinds
                     :comp4 (fn [node kind] (get comp4 [node kind] :v/zero))}
          w1        (k/eval-1 m1 :n/x :n/y :k/wh)]
      (is (:witness/command? w1))
      (is (= :v/one (:witness/val4 w1)))
      (is (empty? (:witness/b1 w1)) "Sibling does not intervene under Int(z; x, y)"))))

(deftest conservative-extension-theorem-test
  (testing "Theorem 4.1: Conservative extension of M0 inside M1"
    (let [comp0 {[:n/z :k/wh] :v/one}
          m0    {:nodes chain-3-nodes
                 :command chain-3-command
                 :kinds chain-3-kinds
                 :comp (fn [node kind] (get comp0 [node kind] :v/zero))}
          w0    (k/eval-0 m0 :n/x :n/y :k/wh)
          m1    (k/lift-m0->m1 m0)
          w1    (k/eval-1 m1 :n/x :n/y :k/wh)]
      ;; M0 blocked
      (is (= :status/blocked (:witness/status w0)))
      (is (= #{:n/z} (:witness/blockers w0)))

      ;; M1 evaluation matches
      (is (= :v/zero (:witness/val4 w1)))
      (is (= (:witness/blockers w0) (:witness/b1 w1)))
      (is (empty? (:witness/bbot w1)))
      (is (empty? (:witness/btop w1))))))
