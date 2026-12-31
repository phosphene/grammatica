(ns phosphene.grammatica.minimality.boundary
  "Boundary Specimen Analysis: Hierarchical 3-Tuple Intervention vs. Workspace 2-Tuple SMC.
   Demonstrates constructive separation (GRAM-ARCH-007):
     - In M0 / M1, non-c-commanding siblings do not intervene: Int(z; x, y) is false,
       so Adm_4 is admissible (1).
     - In Minimalist Grammars (Stabler 1997), Shortest Move Constraint (SMC) collapses
       Int(z; x, y) to workspace co-presence z != x under complete irreflexive command C_SMC,
       blocking concurrent licensee chains even when no dominance/command exists."
  (:require [clojure.spec.alpha :as s]
            [phosphene.grammatica.minimality.bilattice :as bi]
            [phosphene.grammatica.minimality.kernel :as k]))

;; ============================================================================
;; 1. HIERARCHICAL SIBLING SPECIMEN (M0 / M1)
;; ============================================================================

(defn make-sibling-tree-fixture
  "Constructs phrase marker [X [Z Y]] where X c-commands Z and Y,
   but sisters Z and Y do NOT c-command each other (or mutually command each other,
   failing the asymmetric clause Int(z; x, y) = C(z, y) /\\ not C(z, x)).
   Target x commands y; candidate sibling z does not command y."
  []
  {:nodes #{:n/x :n/z :n/y}
   :command #{[:n/x :n/y] [:n/x :n/z]}
   :kinds #{:k/wh}})

;; ============================================================================
;; 2. STABLER SMC DEGENERATE COMMAND WORKSPACE (2-TUPLE REDUCTION)
;; ============================================================================

(defn smc-workspace-command
  "Under Stablerian SMC, the command relation C_SMC over active chains W
   is the complete irreflexive relation C_SMC = { (u, v) in W x W | u != v }.
   Dominance and tree geometry are discarded."
  [nodes]
  (set (for [u nodes
             v nodes
             :when (not= u v)]
         [u v])))

(defn smc-blockers
  "Stabler SMC blocker predicate over workspace chains:
   Block_SMC(x, f) = { z in W \\ {x} | licensee(z) == -f }."
  [active-chains target-chain target-feature]
  (set (filter (fn [chain]
                 (and (not= chain target-chain)
                      (= (:feature chain) target-feature)))
               active-chains)))

(defn evaluate-boundary-specimen
  "Compares hierarchical M1 evaluation with Stabler SMC on identical features."
  []
  (let [fixture (make-sibling-tree-fixture)
        ;; Both x and z bear feature :k/wh
        comp4   {[:n/z :k/wh] :v/one
                 [:n/x :k/wh] :v/one}
        m1      (assoc fixture :comp4 (fn [n k] (get comp4 [n k] :v/zero)))
        
        ;; 1. Evaluate under Hierarchical M1
        w-m1    (k/eval-1 m1 :n/x :n/y :k/wh)
        
        ;; 2. Evaluate under Stabler 2-Tuple Workspace SMC
        chains  [{:id :n/x :feature :k/wh}
                 {:id :n/z :feature :k/wh}]
        smc-blk (smc-blockers chains {:id :n/x :feature :k/wh} :k/wh)]
    {:m1/admissible? (= :v/one (:witness/val4 w-m1))
     :m1/val4        (:witness/val4 w-m1)
     :m1/blockers    (:witness/b1 w-m1)
     :smc/blocked?   (boolean (seq smc-blk))
     :smc/blockers   smc-blk}))
