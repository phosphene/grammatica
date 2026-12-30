(ns phosphene.grammatica.compiler-test
  (:require [clojure.test :refer [deftest is testing]]
            [clojure.spec.alpha :as s]
            [phosphene.grammatica.compiler :as cmp]))

(deftest token-specification-test
  (testing "Token definition and instance contracts"
    (let [t-ident (cmp/token-def :identifier #"[a-zA-Z_][a-zA-Z0-9_]*"
                                {:description "Alphanumeric identifier"})
          t-plus  (cmp/token-def :plus "+"
                                {:description "Addition operator"})
          t-ws    (cmp/token-def :whitespace #"\s+"
                                {:ignore? true :description "Ignored whitespace"})]
      (is (s/valid? :token/definition t-ident))
      (is (s/valid? :token/definition t-plus))
      (is (s/valid? :token/definition t-ws))
      
      (let [inst {:token/id :identifier
                  :token/image "variable_name"
                  :token/span [12 25]}]
        (is (s/valid? :token/instance inst))))))

(deftest ebnf-and-production-test
  (testing "EBNF element and production composition"
    (let [elem-term (cmp/ebnf-elem :production :term :one)
          elem-plus (cmp/ebnf-elem :token :plus :one)
          elem-expr (cmp/ebnf-elem :production :expr :opt)
          alt-add   (cmp/prod-alt [elem-term elem-plus elem-expr] :addition)
          alt-base  (cmp/prod-alt [elem-term] :base-term)
          prod-expr (cmp/production-def :expr [alt-add alt-base])]
      (is (s/valid? :ebnf/element elem-term))
      (is (s/valid? :ebnf/element elem-plus))
      (is (s/valid? :ebnf/element elem-expr))
      (is (s/valid? :production/alternative alt-add))
      (is (s/valid? :production/definition prod-expr)))))

(deftest grammar-specification-test
  (testing "Grammar classification (LL vs LR) and full specification"
    (let [tokens [(cmp/token-def :number #"[0-9]+")
                  (cmp/token-def :plus "+")
                  (cmp/token-def :times "*")]
          prods  [(cmp/production-def
                    :expr
                    [(cmp/prod-alt [(cmp/ebnf-elem :production :term)
                                   (cmp/ebnf-elem :token :plus)
                                   (cmp/ebnf-elem :production :expr)] :add)
                     (cmp/prod-alt [(cmp/ebnf-elem :production :term)] :term)])
                  (cmp/production-def
                    :term
                    [(cmp/prod-alt [(cmp/ebnf-elem :token :number)] :num)])]
          ll-g   (cmp/grammar-spec :arith-ll :ll :expr tokens prods)
          lr-g   (cmp/grammar-spec :arith-lr :lalr-1 :expr tokens prods)]
      (is (s/valid? :grammar/specification ll-g))
      (is (s/valid? :grammar/specification lr-g))
      (is (true? (cmp/ll-grammar? ll-g)))
      (is (false? (cmp/lr-grammar? ll-g)))
      (is (true? (cmp/lr-grammar? lr-g)))
      (is (false? (cmp/ll-grammar? lr-g))))))

(deftest parse-tree-vs-ast-test
  (testing "Concrete Parse Tree (CST) vs. Abstract Syntax Tree (AST)"
    ;; CST Node: Preserves concrete productions and tokens
    (let [t-leaf (cmp/parse-tree-token {:token/id :number :token/image "42" :token/span [0 2]})
          cst    (cmp/parse-tree-node :expr 0 [t-leaf])]
      (is (s/valid? :parse-tree/node t-leaf))
      (is (s/valid? :parse-tree/node cst))
      (is (= :production-node (:parse-tree/node-type cst))))

    ;; AST Node: Pure operator-operand geometry
    (let [ast-num (cmp/ast-node :literal [] {:value 42 :span [0 2]})
          ast-add (cmp/ast-node :add [ast-num ast-num] {:span [0 5]})]
      (is (s/valid? :ast/node ast-num))
      (is (s/valid? :ast/node ast-add))
      (is (= :add (:ast/op ast-add)))
      (is (= 2 (count (:ast/children ast-add)))))))
