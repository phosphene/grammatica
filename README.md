# phosphene/grammatica

**Grammar formalization and structures of formedness.**

`phosphene/grammatica` is an open research and formal modeling environment devoted to the mathematical formalization of grammatical systems and the investigation of the structures of *formedness* that define them. Spanning natural-language grammars, formal language theories, logical and type-theoretic calculi, constraint and optimality systems, stochastic and nonparametric Bayesian models, and neural sequence architectures, the repository investigates grammars as formal deductive systems. In keeping with the foundational epistemology of deductive apparatuses (Braithwaite, Wisdom), the construction, comparison, and calibration of primitive vocabularies, inference rules, and formedness criteria constitute autonomous formal research: their tentative nature and iterative refinement are governed by internal structural adequacy, coherence, and expressive capacity, rather than premature empirical reduction.

It completes the structural tetrad of the Phosphene platform alongside `phosphene/syntagma`, `phosphene/paradigma`, and `phosphene/seme`:

$$\begin{aligned}
\text{\textbf{phosphene/syntagma}} &\quad\longrightarrow\quad \text{Horizontal axis of concatenation and linear ordering } (\sigma_1 \prec \sigma_2 \prec \sigma_3) \\
\text{\textbf{phosphene/paradigma}} &\quad\longrightarrow\quad \text{Vertical axis of substitution and equivalence quotienting } (t \mapsto [t]_\sim) \\
\text{\textbf{phosphene/seme}} &\quad\longrightarrow\quad \text{Internal axis of predication and distinctive semantic features } (x \models P) \\
\text{\textbf{phosphene/grammatica}} &\quad\longrightarrow\quad \text{Formalization of grammatical systems and structures of formedness } (\mathcal{M}_{\mathcal{G}} : \mathcal{X} \to \mathbf{\Omega}_{\mathcal{G}})
\end{aligned}$$

Detailed native formalizations and primary historical provenance for each modeled tradition are maintained in [Formal Specifications & Genealogical Provenance](doc/wiki/genealogy.md).

---

## 1. Object of Study: Grammar and Formedness

In its narrowest classical formulation, a grammar is treated as a device partitioning a free monoid $\Sigma^*$ into a subset $L(\mathcal{G}) \subseteq \Sigma^*$ and its complement—reducing formedness to a binary indicator $\mathbf{1}_{L} : \Sigma^* \to \{0, 1\}$. Across mathematical linguistics, logic, computer science, and statistical sequence modeling, however, grammatical systems are defined by far richer, mutually irreducible notions of what it means for an object to be *formed*.

In `phosphene/grammatica`, a grammatical system is modeled in general as a triple

$$\mathcal{G} = \langle \mathcal{X},\; \mathcal{R},\; \mathbf{\Omega}_{\mathcal{G}} \rangle$$

where:
* $\mathcal{X}$ is a **carrier space** of linguistic or symbolic objects (strings in $\Sigma^*$, ordered tuples in $(\Sigma^*)^k$, labeled trees, dependency arborescences, typed feature graphs, $\lambda$-terms, or sequences of open referents);
* $\mathcal{R}$ is a **formal apparatus** of primitives and governing laws (rewrite rules, conflict-resolution meta-rules, inference schemata, unification axioms, ranking orders, semiring weights, or parameterized neural operators);
* $\mathbf{\Omega}_{\mathcal{G}}$ is the **formedness structure** induced by $\mathcal{G}$, together with an evaluation mapping (or witness relation):

$$\mathcal{M}_{\mathcal{G}} : \mathcal{X} \longrightarrow \mathbf{\Omega}_{\mathcal{G}} \qquad \text{or} \qquad \vdash_{\mathcal{G}} \;\subseteq\; \mathcal{X} \times \mathbf{\Omega}_{\mathcal{G}}$$

The central thesis of the repository is that **a grammar is defined by the structure of formedness it induces**. Studying grammar in the broadest sense therefore requires formalizing both the generative or constraint apparatus $\mathcal{R}$ and the exact algebraic, order-theoretic, proof-theoretic, measure-theoretic, or geometric structure of $\mathbf{\Omega}_{\mathcal{G}}$—including its native witnesses of formedness and its native modes of failure.

---

## 2. Taxonomy of Structures of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$)

Rather than collapsing distinct grammatical traditions onto a single hierarchy, `phosphene/grammatica` organizes grammatical systems according to the mathematical character of the formedness structure $\mathbf{\Omega}_{\mathcal{G}}$ that defines them.

### 2.1 Derivational & Rewriting Formedness
* **Structure of $\mathbf{\Omega}_{\mathcal{G}}$:** Reachability sets, terminating normal-form chains, equivalence classes of derivations (P-markers), tuple fixed points, and synchronized $(\text{derived}, \text{derivation})$ tree pairs.
* **Defining Mechanisms:** Context-sensitive and context-free productions ($A \to \beta$, $\alpha A \gamma \to \alpha \beta \gamma$), meta-rule conflict resolution (*utsarga–apavāda*, *vipratiṣedha*, *asiddha* rule opacity), tree Substitution and Adjunction ($SA/NA/OA$), and linear non-erasing string-tuple functions ($(\Sigma^*)^{d(A)}$).
* **Representative Systems:** Pāṇinian *Śabdānuśāsana*, Chomsky Hierarchy (Types 0–3), Transformational Grammar, Tree-Adjoining Grammars (TAG / STAG), Linear Context-Free Rewriting Systems (LCFRS / MCFG).
* **Failure Modes:** Non-termination, blocked redex, uneliminated boundary/substitution markers, or non-membership in the least fixed point $L_{\mathcal{G}}(S)$.

### 2.2 Relational, Dependency, & Correspondence Formedness
* **Structure of $\mathbf{\Omega}_{\mathcal{G}}$:** Connected directed arborescences $D = (V, E)$, distributional congruence classes ($\equiv_L$), and multi-level correspondence tuples $(c, f, \dots)$ linked by structural projections ($\phi, \sigma$).
* **Defining Mechanisms:** Local binary *proportio* (*congruitas*) and global saturation (*perfectio*), recoverable propositional reduction under *ellipse*, co-occurrence-preserving transformations over kernel sentences, and minimal model satisfaction of functional descriptions ($f$-descriptions).
* **Representative Systems:** Apollonius Dyscolus, Modistic *Grammatica Speculativa*, Port-Royal *Grammaire Générale*, Bloomfieldian/Harrisian Distributional & Operator Grammar, Lexical-Functional Grammar ($c$/$f$-correspondence).
* **Failure Modes:** *Incongruitas* (accidental-mode mismatch), *imperfectio* (unsaturated *dependens*), unrecoverable ellipsis, or violation of *Consistency*, *Completeness*, or *Coherence*.

### 2.3 Proof-Theoretic & Type-Theoretic Formedness
* **Structure of $\mathbf{\Omega}_{\mathcal{G}}$:** Cut-free sequent proof objects ($\Gamma \vdash C$), typed $\lambda$-terms (Curry–Howard witnesses), homomorphic valuations in Higher-Order Intensional Logic ($\text{IL}$), linear $\lambda$-morphisms, and convergent interface pairs $(\text{SM}, \text{CI})$.
* **Defining Mechanisms:** Residuated slash calculi ($\mathbf{L}, \mathbf{NL}\lozenge_{\mathcal{R}}$), bounded combinatory rules ($\mathbf{B}, \mathbf{B}_\times, \mathbf{T}, \mathbf{S}$), algebra homomorphisms $g : \mathcal{A}_{\text{Syn}} \to \mathcal{A}_{\text{IL}}$, linear implication ($\multimap$) in Abstract Categorial Grammars and Glue Semantics ($\text{MILL}$), and feature-checking $\mathrm{Merge}/\mathrm{Move}$ under the Shortest Move Constraint (SMC) and Phase Impenetrability Condition (PIC).
* **Representative Systems:** Lambek Calculus, Multimodal Type-Logical Grammar, Montague Grammar (*UG* / *PTQ*), Combinatory Categorial Grammar (CCG), Abstract Categorial Grammars (ACG), Minimalist Program (BPS), Stabler's Minimalist Grammars.
* **Failure Modes:** Non-derivability in the sequent calculus, type mismatch, linear resource excess or deficit, SMC violation, or derivational *crash* (unvalued/uninterpretable features surviving Transfer).

### 2.4 Order-Theoretic, Constraint, & Optimality Formedness
* **Structure of $\mathbf{\Omega}_{\mathcal{G}}$:** Bounded complete partial orders (BCPOs) of typed feature structures under subsumption ($\sqsubseteq$) and unification ($\sqcup$), and minimal elements under lexicographic harmonic orderings ($\succ_{\mathcal{H}}$).
* **Defining Mechanisms:** Appropriateness signatures $(\text{Type}, \sqsubseteq, \text{Feat}, \text{Approp})$, reentrant structure-sharing, simultaneous principle satisfaction (HFP, Valence, ID Schemata), and parallel candidate competition $\mathrm{EVAL}(I)$ over strictly ranked violable constraints ($\mathrm{CON}, \gg$).
* **Representative Systems:** Carpenter's Logic of Typed Feature Structures, Head-Driven Phrase Structure Grammar (HPSG), Optimality Theory (OT).
* **Failure Modes:** Unification clash ($\top$, inconsistency), failure of sort-resolution or total well-typing, or harmonic suboptimality ($\exists o' \in \mathrm{GEN}(I),\; o' \succ_{\mathcal{H}} o$).

### 2.5 Algebraic & Derivative Formedness
* **Structure of $\mathbf{\Omega}_{\mathcal{G}}$:** Formal power series in $\mathbb{N}\langle\!\langle \Sigma^* \rangle\!\rangle$ or general semirings $\mathcal{S} = (K, \oplus, \otimes, \bar{0}, \bar{1})$, and deterministic iterated derivative trajectories terminating in nullability ($\nu(D_{\vec{r}}(E)) = \varepsilon$).
* **Defining Mechanisms:** Polynomial fixed-point systems (Chomsky–Schützenberger), Brzozowski and Antimirov derivatives over open-domain predicate spaces $\mathcal{P}$, labeled concatenation, scoped sub-expression nesting, and ordered first-match alternation.
* **Representative Systems:** Kleene Algebras, Brzozowski/Antimirov Derivative Grammars, Predicative Regular Grammars, Algebraic Semiring Parsing.
* **Failure Modes:** Collapse to the annihilator $\emptyset$ or $\bar{0}$ at a localized sequence index.

### 2.6 Measure-Theoretic & Probabilistic Formedness
* **Structure of $\mathbf{\Omega}_{\mathcal{G}}$:** Graded valuations in $[0, 1]$ or $\mathbb{R}_{\ge 0}$, tight probability measures over $\Sigma^*$ ($\sum_{x \in \Sigma^*} P(x) = 1$), posterior distributions over latent derivation forests, and globally normalized exponential families.
* **Defining Mechanisms:** Semiring inside/outside summation, Booth–Thompson spectral radius condition ($\rho(M) < 1$) and Chi's MLE tightness theorem, nonparametric Pitman–Yor Process ($\mathrm{PY}(a, b, H)$) subtree caching, and log-linear partition functions $Z_\theta(x)$ over constrained structural supports $\mathcal{Y}(x)$.
* **Representative Systems:** Probabilistic Context-Free Grammars (PCFGs), Data-Oriented Parsing (DOP), Adaptor Grammars, Stochastic Attribute-Value Grammars (SAVG), Conditional Random Field (CRF) Grammars.
* **Failure Modes:** Zero support ($P(x) = 0$), improper/non-tight probability mass leakage to infinite derivations ($\sum_{x \in \Sigma^*} P(x) < 1$), or divergent partition function ($Z_\theta = \infty$).

### 2.7 Circuit-Theoretic & Continuous Geometric Formedness
* **Structure of $\mathbf{\Omega}_{\mathcal{G}}$:** Continuous autoregressive log-likelihoods $\log P_\theta(w \cdot \mathrm{eos})$ and token-level surprisal $S(w_t \mid w_{<t})$, uniform circuit-complexity acceptance classes ($\mathsf{AC}^0, \mathsf{TC}^0$), temporal counting logic (C-RASP), and linearly recoverable metric subspaces in $\mathbb{R}^d$.
* **Defining Mechanisms:** Parameterized multi-head self-attention transducers under specified precision regimes (UHAT, AHAT, log-precision softmax), autoregressive tightness over $\Sigma^* \cdot \mathrm{eos}$, and low-rank Mahalanobis structural probes $d_B(h_i, h_j)^2$.
* **Representative Systems:** Autoregressive Neural Language Models, Transformer Sequence Transducers, RASP / C-RASP Formalisms, Structural Probing Models.
* **Failure Modes:** Non-tightness (probability mass leaked to $\Sigma^\omega$), circuit-class non-expressibility (e.g., $\text{PARITY}$, unbounded $\text{DYCK}_2$, or $A_5$-word problems under fixed depth), or minimal-pair surprisal inversion.

---

## 3. Position within the Phosphene Tetrad

```text
                    PARADIGMA (Vertical Quotient: t |-> [t]_~)
                                        |
                                        v
   SEME (Internal Predication: x |= P) -+- SYNTAGMA (Horizontal Order: s1 < s2 < s3)
                                        |
                                        v
                 GRAMMATICA (Formal Systems & Formedness: M_G : X -> Omega_G)
```

| Module | Mathematical Domain | Governing Relation |
| :--- | :--- | :--- |
| **`phosphene/seme`** | Atomic feature spaces; Boolean/Heyting algebras of opposition | $x \models P$ |
| **`phosphene/paradigma`** | Equivalence relations ($\sim$), quotient classes, commutation, semiotic squares | $t \mapsto [t]_\sim$ |
| **`phosphene/syntagma`** | Free monoids, magmas, posets, ordered trees, combinatorial chaining | $\sigma_1 \prec \sigma_2 \prec \sigma_3$ |
| **`phosphene/grammatica`** | Grammatical formalisms and domain-specific formedness spaces ($\mathbf{\Omega}_{\mathcal{G}}$) | $\mathcal{M}_{\mathcal{G}} : \mathcal{X} \to \mathbf{\Omega}_{\mathcal{G}}$ |

---

## 4. Methodological Principles

1. **Research Stance on Deductive Apparatuses:** Every formalization, carrier definition, and formedness space is an explicitly proposed deductive apparatus. Following Braithwaite and J.O. Wisdom, the development and formalization of a deductive calculus constitutes an autonomous phase of inquiry distinct from subsequent empirical application: the tentative status of an axiomatic framework concerns its internal consistency, derivational power, and capacity to de-complect structural relations without committing to or relying upon empirical falsifiability.
2. **Native Reproduction:** Every grammatical system is formalized using its own primitive objects, rules, and native technical lexicon ($\mathcal{L}_{	ext{nat}}$). Traditions are neither ranked nor narrated as a teleological progression.
3. **Foundational Axiomatization:** Every modeled system is constructed directly from its explicit axioms, inference rules, and domain-specific definitions prior to cross-system comparison.
4. **Formedness-First Analysis:** Formedness is treated as an explicit mathematical structure ($\mathbf{\Omega}_{\mathcal{G}}$) rather than a uniform boolean predicate. Both witnesses of formedness and modes of unformedness are preserved as first-class objects.
5. **Substrate Independence:** Every specification is defined strictly by its mathematical signature, rules, and formedness space, decoupled from any particular computational or proof-theoretic host substrate.
6. **Scope & Depth:** Pre-modern and early structuralist traditions are preserved as formal reference systems, while primary formalization depth concentrates on modern and contemporary mathematical grammars: generative/minimalist, categorial/Montague/ACG, unification/optimality, mildly context-sensitive, stochastic/Bayesian, and neural/circuit-theoretic architectures.

---

## 5. Deductive Modeling & Verification Substrates: Clojure and Lean 4

To support rigorous research and iterative refinement without sacrificing computational executability or mathematical certainty, `phosphene/grammatica` pairs two complementary deductive environments:

### 5.1 Clojure (JVM & Babashka): Executable Deductive Modeling
* **Role:** Dynamic symbolic manipulation, sequence grammar execution, generative property testing, and runtime verification.
* **Axiomatics:** Grounded in `clojure.spec.alpha` higher-order axiomatics and the `phosphene/seme` predication engine (`lib/clojure/seme/doc/wiki/predications.md`).
* **Sense versus Presence Decomplection:** Attributes carry sovereign global intensional identity registered under namespaced keywords (`s/def`). Open-world maps (`s/keys`) represent carrier objects without rigid class complection.
* **Brzozowski Derivative Sequence Parsers:** Sequences of open referents are evaluated via symbolic differentiation over infinite alphabets of Turing-complete predicates (`s/cat`, `s/alt`, `s/*`), transforming grammars element-by-element without static state-table bounds.
* **Proof-Carrying Parse Witnesses:** Conformance produces structured witness ASTs (`:witness/valid?`, `:witness/parsed`, `:witness/anatomy`) preserving native failure localizations rather than discarding insight into boolean flags.
* **Generative Boundary Probing:** Dual-mode property testing (`clojure.spec.test.alpha/check` and `test.check`) synthesizes separating boundary specimens to probe structural chiasms, verify invariant preservation, and refine provisional abstractions.

### 5.2 Lean 4: Machine-Checked Proofs & Kernel-Verified Formedness
* **Role:** Foundational formalization, constructive proof objects, and machine-checked metatheory.
* **Axiomatics:** Formulates grammatical systems $\mathcal{G} = \langle \mathcal{X}, \mathcal{R}, \mathbf{\Omega}_{\mathcal{G}} \rangle$ as inductive types, dependent function signatures, and constructive relations.
* **Constructive Proof Objects:** Membership and derivation are verified as explicit proof terms ($\vdash_{\mathcal{G}} x : \mathbf{\Omega}_{\mathcal{G}}$) certified by the Lean 4 kernel.
* **Verified Metatheoretic Invariants:** Proves termination, confluence, semilinearity, and decidability theorems directly within dependent type theory.
* **Substrate Correspondence:** Establishes formal bidirectional mappings between Lean 4 inductive specifications and Clojure spec analytical contracts.

---

## 6. Comparative Analysis & Architectural Invariants

### Cross-System Operators
When two grammatical systems $\mathcal{G}_A$ and $\mathcal{G}_B$ act over a shared carrier domain $\mathcal{X}$, comparison is strictly structural and descriptive:

1. **Weak Generative Capacity:** Comparison of accepted or positively supported string sets $L(\mathcal{G}_A)$ and $L(\mathcal{G}_B)$.
2. **Strong Generative Capacity:** Structural correspondence or divergence between witness spaces $\mathrm{Der}_{\mathcal{G}_A}(x)$ and $\mathrm{Der}_{\mathcal{G}_B}(x)$.
3. **Cross-Grammar Commutator ($\left[\mathcal{G}_A, \mathcal{G}_B\right]$):** Joint evaluation of $\mathcal{G}_A$ and $\mathcal{G}_B$ on a shared object $x \in \mathcal{X}$, partitioning $\mathcal{X}$ into admissibility regimes ($\text{both}$, $\mathcal{G}_A\text{-only}$, $\mathcal{G}_B\text{-only}$, $\text{neither}$) and recording structural divergence $\Delta_{\text{struct}}(x)$ without privileging either formalism.
4. **Metatheoretic Properties:** Membership decidability, termination and confluence, semilinearity, measure-theoretic tightness ($\sum_w P(w) = 1$), circuit complexity ($\mathsf{AC}^0, \mathsf{TC}^0$), and asymptotic parsing complexity.

### Architectural Invariants (`GRAM-ARCH`)
1. **`GRAM-ARCH-001` — Native Terminological Fidelity:** Every formalism is specified using its primary source provenance and native technical lexicon without anachronistic substitution.
2. **`GRAM-ARCH-002` — Non-Teleological Modeling:** No formalism is framed as an obsolescence or improvement of another; each is modeled as an autonomous structure within its specific formal situation.
3. **`GRAM-ARCH-003` — Foundational Completeness:** Every system is constructed directly from its primitive objects, axioms, and rules prior to cross-system comparison.
4. **`GRAM-ARCH-004` — Substrate Independence:** Every formalism is defined strictly by its mathematical signature, rules, and formedness space $\mathbf{\Omega}_{\mathcal{G}}$, independent of host implementation language.
5. **`GRAM-ARCH-005` — Proof-Carrying Formedness:** Evaluation $\mathcal{M}_{\mathcal{G}}(x)$ yields an explicit structural witness in $\mathbf{\Omega}_{\mathcal{G}}$ rather than an opaque boolean.
6. **`GRAM-ARCH-006` — Native Failure Localization:** Failure of formedness is reported in the native failure mode of the system (blocked redex, *incongruitas*, *crash* at Transfer, SMC violation, unification clash $\top$, incomplete/incoherent $f$-structure, suboptimal violation profile, $\bar{0}$ valuation, or probability mass leakage).
7. **`GRAM-ARCH-007` — Constructive Boundary Specimens:** Comparisons between systems $(\mathcal{G}_A, \mathcal{G}_B)$ are accompanied by explicit boundary objects $x \in \mathcal{X}$ exhibiting weak separation ($x \in L(\mathcal{G}_A) \triangle L(\mathcal{G}_B)$), strong structural divergence, or circuit-class separation (e.g., $\text{PARITY}$, $\text{DYCK}_2$, $a^n b^n c^n$, $ww$).

---

## 7. Module Topology

```text
grammatica/
|-- core/            # General signatures, carrier spaces, provenance records, witness interfaces
|-- reference/       # Reference formalizations: Panini, Modistae, Port-Royal, Bloomfield/Harris
|-- chomsky/         # Chomsky Hierarchy, Chomsky-Schutzenberger, GB, BPS, Stabler Minimalist Grammars
|-- categorial/      # Lambek (L, NL-diamond), Montague (UG/PTQ/IL), CCG, Abstract Categorial Grammars
|-- constraint/      # Typed feature structures (HPSG), LFG + Glue (MILL), Optimality Theory (OT)
|-- mcs/             # Mildly context-sensitive grammars: TAG, STAG, LCFRS / MCFG
|-- predicative/     # Kleene/Brzozowski derivative algebras, predicative regex, commutators
|-- stochastic/      # Semiring parsing, PCFGs (Booth-Thompson/Chi), Adaptor Grammars (PYP), CRF/SAVG
+-- neural/          # Autoregressive tightness, Transformer transducers, C-RASP/TC0, structural probes
```

---

## License

MIT License. Copyright (c) 2026 Phosphene Platform Team.