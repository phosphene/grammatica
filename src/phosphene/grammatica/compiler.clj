(ns phosphene.grammatica.compiler
  "Formal Context-Free Compiler Grammar Architecture and Abstract Syntax Specifications.

   This namespace formalizes the foundational taxonomy of classical compiler construction
   and context-free parser generators (e.g. Grammatica, ANTLR, Yacc/Bison). It provides
   an open-world, proof-carrying specification layer in clojure.spec.alpha, establishing
   the structural invariants for:
     - Lexical Token definitions and regular expressions
     - EBNF productions and mutually exclusive production alternatives
     - LL (top-down, leftmost) vs. LR (bottom-up, rightmost) grammar classifications
     - Concrete Parse Trees (CST execution traces)
     - Abstract Syntax Trees (AST operator-operand geometries)

   Every specification and function is enriched with literate documentation grounding the
   formal definitions in mathematical language theory and compiler engineering."
  (:require [clojure.spec.alpha :as s]
            [clojure.string :as str]))

;; ============================================================================
;; 1. TOKENS & REGULAR EXPRESSIONS
;; ============================================================================

(s/def :token/id
  (s/with-gen
    keyword?
    #(s/gen #{:identifier :int-literal :string-literal :plus :minus :lparen :rparen :whitespace})))

(s/def :token/pattern
  (s/or :literal string?
        :regex   #(instance? java.util.regex.Pattern %)))

;; Flag indicating if this token should be discarded by the parser (e.g. whitespace or comments).
(s/def :token/ignore? boolean?)

;; Human-readable explanation of the token's lexical class or syntax role.
(s/def :token/description string?)

;; A Token Definition in the grammar's lexicon.
;; Lexicon Definition:
;;   'A group of one or more characters belonging together. A token is similar to a
;;    word in a natural language, and is the fundamental building block in the grammar.
;;    A token is normally defined in the form of a string or a regular expression.'
;;
;; Attributes:
;;   :token/id          - Unique namespaced keyword identifier for this token type.
;;   :token/pattern     - Exact string literal or java.util.regex.Pattern.
;;   :token/ignore?     - Optional boolean. True if discarded before AST construction.
;;   :token/description - Optional human-readable documentation string.
(s/def :token/definition
  (s/keys :req [:token/id :token/pattern]
          :opt [:token/ignore? :token/description]))

;; The exact matched substring from the input character stream.
(s/def :token/image string?)

;; The coordinate interval [start-offset end-offset) in the character stream.
(s/def :token/span (s/tuple nat-int? nat-int?))

;; A materialized token instance emitted by the lexer.
;; Attributes:
;;   :token/id    - The token type identifier matching a :token/definition.
;;   :token/image - The concrete string value extracted from input.
;;   :token/span  - [start end] character offsets in the source text.
(s/def :token/instance
  (s/keys :req [:token/id :token/image :token/span]))

(defn token-def
  "Constructs a literate, spec-validated Token Definition in the grammar's lexicon.
   
   Lexicon Definition (Token):
     'A group of one or more characters belonging together. A token is similar to a
      word in a natural language, and is the fundamental building block in the grammar.
      A token is normally defined in the form of a string or a regular expression.'
   
   Parameters:
     `id`          - Keyword token identifier (e.g. :plus, :ident, :whitespace).
     `pattern`     - String literal (\"+\") or java.util.regex.Pattern (#\"[a-zA-Z_]\").
     `opts`        - Optional map with :ignore? and :description."
  ([id pattern]
   (token-def id pattern {}))
  ([id pattern {:keys [ignore? description]}]
   (cond-> {:token/id id
            :token/pattern pattern
            :token/ignore? (boolean ignore?)}
     (some? description) (assoc :token/description description))))

;; ============================================================================
;; 2. EBNF SYMBOLS & PRODUCTION ALTERNATIVES
;; ============================================================================

;; Specifies whether the EBNF symbol references a terminal token or a non-terminal production.
(s/def :symbol/kind #{:token :production})

;; The target identifier keyword matching a :token/id or a :production/id.
(s/def :symbol/ref keyword?)

;; EBNF repetition modifier:
;;   :one  - Exactly once (A)
;;   :opt  - Zero or once (A?)
;;   :star - Zero or more (A*)
;;   :plus - One or more (A+)
(s/def :symbol/cardinality #{:one :opt :star :plus})

;; An element within an EBNF production alternative.
;; Lexicon Definition (EBNF):
;;   'A syntax for defining productions. The EBNF syntax specifies sequences of tokens
;;    and productions along with cardinality operators (? * +).'
;;
;; Attributes:
;;   :symbol/kind        - :token (terminal) or :production (non-terminal).
;;   :symbol/ref         - Keyword reference to the symbol definition.
;;   :symbol/cardinality - Optional cardinality, defaults to :one.
(s/def :ebnf/element
  (s/keys :req [:symbol/kind :symbol/ref]
          :opt [:symbol/cardinality]))

;; Optional semantic label or constructor tag for this specific alternative.
(s/def :alternative/id (s/nilable keyword?))

;; Ordered sequence of EBNF elements that must be matched.
(s/def :alternative/elements (s/coll-of :ebnf/element :kind vector? :min-count 1))

;; A single production alternative within a production rule.
;; Lexicon Definition:
;;   'A part of a production. A production alternative specifies the tokens and
;;    productions in the order that they must be read. One or more production
;;    alternatives form a production, where each of the alternatives is considered
;;    mutually exclusive (at most one may match).'
;;
;; Attributes:
;;   :alternative/elements - Vector of EBNF elements to match sequentially.
;;   :alternative/id       - Optional constructor/reduction tag.
(s/def :production/alternative
  (s/keys :req [:alternative/elements]
          :opt [:alternative/id]))

(defn ebnf-elem
  "Constructs an EBNF element referencing a token or sub-production.
   
   Parameters:
     `kind`        - :token (terminal) or :production (non-terminal).
     `ref`         - Keyword referencing the token or production.
     `cardinality` - Optional :one (default), :opt, :star, or :plus."
  ([kind ref]
   (ebnf-elem kind ref :one))
  ([kind ref cardinality]
   {:symbol/kind kind
    :symbol/ref ref
    :symbol/cardinality (or cardinality :one)}))

(defn prod-alt
  "Constructs a Production Alternative.
   
   Lexicon Definition (Production Alternative):
     'A part of a production. A production alternative specifies the tokens and
      productions in the order that they must be read. One or more production
      alternatives form a production, where each of the alternatives is considered
      mutually exclusive (at most one may match).'
   
   Parameters:
     `elements` - Vector of EBNF elements.
     `alt-id`   - Optional keyword identifier for this alternative branch."
  ([elements]
   (prod-alt elements nil))
  ([elements alt-id]
   (cond-> {:alternative/elements (vec elements)}
     alt-id (assoc :alternative/id alt-id))))

;; ============================================================================
;; 3. PRODUCTIONS & GRAMMARS (LL vs LR)
;; ============================================================================

;; Unique keyword identifier for the production rule (non-terminal symbol).
(s/def :production/id keyword?)

;; Ordered collection of mutually exclusive production alternatives.
(s/def :production/alternatives
  (s/coll-of :production/alternative :kind vector? :min-count 1))

;; A Grammar Production.
;; Lexicon Definition:
;;   'A grammar rule for grouping productions and tokens together. A production consists
;;    of a set of mutually exclusive production alternatives, each specifying a
;;    particular sequence of tokens and productions that must be read to match the rule.
;;    The productions and their alternatives are defined in EBNF.'
;;
;; Attributes:
;;   :production/id           - Non-terminal identifier (e.g. :expr, :term).
;;   :production/alternatives - Vector of mutually exclusive alternatives.
(s/def :production/definition
  (s/keys :req [:production/id :production/alternatives]))

(defn production-def
  "Constructs a literate Grammar Production Definition.
   
   Parameters:
     `id`           - Keyword identifier for the non-terminal rule.
     `alternatives` - Vector of mutually exclusive production alternatives."
  [id alternatives]
  {:production/id id
   :production/alternatives (vec alternatives)})

(s/def :grammar/id keyword?)

;; The parsing strategy and automaton orientation of the grammar:
;;   :ll     - LL(1) Left-to-right, leftmost derivation (top-down, right-recursive).
;;   :ll-k   - LL(k) Top-down with fixed k lookahead tokens.
;;   :lr     - LR(0) Left-to-right, rightmost derivation in reverse (bottom-up).
;;   :slr-1  - Simple LR with 1 lookahead token.
;;   :lalr-1 - Look-Ahead LR with merged core states and 1 lookahead.
;;   :lr-1   - Canonical LR with 1 lookahead token.
(s/def :grammar/type #{:ll :ll-k :lr :slr-1 :lalr-1 :lr-1})

;; The root axiom non-terminal from which derivations initiate.
(s/def :grammar/start-production keyword?)

;; The complete set of lexical token definitions.
(s/def :grammar/tokens (s/coll-of :token/definition :kind vector?))

;; The complete set of production rules.
(s/def :grammar/productions (s/coll-of :production/definition :kind vector?))

;; A Formal Context-Free Compiler Grammar.
;; Lexicon Definition:
;;   'A definition of a language. Grammatica only supports formal (or artificial)
;;    languages that are context-free, i.e. where all ambiguities in the input can
;;    be resolved without knowledge of its meaning. A grammar is defined by a set
;;    of tokens and productions.'
;;
;; Attributes:
;;   :grammar/id               - Unique grammar identifier.
;;   :grammar/type             - :ll, :ll-k, :lr, :slr-1, :lalr-1, :lr-1.
;;   :grammar/start-production - Root axiom non-terminal.
;;   :grammar/tokens           - Vector of token definitions.
;;   :grammar/productions      - Vector of production definitions.
(s/def :grammar/specification
  (s/keys :req [:grammar/id
                :grammar/type
                :grammar/start-production
                :grammar/tokens
                :grammar/productions]))

(defn grammar-spec
  "Constructs a literate Context-Free Grammar Specification.
   
   Lexicon Definition (Grammar):
     'A definition of a language. Grammatica only supports formal (or artificial)
      languages that are context-free, i.e. where all ambiguities in the input can
      be resolved without knowledge of its meaning. A grammar is defined by a set
      of tokens and productions.'
   
   Parameters:
     `id`          - Grammar keyword identifier.
     `type`        - Parsing classification (:ll, :lr, :lalr-1, etc.).
     `start-prod`  - Root non-terminal keyword.
     `tokens`      - Vector of token definitions.
     `productions` - Vector of production definitions."
  [id type start-prod tokens productions]
  {:grammar/id id
   :grammar/type type
   :grammar/start-production start-prod
   :grammar/tokens (vec tokens)
   :grammar/productions (vec productions)})

(defn ll-grammar?
  "Returns true if the grammar is declared as an LL (top-down) grammar.
   
   Lexicon Definition (LL Grammar):
     'A left-to-right, leftmost derivation grammar. The first L refers to reading
      the input from left to right. The second L refers to parsing the symbols in the
      productions from left to right. An LL grammar is normally right-recursive
      and must be parsed top-down.'"
  [grammar]
  (contains? #{:ll :ll-k} (:grammar/type grammar)))

(defn lr-grammar?
  "Returns true if the grammar is declared as an LR (bottom-up) grammar.
   
   Lexicon Definition (LR Grammar):
     'A left-to-right, rightmost derivation grammar. The first L refers to reading
      the input from left to right. The second L refers to parsing the symbols in the
      productions from right to left. An LR grammar is normally left-recursive
      and must be parsed bottom-up.'"
  [grammar]
  (contains? #{:lr :slr-1 :lalr-1 :lr-1} (:grammar/type grammar)))

;; ============================================================================
;; 4. PARSE TREE (CST) vs. ABSTRACT SYNTAX TREE (AST)
;; ============================================================================

;; Distinguishes internal production nodes from leaf token nodes.
(s/def :parse-tree/node-type #{:production-node :token-node})

;; Child nodes in the concrete execution trace.
(s/def :parse-tree/children (s/coll-of :parse-tree/node :kind vector?))

;; A Concrete Parse Tree Node (CST).
;; Lexicon Definition (Parse Tree):
;;   'A tree data structure formed during the parsing. Each token and production
;;    matched is present in the tree, in the hierarchical order in which they
;;    were processed.'
;;
;; Attributes:
;;   :parse-tree/node-type - :production-node or :token-node.
;;   :production/id        - Identifier of the matched production (when production-node).
;;   :alternative/index    - Index of the matched alternative branch.
;;   :parse-tree/children  - Ordered children nodes (tokens and sub-productions).
;;   :token/instance       - Materialized token details (when token-node).
(s/def :parse-tree/node
  (s/keys :req [:parse-tree/node-type]
          :opt [:production/id
                :alternative/index
                :parse-tree/children
                :token/instance]))

;; The operator, constructor tag, or canonical algebraic role of this AST node.
(s/def :ast/op keyword?)

;; Scalar payload (e.g. integer value, string constant, symbol name).
(s/def :ast/value any?)

;; Source character span [start end) covering this entire abstract constituent.
(s/def :ast/span :token/span)

;; Sub-expressions / operands.
(s/def :ast/children (s/coll-of :ast/node :kind vector?))

;; An Abstract Syntax Tree Node (AST).
;; Lexicon Definition (Syntax Tree):
;;   'Similar to a parse tree. Often the term abstract syntax tree (AST) is used
;;    as a synonym to parse tree, although an abstract syntax tree may possibly
;;    have been modified after the parsing.'
;;
;; In compiler theory, the AST is the quotiented representation of the Parse Tree:
;; typographical scaffolding (punctuation, parentheses, whitespace, unary chains)
;; is discarded, leaving pure operator-operand geometry.
;;
;; Attributes:
;;   :ast/op       - The canonical semantic operator or construct keyword.
;;   :ast/value    - Optional primitive literal value.
;;   :ast/span     - Optional [start end] character coordinate span.
;;   :ast/children - Vector of operand child AST nodes.
(s/def :ast/node
  (s/keys :req [:ast/op]
          :opt [:ast/value
                :ast/span
                :ast/children]))

(defn parse-tree-node
  "Constructs an internal production node in a Concrete Parse Tree (CST).
   
   Lexicon Definition (Parse Tree):
     'A tree data structure formed during the parsing. Each token and production
      matched is present in the tree, in the hierarchical order in which they
      were processed.'
   
   Parameters:
     `production-id` - Keyword identifying the matched production rule.
     `alt-index`     - Integer index of the matched alternative branch.
     `children`      - Vector of child CST nodes."
  [production-id alt-index children]
  {:parse-tree/node-type :production-node
   :production/id production-id
   :alternative/index alt-index
   :parse-tree/children (vec children)})

(defn parse-tree-token
  "Constructs a terminal token leaf node in a Concrete Parse Tree (CST).
   
   Parameters:
     `token-inst` - Materialized token instance conforming to :token/instance."
  [token-inst]
  {:parse-tree/node-type :token-node
   :token/instance token-inst})

(defn ast-node
  "Constructs a clean, quotiented Abstract Syntax Tree Node (AST).
   
   Lexicon Definition (Syntax Tree / AST):
     'Similar to a parse tree. Often the term abstract syntax tree (AST) is used
      as a synonym to parse tree, although an abstract syntax tree may possibly
      have been modified after the parsing.'
   
   Parameters:
     `op`       - Semantic operator keyword (e.g. :binary-add, :literal, :if-statement).
     `children` - Vector of child AST operand nodes.
     `opts`     - Optional map containing :value and/or :span."
  ([op children]
   (ast-node op children {}))
  ([op children {:keys [value span]}]
   (cond-> {:ast/op op
            :ast/children (vec children)}
     (some? value) (assoc :ast/value value)
     (some? span)  (assoc :ast/span span))))
