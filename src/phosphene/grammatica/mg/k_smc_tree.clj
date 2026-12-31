(ns phosphene.grammatica.mg.k-smc-tree
  "Axis B: k-SMC Regularity & Derivation Tree Hierarchical M1 Evaluation.
   Implements:
     1. Relaxed k-SMC (k >= 1): Allows up to k concurrent chains per licensee feature.
        Salvati finiteness guarantee is preserved: |chains| <= k * |Base| + 1,
        so category space C is finite and derivation trees T_der(G) remain a regular tree language.
     2. Derivation Tree Geometry Extraction: Computes exact c-command relation C_tree subset of V x V
        directly over the derivation tree nodes.
     3. Three-Tuple M1 Evaluation over T_der: Evaluates hierarchical intervention
        Int(z; x, y) = C(z, y) /\\ not C(z, x) on derivation tree positions,
        separating genuine c-command interveners from non-c-commanding sibling chains (Case 5)
        while preserving bottom-up finite-state tree automaton regularity."
  (:require [clojure.spec.alpha :as s]
            [phosphene.grammatica.minimality.bilattice :as bi]
            [phosphene.grammatica.minimality.kernel :as k]
            [phosphene.grammatica.mg.derivation-tree :as dtree]))

;; ============================================================================
;; 1. k-SMC WORKSPACE INVARIANT
;; ============================================================================

(defn k-smc?
  "Checks whether moving chains satisfy k-SMC:
   at most k moving chains may share the same leading licensee feature.
   For standard Stabler MG, k = 1."
  [k-bound moving-deltas]
  (let [leading (map first moving-deltas)
        freqs (frequencies leading)]
    (every? (fn [[_ cnt]] (<= cnt k-bound)) freqs)))

(defn k-smc-capacity-bound
  "Salvati upper bound under k-SMC:
   max-chains = k * |Feat| + 1
   max-unchecked = (k * |Feat| + 1) * n"
  [k-bound num-features n-max-bundle]
  (* (inc (* k-bound num-features)) n-max-bundle))

;; ============================================================================
;; 2. DERIVATION TREE NODE ADDRESSING & GEOMETRY
;; ============================================================================

;; We represent nodes in derivation tree tau as addresses (e.g. :root, :l, :r, :ll...)
(defn index-tree-nodes
  "Recursively assigns unique address IDs to derivation tree nodes:
   Returns a map {addr-id -> node-spec}."
  ([node] (index-tree-nodes node :root))
  ([node path]
   (case (:mg.tree/op node)
     :lex
     {path (assoc node :node/id path)}

     :move
     (let [child-nodes (index-tree-nodes (:mg.tree/child node) (keyword (str (name path) "-c")))]
       (assoc child-nodes path (assoc node :node/id path)))

     :merge
     (let [left-nodes  (index-tree-nodes (:mg.tree/left node)  (keyword (str (name path) "-l")))
           right-nodes (index-tree-nodes (:mg.tree/right node) (keyword (str (name path) "-r")))]
       (merge left-nodes right-nodes {path (assoc node :node/id path)})))))

(defn tree-c-command
  "Computes standard tree c-command over derivation tree address nodes:
   Node A c-commands B iff:
     1. A does not dominate B, and B does not dominate A (A != B and neither is an ancestor of the other).
     2. The lowest branching ancestor of A dominates B.
   In binary Merge [P [L R]]: L c-commands R and all descendants of R;
   R c-commands L and all descendants of L."
  [node-map]
  (let [all-ids (keys node-map)
        dominates? (fn [anc desc]
                     (and (not= anc desc)
                          (clojure.string/starts-with? (name desc) (name anc))))
        branching-parent (fn [id]
                           ;; Parent is obtained by stripping last suffix (-l, -r, -c)
                           (let [s (name id)]
                             (when (clojure.string/includes? s "-")
                               (keyword (subs s 0 (clojure.string/last-index-of s "-"))))))]
    (set (for [a all-ids
               b all-ids
               :when (and (not= a b)
                          (not (dominates? a b))
                          (not (dominates? b a)))
               :let [parent-a (branching-parent a)]
               :when (and parent-a (or (= parent-a b) (dominates? parent-a b)))]
           [a b]))))

;; ============================================================================
;; 3. EVALUATING M1 OVER DERIVATION TREE (AXIS B)
;; ============================================================================

(defn build-tree-m1-structure
  "Constructs an M1 structure M_1(tau) directly from derivation tree tau:
     V = tree address nodes
     C = tree-c-command relation
     K = feature kinds
     Comp4 = feature map over tree nodes."
  [dtree kinds feature-map]
  (let [indexed (index-tree-nodes dtree)
        nodes   (set (keys indexed))
        command (tree-c-command indexed)]
    {:nodes nodes
     :command command
     :kinds (set kinds)
     :comp4 (fn [n k] (get-in feature-map [n k] :v/zero))}))

(defn eval-dtree-minimality
  "Evaluates three-tuple M1 minimality between target node x and origin node y
   for feature kind k directly inside the derivation tree tau."
  [dtree kinds feature-map x-id y-id k]
  (let [m1 (build-tree-m1-structure dtree kinds feature-map)]
    (k/eval-1 m1 x-id y-id k)))
