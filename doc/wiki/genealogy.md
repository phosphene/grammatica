---
uri: grammatica/wiki/genealogy
title: Formal Specifications, Provenance, and Structures of Formedness
owner: edphos
status: living
updated: 2026-12-29
description: "Non-teleological formal reproduction of grammatical systems organized by the mathematical structures of formedness that define them, preserving native technical vocabularies, primary provenance, explicit axiomatizations, and native failure modes."
---

# Formal Specifications, Provenance, & Structures of Formedness

This document provides the primary formal specifications and historical provenance for the grammatical systems modeled in `phosphene/grammatica`. In accordance with the repository's central thesis—that a grammatical system $\mathcal{G} = \langle \mathcal{X}, \mathcal{R}, \mathbf{\Omega}_{\mathcal{G}} \rangle$ is defined by the structure of **formedness** $\mathbf{\Omega}_{\mathcal{G}}$ it induces—systems are organized into the seven mathematical classes of formedness established in `README.md` rather than arranged as a chronological or teleological progression.

Each entry reproduces the system in its own native terminology, specifies its carrier space $\mathcal{X}$ and formal apparatus $\mathcal{R}$, and states its exact structure of formedness $\mathbf{\Omega}_{\mathcal{G}}$ alongside its native failure modes. Pre-modern and early structuralist systems are retained as formal reference specifications; primary analytical depth concentrates on modern and contemporary mathematical, logical, stochastic, and neural formalisms.

---

## 1. Derivational & Rewriting Formedness

In derivational systems, formedness is defined by reachability under a finite set of rewrite, substitution, adjunction, or tuple-combining rules. $\mathbf{\Omega}_{\mathcal{G}}$ consists of terminating normal-form chains, equivalence classes of derivations (phrase markers), synchronized tree pairs, or elements of a least fixed point $L_{\mathcal{G}}(S)$.

### 1.1 Pāṇinian *Śabdānuśāsana* (*Aṣṭādhyāyī*, c. 5th–4th c. BCE)

* **Sources:** Pāṇini, *Aṣṭādhyāyī*; Kātyāyana, *Vārttika*; Patañjali, *Mahābhāṣya*.
* **Native Lexicon:** *sūtra*, *Śivasūtra*, *pratyāhāra*, *it* (marker), *anuvṛtti* (continuation), *adhikāra* (domain header), *sthānin* (substituend), *ādeśa* (substitute), *nimitta* (conditioning context), *dhātu* (verbal root), *prātipadika* (nominal stem), *pratyaya* (affix), *kāraka*, *vibhakti*, *paribhāṣā*, *utsarga–apavāda*, *vipratiṣedha*, *asiddha* (*Tripādī*), *sādhu*.
* **Domain Situation:** Derivation of attested Sanskrit utterances (*pada*) from morphological primitives (*dhātu*, *prātipadika*, *pratyaya*) and abstract participant relations (*kāraka*) via approximately 4,000 *sūtra*s organized into eight *adhyāya*s of four *pāda*s each.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Feature Intervals (*pratyāhāra*):** Given the ordered *Śivasūtra* sound-list $L = \langle s_1, \dots, s_m \rangle$ partitioned by metalinguistic markers (*it*) $\iota_1, \dots, \iota_{14}$, a *pratyāhāra* $(s_i, \iota_j)$ denotes the set of all non-*it* elements strictly between $s_i$ and $\iota_j$ in $L$ (e.g., $\text{aC} = \text{vowels}$, $\text{iK} = \{i, u, \text{ṛ}, \text{ḷ}\}$, $\text{yaṆ} = \{y, v, r, l\}$).
  2. **Case-Encoded Rewrite Syntax:** A substitution *sūtra* encodes its structural description via Sanskrit case on its own metalinguistic terms: Genitive (*ṣaṣṭhī*, 1.1.49) marks the *sthānin* ($A$); Nominative (*prathamā*) marks the *ādeśa* ($B$); Ablative (*pañcamī*, 1.1.67) marks the left *nimitta* ($C$); Locative (*saptamī*, 1.1.66) marks the right *nimitta* ($D$):
     $$A_{\text{Gen}} \longrightarrow B_{\text{Nom}} \;/\; C_{\text{Abl}} \; \_ \; D_{\text{Loc}}$$
     For example, *Sūtra* 6.1.77 (*iko yaṇ aci*): $\text{iK}_{\text{Gen}} \to \text{yaṆ}_{\text{Nom}} \;/\; \_ \; \text{aC}_{\text{Loc}}$, with elementwise correspondence governed by *yathāsaṃkhya* (1.3.10) or phonetic proximity (*sthāne'ntaratamaḥ*, 1.1.50).
  3. **Semantic-to-Morphological Mapping (*kāraka* $\to$ *vibhakti*):** Six *kāraka* roles (*kartṛ*, *karman*, *karaṇa*, *sampradāna*, *apādāna*, *adhikaraṇa*) are assigned relative to an action (*kriyā*) and realized by *vibhakti* affixes, subject to *abhihita* (if already expressed by *tiṄ* or *kṛt*, nominative 1st case applies by 2.3.46).
  4. **Conflict Resolution (*paribhāṣā*):**
     * *Utsarga–apavāda:* If $\mathrm{Dom}(r_2) \subsetneq \mathrm{Dom}(r_1)$, $r_2$ blocks $r_1$ on $\mathrm{Dom}(r_2)$.
     * *Vipratiṣedha* (1.4.2): Within 1.4–2.2, among rules of equal strength, the later rule (*para*) takes precedence.
     * *Pūrvatrāsiddham* (8.2.1): Partitioning $R = R_{\text{Sap}} \cup R_{\text{Tri}}$ (books $1\text{--}8.1$ vs. $8.2\text{--}8.4$), every $r_j \in R_{\text{Tri}}$ is formally *asiddha* (opaque) to every $r_i \in R_{\text{Sap}}$, and within $R_{\text{Tri}}$, $r_k$ is *asiddha* to any earlier $r_j < r_k$.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness (*sādhu*):* Existence of a terminating derivation sequence $d_0 \to_{r_1} d_1 \to \cdots \to_{r_n} w$ from a valid lexicon-and-*kāraka* input $d_0$ respecting *anuvṛtti*, *utsarga–apavāda*, *vipratiṣedha*, and *asiddha* visibility, terminating in *saṃhitā* form.
  * *Failure Modes:* *Asādhu* (no valid terminating derivation), uneliminated metalinguistic *it* markers, or *paribhāṣā* conflict violation.

### 1.2 Chomsky Hierarchy & Standard Transformational Grammar (1956–1965)

* **Sources:** Noam Chomsky, *Three Models for the Description of Language* (1956), *Syntactic Structures* (1957), *On Certain Formal Properties of Grammars* (1959), *Aspects of the Theory of Syntax* (1965); Stanley Peters & R. W. Ritchie, *On the Generative Power of Transformational Grammars* (1973).
* **Native Lexicon:** *vocabulary* ($V_N, V_T$), *production*, *derivation*, *phrase marker* (*P-marker*), *Deep Structure* ($D$-structure), *Surface Structure* ($S$-structure), *structural description* (SD), *structural change* (SC), *transformational cycle*, *blocking boundary marker* (`#`).
* **Domain Situation:** Stratification of formal string-rewriting systems by generative capacity and characterization of natural-language displacement via tree-to-tree transformations over a phrase-structure base.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Phrase-Structure Hierarchy:** A grammar $G = (V_N, V_T, P, S)$ with single-step derivation $\Rightarrow_G$ and reflexive-transitive closure $\Rightarrow_G^*$ over $(V_N \cup V_T)^*$ is stratified by production form:
     * *Type 0 (Unrestricted / RE):* $\alpha \to \beta$ ($\alpha \in (V_N \cup V_T)^+$, $\beta \in (V_N \cup V_T)^*$).
     * *Type 1 (Context-Sensitive):* $\alpha A \gamma \to \alpha \beta \gamma$ ($A \in V_N$, $\beta \in (V_N \cup V_T)^+$).
     * *Type 2 (Context-Free):* $A \to \beta$ ($A \in V_N$).
     * *Type 3 (Regular):* $A \to aB$ or $A \to a$ ($A, B \in V_N$, $a \in V_T$).
  2. **Phrase Markers & Transformations:** A *P-marker* is an equivalence class of base derivations differing only in the order of independent rewrites (an ordered labeled tree). A transformation $T = (\text{SD}, \text{SC})$ is a partial function on P-markers mapping a tree matching factorization $\text{SD}$ to a modified tree via substitution, adjunction, or deletion, applied bottom-up across the transformational cycle.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* In pure phrase-structure grammars, membership $w \in L(G) \iff S \Rightarrow_G^* w$ witnessed by a derivation tree (P-marker). In Standard Theory, existence of a base P-marker $P_D$ and a valid cyclic sequence of obligatory and optional transformations $T_1, \dots, T_k$ such that $\mathrm{yield}(T_k(\cdots T_1(P_D)\cdots)) = w$ with no residual `#` boundary markers.
  * *Failure Modes:* Non-derivability ($w \notin L(G)$), structural description mismatch for an obligatory transformation, or *blocking* (unfiltered `#` marker surviving at $S$-structure).

### 1.3 Tree-Adjoining Grammars (TAG) & Synchronous TAG (STAG)

* **Sources:** Aravind K. Joshi, Leon S. Levy, & Masako Takahashi, *Tree Adjunct Grammars* (1975); Aravind K. Joshi, *Tree Adjoining Grammars: How Much Context-Sensitivity is Required to Provide Reasonable Structural Descriptions?* (1985); Stuart M. Shieber & Yves Schabes, *Synchronous Tree-Adjoining Grammars* (1990).
* **Native Lexicon:** *elementary tree*, *initial tree* ($\alpha$), *auxiliary tree* ($\beta$), *foot node* ($*$), *substitution node* ($\downarrow$), *substitution*, *adjunction*, *Selective / Null / Obligatory Adjunction* ($SA, NA, OA$), *derived tree*, *derivation tree*, *Extended Domain of Locality* (EDL), *semilinearity*.
* **Domain Situation:** Factoring recursion from localized predicate-argument structures (*Extended Domain of Locality*) while capturing cross-serial dependencies ($a^n b^n c^n$, $ww$) within polynomial-time recognition ($O(n^6)$) and semilinearity.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  A Tree-Adjoining Grammar is $G = (\Sigma, N, I, A, S)$ where $I$ is a finite set of **initial trees** ($\alpha$) and $A$ is a finite set of **auxiliary trees** ($\beta$) each containing a unique frontier **foot node** $f_\beta$ with $\mathrm{label}(f_\beta) = \mathrm{label}(\mathrm{root}(\beta))$.
  1. **Substitution:** Replaces a frontier node $\eta$ marked $X\downarrow$ in tree $\gamma$ with an initial tree $\alpha \in I$ whose root is labeled $X$.
  2. **Adjunction:** Given an interior node $\eta$ labeled $X$ in $\gamma$ and $\beta \in A$ with root and foot labeled $X$: detach subtree $\gamma_\eta$, attach $\beta$ at $\eta$, and reattach $\gamma_\eta$ at $f_\beta$, subject to node-level constraints $SA(\eta) \subseteq A$, $NA(\eta)$, or $OA(\eta)$.
  3. **Synchronous TAG (STAG):** Pairs elementary trees $(\gamma_L, \gamma_R)$ with bijective links between corresponding nodes, synchronizing derivation trees across two string languages or between syntax and logical form.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* A pair $(\tau, T)$ consisting of a derivation tree $\tau$ rooted in an $S$-rooted initial tree $\alpha \in I$ and its resulting derived tree $T$ with $\mathrm{yield}(T) = w$, containing no remaining $\downarrow$-marked frontier nodes and satisfying every $SA, NA, OA$ constraint.
  * *Failure Modes:* Unfilled substitution node ($\downarrow$), unsatisfied obligatory adjunction ($OA$), forbidden adjunction ($NA / \notin SA$), or non-matching root/foot labels.

### 1.4 Linear Context-Free Rewriting Systems (LCFRS) & Multiple Context-Free Grammars (MCFG)

* **Sources:** K. Vijay-Shanker, David J. Weir, & Aravind K. Joshi, *Characterizing Structural Descriptions Produced by Various Grammatical Formalisms* (1987); Hiroyuki Seki, Takashi Matsumura, Mamoru Fujii, & Tadao Kasami, *On Multiple Context-Free Grammars* (1991); Laura Kallmeyer, *Parsing Beyond Context-Free Grammars* (2010).
* **Native Lexicon:** *fan-out* ($d(A)$), *discontinuous constituent*, *string tuple*, *linear non-erasing function*, *rank*, *semilinearity*, *constant growth*, *mild context-sensitivity*.
* **Domain Situation:** Generalizing context-free rewriting from contiguous spans to discontinuous $k$-tuples of strings, capturing CFG ($k=1$), TAG ($k=2$), CCG ($k=2$), and Stabler's Minimalist Grammars within a unified semilinear, polynomial-time-parsable class.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  An **MCFG / LCFRS** is $G = (N, \Sigma, F, P, S)$ where each $A \in N$ has positive integer **fan-out** $d(A) \ge 1$ (with $d(S) = 1$), generating tuples in $(\Sigma^*)^{d(A)}$. Each production $A \to f[B_1, \dots, B_m]$ applies a **linear, non-erasing, regular** string-tuple function $f : (\Sigma^*)^{d(B_1)} \times \cdots \times (\Sigma^*)^{d(B_m)} \to (\Sigma^*)^{d(A)}$: each output component concatenates terminals from $\Sigma$ and argument variables $x_{i,j}$ ($1 \le i \le m,\; 1 \le j \le d(B_i)$) such that every variable $x_{i,j}$ occurs **exactly once** across the output tuple (no copying, no deletion):
  $$A(u_1, \dots, u_{d(A)}) \;\longleftarrow\; B_1(x_{1,1}, \dots, x_{1,d(B_1)}), \;\dots,\; B_m(x_{m,1}, \dots, x_{m,d(B_m)})$$
  For example, $a^n b^n c^n$ is generated at fan-out $k = 2$ by $S(xy) \leftarrow A(x, y)$, $A(axb, cy) \leftarrow A(x, y)$, $A(\varepsilon, \varepsilon) \leftarrow$.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* Membership of the singleton tuple $(w)$ in the least fixed point $L_G(S) \subseteq (\Sigma^*)^1$ of the immediate consequence operator induced by $P$, witnessed by a finite derivation tree of tuple-combining functions.
  * *Failure Modes:* Non-membership in $L_G(S)$ or violation of tuple-arity/fan-out typing ($d(A)$ mismatch).

---

## 2. Relational, Dependency, & Correspondence Formedness

In relational and correspondence systems, formedness is defined by the existence of a coherent relational graph (dependency arborescence), distributional equivalence class, or multi-level structural tuple satisfying simultaneous cross-level projections and global saturation laws.

### 2.1 Hellenistic *Syntaxis* & Modistic *Grammatica Speculativa* (2nd c. CE – c. 1310)

* **Sources:** Apollonius Dyscolus, *Peri Syntaxeōs* (2nd c. CE); Priscian, *Institutiones Grammaticae* (6th c. CE); Martin of Dacia, *Modi significandi* (c. 1270); Thomas of Erfurt, *Tractatus de modis significandi sive Grammatica speculativa* (c. 1300–1310).
* **Native Lexicon:** *merē tou logou*, *katallelōtēs*, *akolouthia*; *modi essendi*, *modi intelligendi*, *modi significandi* (*activus* / *passivus*, *essentialis* / *accidentalis*), *constructio* (*intransitiva* / *transitiva*), *dependens*, *terminans*, *regimen*, *congruitas*, *perfectio*.
* **Domain Situation:** Characterization of grammatical construction (*constructio*) in inflected languages (Greek, Latin) as binary head-dependent relations governed by morphological properties (*accidentia*) rather than fixed word order.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Modes of Signifying ($\mu$):** Each *dictio* becomes a *pars orationis* via *modi essentiales* $\mu_{\text{ess}}(w)$ (category-defining) and *modi accidentales* $\mu_{\text{acc}}(w)$ (inflectional/combinatorial features: case, number, person, gender, tense, voice, *ratio terminandi/dependendi*).
  2. **Binary *Constructio* & *Congruitas*:** An ordered pair $(x, y)$ stands in $\mathrm{Dep}(x, y)$ (*dependens* $\to$ *terminans*), divided into *intransitiva* (*suppositum* + *appositum*; substantive + adjective) and *transitiva* (verb + oblique case). Congruity holds iff accidental modes stand in *proportio similitudinis* (concord) or *proportio non-similitudinis* (*regimen*):
     $$\mathrm{Congruitas}(x, y) \iff \mathrm{Proportio}\!\left(\mu_{\text{acc}}(x),\; \mu_{\text{acc}}(y)\right)$$
  3. **Completeness (*perfectio*):** An *oratio* satisfies *perfectio* iff every edge is *congrua*, it contains a *suppositum* and *appositum* joined by a finite verbal mode (*modus distantis*), and no *dependens* remains without a *terminans*.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness (*oratio congrua et perfecta*):* Existence of a connected dependency graph $D = (\{1, \dots, n\}, E)$ over $w = w_1 \cdots w_n$ satisfying $\mathrm{Congruitas}$ on every edge and $\mathrm{Perfectio}$ globally.
  * *Failure Modes:* *Incongruitas* (accidental-mode disproportion) or *imperfectio* (unsaturated *dependens* or missing finite *suppositum–appositum* core).

### 2.2 Port-Royal *Grammaire Générale et Raisonnée* (1660)

* **Sources:** Antoine Arnauld & Claude Lancelot, *Grammaire générale et raisonnée* (1660); Arnauld & Nicole, *La Logique ou l'Art de penser* (1662).
* **Native Lexicon:** *concevoir*, *juger*, *raisonner*, *proposition*, *sujet*, *copule* (*verbe substantif*), *attribut*, *verbe adjectif*, *proposition principale*, *proposition incidente* (*explicative* / *déterminative*), *pronom relatif*, *ellipse*, *construction naturelle*, *construction figurée*.
* **Domain Situation:** Factoring surface expressions into underlying mental judgments (*jugements*) and surface syntactic figures.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Atomic Proposition & *Verbe Adjectif* Decomposition:** Every judgment has ternary form $\Pi = \langle S, \text{Cop}, P \rangle$; non-copular finite verbs decompose as $V_{\text{adj}}(S) \equiv \langle S, \text{est}, \mathrm{Part}(V) \rangle$.
  2. **Embedded *Propositions Incidentes* & Surface Reduction ($\rho$):** Relative pronouns introduce *explicative* (non-restrictive) or *déterminative* (restrictive) incident propositions. Surface *constructions figurées* arise via an ellipsis/reduction mapping $\rho$:
     $$\langle \text{Dieu}, \text{est}, \text{invisible} \rangle \land \langle \text{Dieu}, \text{a créé}, \text{le monde} \rangle \land \langle \text{le monde}, \text{est}, \text{visible} \rangle \xmapsto{\;\rho\;} \text{\textit{Dieu invisible a créé le monde visible}}$$
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness (*construction raisonnable*):* A surface string $w$ is either a *construction naturelle* directly realizing a valid propositional complex $\vec{\Pi}$, or a *construction figurée* possessing a recoverable preimage $\vec{\Pi} \in \rho^{-1}(w)$.
  * *Failure Modes:* Unrecoverable *ellipse* ($\rho^{-1}(w) = \emptyset$) or ill-formed underlying judgment lacking *sujet–copule–attribut* articulation.

### 2.3 Distributional Structuralism & Harrisian Operator Analysis (1933–1968)

* **Sources:** Leonard Bloomfield, *Language* (1933); Zellig S. Harris, *Methods in Structural Linguistics* (1951), *Co-occurrence and Transformation in Linguistic Structure* (1957), *Mathematical Structures of Language* (1968).
* **Native Lexicon:** *immediate constituent* (IC), *endocentric* / *exocentric*, *environment*, *substitution frame*, *distributional class*, *co-occurrence*, *kernel sentence* ($K$), *transformation* ($T$), *acceptability grading*, *operator* / *argument*.
* **Domain Situation:** Deriving syntactic classes and inter-sentential equivalences strictly from morpheme distribution and lexical co-occurrence in an observed corpus $L \subseteq \Sigma^*$.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Syntactic Congruence:** For $x \in \Sigma^*$, $\mathcal{E}_L(x) = \{(u, v) \in \Sigma^* \times \Sigma^* \mid uxv \in L\}$; $x \equiv_L y \iff \mathcal{E}_L(x) = \mathcal{E}_L(y)$. IC analysis partitions $w = u \cdot v$ into binary spans maximizing substitution classes (*endocentric* if $uv \equiv_L u$ or $uv \equiv_L v$, else *exocentric*).
  2. **Harrisian Transformation ($T$):** Sentential forms $S_1(X_1, \dots, X_n)$ and $S_2(X_1, \dots, X_n)$ stand in a symmetric transformation relation ($S_1 \leftrightarrow S_2$) iff for all lexical instantiations $\vec{x} \in X_1 \times \cdots \times X_n$, their co-occurrence acceptability grades match:
     $$A(S_1(\vec{x})) \;\approx\; A(S_2(\vec{x}))$$
     partitioning $L$ into a finite kernel basis $K$ and transformational operators $\{T_i\}$.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* Membership in the transformational closure of $K$ under $\{T_i\}$, paired with the graded co-occurrence acceptability $A(w)$ inherited from its kernel basis.
  * *Failure Modes:* Empty substitution environment ($\mathcal{E}_L(x) = \emptyset$), non-reducibility to $K$, or co-occurrence acceptability breakdown under $T$.

### 2.4 Government & Binding / Principles & Parameters (1981)

* **Sources:** Noam Chomsky, *Lectures on Government and Binding* (1981), *Barriers* (1986).
* **Native Lexicon:** *X-bar* ($\bar{X}$), *specifier*, *complement*, *adjunct*, *c-command*, *m-command*, *government*, *Move-*$\alpha$, *trace* ($t$), *chain*, $\theta$*-role*, *Case*, *governing category*, *anaphor*, *pronominal*, *R-expression*, *bounding node*, *ECP*, *PF*, *LF*.
* **Domain Situation:** Replacing construction-specific rules with universal structural invariants (Principles), binary lexical/functional settings (Parameters), and simultaneous modular filters across four representational levels.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **$\bar{X}$-Schema & C-Command:** For every head $X^0$: $X'' \to \text{Spec}\; X'$, $X' \to X'\; \text{Adj}$, $X' \to X^0\; \text{Compl}$. Node $\alpha$ *c-commands* $\beta$ iff neither dominates the other and the first branching node dominating $\alpha$ dominates $\beta$.
  2. **Multi-Level Correspondence & Modular Filters:** Four linked representations $(D, S, \text{PF}, \text{LF})$ generated by $D \xrightarrow{\text{Move-}\alpha} S \to (\text{PF}, \text{LF})$ and constrained simultaneously by:
     * *Projection Principle & $\theta$-Criterion:* Bijection between arguments and $\theta$-roles across $D$, $S$, and $\text{LF}$.
     * *Case Filter:* Every phonetically realized NP receives abstract Case under government at $S$-structure.
     * *Binding Theory:* (A) Anaphors bound in governing category; (B) Pronominals free in governing category; (C) R-expressions free everywhere.
     * *Subjacency & ECP:* Movement crosses at most one bounding node per step; non-pronominal empty categories are properly governed at $\text{LF}$.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* A valid quadruple $(D, S, \text{PF}, \text{LF})$ simultaneously satisfying all modular filters at their designated levels.
  * *Failure Modes:* Filter violation at any level ($\theta$-Criterion clash, Caseless overt NP, Binding A/B/C violation, Subjacency island violation, or ECP failure at $\text{LF}$).

### 2.5 Lexical-Functional Grammar & Glue Semantics (1982–Present)

* **Sources:** Joan Bresnan & Ronald M. Kaplan, *Lexical-Functional Grammar: A Formal System for Grammatical Representation* (1982); Mary Dalrymple (ed.), *Semantics and Syntax in Lexical Functional Grammar: The Resource Logic Approach* (1999), *Lexical Functional Grammar* (2001).
* **Native Lexicon:** *c-structure*, *f-structure*, *functional equation*, *metavariable* ($\uparrow, \downarrow$), *f-description*, *semantic form*, *Completeness*, *Coherence*, *Consistency* (Uniqueness), *s-structure* ($\sigma$-projection), *meaning constructor*, *linear implication* ($\multimap$).
* **Domain Situation:** Parallel correspondence architecture linking surface constituency (*c-structure*), abstract grammatical functions (*f-structure*), and resource-sensitive semantic assembly (*Glue Semantics*).
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Annotated $c$-Structure & $f$-Structure ($\phi$-projection):** Context-free rules annotated with functional equations over $\uparrow$ (mother's $f$-structure) and $\downarrow$ (self's $f$-structure), e.g., $S \to \underset{(\uparrow \text{SUBJ}) = \downarrow}{NP}\; \underset{\uparrow = \downarrow}{VP}$. An $f$-structure is a finite partial function $f : \text{Attr} \rightharpoonup \text{Val}$ obtained as the minimal model satisfying the instantiated $f$-description via $\phi : c\text{-nodes} \to f\text{-structures}$.
  2. **Glue Semantics ($\sigma$-projection & $\text{MILL}$):** Projection $\sigma : f\text{-structures} \to s\text{-structures}$ assigns lexical items **meaning constructors** $M : T$ pairing a $\lambda$-term $M$ with a formula $T$ of multiplicative intuitionistic linear logic ($\text{MILL}$, connectives $\multimap, \otimes$). Semantic composition is linear deduction $\Gamma_f \vdash_{\text{MILL}} M_S : \sigma(f)_t$ consuming each premise exactly once.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* A correspondence tuple $(c, f, M_S)$ where $f$ is the minimal solution to the $f$-description of $c$ satisfying *Consistency* (single-valuedness), *Completeness* (all subcategorized functions present), and *Coherence* (all present governable functions subcategorized), together with a valid linear proof $\Gamma_f \vdash_{\text{MILL}} M_S : \sigma(f)_t$.
  * *Failure Modes:* Inconsistent $f$-description (value clash), *Incompleteness* (missing governable argument), *Incoherence* (ungoverned argument), or linear resource excess/deficit in $\text{MILL}$.

---

## 3. Proof-Theoretic & Type-Theoretic Formedness

In proof-theoretic and type-theoretic systems, formedness is witnessed by a formal deduction, a typed $\lambda$-term, an algebraic homomorphism into intensional logic, or a convergent feature-checking derivation.

### 3.1 Ajdukiewicz, Lambek Calculus ($\mathbf{L}$), & Multimodal Type-Logical Grammar

* **Sources:** Kazimierz Ajdukiewicz, *Die syntaktische Konnexität* (1935); Joachim Lambek, *The Mathematics of Sentence Structure* (1958), *On the Calculus of Syntactic Types* (1961); Michael Moortgat, *Categorial Type Logics* (1997).
* **Native Lexicon:** *basic category*, *functor*, *argument*, *syntactic connexion*, *sequent*, *left/right residual* ($\backslash, /$), *cut elimination*, *non-associative Lambek calculus* ($\mathbf{NL}$), *residuated unary modalities* ($\lozenge, \Box^\downarrow$), *structural postulate*.
* **Domain Situation:** Treating syntactic combination as substructural logical inference over directional functional types, directly paired with compositional $\lambda$-calculus semantics via Curry–Howard correspondence.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  Types $\mathcal{T}$ are generated from atomic categories $\mathcal{A}$ by $A ::= p \mid A / B \mid B \backslash A \mid A \cdot B$. In associative $\mathbf{L}$, sequents $\Gamma \vdash C$ ($\Gamma \in \mathcal{T}^+$ non-empty, lacking Exchange, Weakening, and Contraction) are governed by:
  $$\frac{}{A \vdash A}\;(\text{Ax}) \qquad \frac{\Gamma \vdash A \quad \Delta_1, A, \Delta_2 \vdash C}{\Delta_1, \Gamma, \Delta_2 \vdash C}\;(\text{Cut})$$
  $$\frac{\Gamma, B \vdash A}{\Gamma \vdash A / B}\;(/R) \qquad \frac{\Delta \vdash B \quad \Gamma_1, A, \Gamma_2 \vdash C}{\Gamma_1, A/B, \Delta, \Gamma_2 \vdash C}\;(/L)$$
  $$\frac{B, \Gamma \vdash A}{\Gamma \vdash B \backslash A}\;(\backslash R) \qquad \frac{\Delta \vdash B \quad \Gamma_1, A, \Gamma_2 \vdash C}{\Gamma_1, \Delta, B\backslash A, \Gamma_2 \vdash C}\;(\backslash L)$$
  $$\frac{\Gamma \vdash A \quad \Delta \vdash B}{\Gamma, \Delta \vdash A \cdot B}\;(\cdot R) \qquad \frac{\Gamma_1, A, B, \Gamma_2 \vdash C}{\Gamma_1, A \cdot B, \Gamma_2 \vdash C}\;(\cdot L)$$
  In **Multimodal Type-Logical Grammar ($\mathbf{NL}\lozenge_{\mathcal{R}}$)**, antecedents are bracketed trees over indexed modes $i \in I$, extended with residuated unary modalities $(\lozenge_j, \Box^\downarrow_j)$ satisfying $\lozenge_j A \vdash B \iff A \vdash \Box^\downarrow_j B$, licensing controlled structural postulates (local associativity, commutativity, islands) strictly via explicit modal markers.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* Given $\mathrm{Lex} : \Sigma \to \mathcal{P}(\mathcal{T})$, a cut-free sequent proof witnessing $T_1, \dots, T_n \vdash C$ ($T_i \in \mathrm{Lex}(w_i)$) together with its Curry–Howard $\lambda$-term.
  * *Failure Modes:* Non-derivability of the sequent (directional slash mismatch, resource count imbalance, or unlicensed structural reorganization).

### 3.2 Montague Grammar (*UG* & *PTQ*, 1970–1973)

* **Sources:** Richard Montague, *Universal Grammar* (1970), *The Proper Treatment of Quantification in Ordinary English* (1973); David Dowty, Robert E. Wall, & Stanley Peters, *Introduction to Montague Semantics* (1981).
* **Native Lexicon:** *disambiguated language*, *syntactic algebra*, *analysis tree*, *Higher-Order Intensional Logic* ($\text{IL}$), *type* ($e, t, \langle a, b \rangle, \langle s, a \rangle$), *possible world* ($i \in I$), *moment of time* ($j \in J$), *intension* (${}^\wedge \alpha$), *extension* (${}^\vee \alpha$), *generalized quantifier*, *meaning postulate*, *quantifying-in* ($S_{14,n}$).
* **Domain Situation:** Uniform model-theoretic semantics for natural language via strict algebraic compositionality, capturing intensionality, scope ambiguity, and generalized quantification.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Universal Grammar Homomorphism:** A *language* is $(\mathcal{A}_{\text{Syn}}, R)$ where $\mathcal{A}_{\text{Syn}} = (A, (F_\gamma)_{\gamma \in \Gamma}, (X_\delta)_{\delta \in \Delta}, S, \delta_0)$ is a syntactic algebra of analysis trees, $R$ is an ambiguity relation to surface strings, and interpretation is a strict homomorphism $g : \mathcal{A}_{\text{Syn}} \to \mathcal{A}_{\text{IL}}$ composed with model-theoretic valuation $\llbracket \cdot \rrbracket^{\mathfrak{A}, i, j, v}$:
     $$g\!\left(F_\gamma(a_1, \dots, a_n)\right) = G_\gamma\!\left(g(a_1), \dots, g(a_n)\right)$$
  2. **Higher-Order Intensional Logic ($\text{IL}$):** Types are generated by $e, t \in \text{Type}$, $\langle a, b \rangle$, and $\langle s, a \rangle$. Over model $\mathfrak{A} = (A, I, J, \le, F)$, domains are $D_e = A$, $D_t = \{0, 1\}$, $D_{\langle a, b \rangle} = D_b^{D_a}$, and $D_{\langle s, a \rangle} = D_a^{I \times J}$. Intension ${}^\wedge \alpha \in \text{ME}_{\langle s, a \rangle}$ denotes $\lambda \langle i, j \rangle.\, \llbracket \alpha \rrbracket^{\mathfrak{A}, i, j, v}$; extension ${}^\vee \beta \in \text{ME}_a$ denotes $\llbracket \beta \rrbracket^{\mathfrak{A}, i, j, v}(\langle i, j \rangle)$, satisfying ${}^\vee {}^\wedge \alpha = \alpha$.
  3. **Category-to-Type Mapping ($f$) & Generalized Quantifiers:** $f(t) = t$, $f(CN) = f(IV) = \langle e, t \rangle$, $f(T) = \langle \langle s, \langle e, t \rangle \rangle, t \rangle$ (lifting NPs to sets of properties: $g(\text{John}) = \lambda P.\, P\{{}^\wedge j\}$, $g(\text{every } \zeta) = \lambda P.\, \forall x\, [\zeta'(x) \to P\{{}^\wedge x\}]$). Scope ambiguities correspond to distinct analysis trees applying *quantifying-in* ($S_{14,n}$).
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* A triple $(a, g(a), \llbracket g(a) \rrbracket^{\mathfrak{A}, i, j, v})$ where $a \in P_\delta$ is a disambiguated analysis tree with $(a, w) \in R$, $g(a) \in \text{ME}_{f(\delta)}$ is well-typed in $\text{IL}$, and $\mathfrak{A}$ satisfies all meaning postulates.
  * *Failure Modes:* Absence of an analysis tree $a \in P_\delta$ mapping to $w$ under $R$, $\text{IL}$ type mismatch, or unbound index under $S_{14,n}$.

### 3.3 Combinatory Categorial Grammar (CCG) (Steedman, 2000)

* **Sources:** Mark Steedman, *The Syntactic Process* (2000); K. Vijay-Shanker & David J. Weir, *The Equivalence of Four Extensions of Context-Free Grammars* (1994).
* **Native Lexicon:** *category*, *application* ($>, <$), *harmonic composition* ($\mathbf{B}$), *crossed composition* ($\mathbf{B}_\times$), *generalized composition* ($\mathbf{B}^n$), *type-raising* ($\mathbf{T}$), *substitution* ($\mathbf{S}$), *spurious ambiguity*, *normal-form derivation*.
* **Domain Situation:** Mildly context-sensitive categorial syntax replacing full Lambek hypothetical reasoning with a bounded inventory of combinators tightly coupled to $\lambda$-semantics.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  * Forward/Backward Application: $X/Y : f \quad Y : a \Rightarrow X : f(a)$ and $Y : a \quad X\backslash Y : f \Rightarrow X : f(a)$.
  * Forward Harmonic Composition ($\mathbf{B}$): $X/Y : f \quad Y/Z : g \Rightarrow X/Z : \lambda z.\, f(g(z))$.
  * Backward Crossed Composition ($< \mathbf{B}_\times$): $Y/Z : g \quad X\backslash Y : f \Rightarrow X/Z : \lambda z.\, f(g(z))$.
  * Type-Raising ($\mathbf{T}$): $X : a \Rightarrow T/(T\backslash X) : \lambda f.\, f(a)$ (restricted to a finite order-preserving target set $T$).
  * Forward Substitution ($\mathbf{S}$): $(X/Y)/Z : f \quad Y/Z : g \Rightarrow X/Z : \lambda z.\, f(z)(g(z))$.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* A combinatory derivation from lexical entries $w_i \mapsto T_i : \tau_i$ to $C : \sigma$, yielding an associated $\lambda$-term $\sigma$ (with equivalence classes modulo *spurious ambiguity* canonized by Eisner normal-form constraints).
  * *Failure Modes:* Unreducible category sequence (no sequence of licensed combinators yields $C$) or violation of bounded composition/type-raising restrictions.

### 3.4 Abstract Categorial Grammars (ACG) (de Groote, 2001)

* **Sources:** Philippe de Groote, *Towards Abstract Categorial Grammars* (2001); Sylvain Salvati, *Encoding Second Order String ACG with Deterministic Tree Walking Transducers* (2007).
* **Native Lexicon:** *higher-order linear signature*, *abstract vocabulary*, *object vocabulary*, *lexicon* (linear $\lambda$-morphism), *abstract language*, *object language*, *order of a signature*.
* **Domain Situation:** Separating abstract grammatical structure from both surface realization (strings/trees) and logical interpretation (semantic $\lambda$-terms) within a single uniform linear $\lambda$-calculus framework.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  A **higher-order linear signature** is $\Sigma = (A, C, \tau)$ with atomic types $A$, constants $C$, and linear implicative typing $\tau : C \to \mathcal{T}_{\multimap}(A)$ ($T ::= a \mid T_1 \multimap T_2$). An **ACG** is $\mathcal{G} = (\Sigma_1, \Sigma_2, \mathcal{L}, s)$ with abstract vocabulary $\Sigma_1$, object vocabulary $\Sigma_2$, distinguished type $s \in \mathcal{T}_{\multimap}(A_1)$, and **lexicon** $\mathcal{L} = (\eta, \theta)$ preserving linear typing ($\vdash_{\Sigma_2} \theta(c) : \hat{\eta}(\tau_1(c))$), extended homomorphically to $\hat{\mathcal{L}} : \Lambda(\Sigma_1) \to \Lambda(\Sigma_2)$. Strings are encoded via Church-style linear string type $\text{str} = o \multimap o$ with concatenation $+ = \lambda x\, y\, z.\, x(y\, z)$.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* The abstract language $\mathcal{A}(\mathcal{G}) = \{t \in \Lambda(\Sigma_1) \mid \vdash_{\Sigma_1} t : s\}$ and object language $\mathcal{O}(\mathcal{G}) = \hat{\mathcal{L}}(\mathcal{A}(\mathcal{G}))$; an object term $u \in \Lambda(\Sigma_2)$ is formed iff $\exists t \in \mathcal{A}(\mathcal{G})$ with $\hat{\mathcal{L}}(t) =_{\beta\eta} u$.
  * *Failure Modes:* Empty preimage ($\hat{\mathcal{L}}^{-1}(u) \cap \mathcal{A}(\mathcal{G}) = \emptyset$) or linear typing violation (non-linear variable occurrence).

### 3.5 Minimalist Program (BPS) & Stabler's Minimalist Grammars (1995–Present)

* **Sources:** Noam Chomsky, *The Minimalist Program* (1995), *Derivation by Phase* (2001), *Problems of Projection* (2013); Edward P. Stabler, *Derivational Minimalism* (1997), *Computational Perspectives on Minimalism* (2011); Jens Michaelis, *Derivational Minimalism is Mildly Context-Sensitive* (2001); Hendrik Harkema, *A Characterization of Minimalist Languages* (2001).
* **Native Lexicon:** *Bare Phrase Structure* (BPS), *External/Internal Merge*, *Copy Theory*, *Probe*, *Goal*, *Agree*, $[iF], [uF]$, *Phase* ($v^*P, CP$), *Phase Impenetrability Condition* (PIC), *Transfer*, *Full Interpretation* (FI), *convergence*, *crash*; *selector* (`=f`), *category* (`f`), *licensor* (`+f`), *licensee* (`-f`), *lexical/derived expression* (`::`, `:`), *chain*, *Shortest Move Constraint* (SMC).
* **Domain Situation:** Reducing syntax to recursive set formation and feature valuation evaluated at interfaces (BPS), and providing an explicit deductive calculus of feature-checking chains whose weak generative capacity coincides with MCFG/LCFRS (Stabler's MG).
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Bare Phrase Structure:** Over a workspace $W$ of syntactic objects: $\mathrm{Merge}(\alpha, \beta) = \{\alpha, \beta\}$ (External Merge for disjoint $\alpha, \beta \in W$; Internal Merge for $\beta \in \mathrm{Term}(\alpha)$ leaving two copies). $\mathrm{Agree}$ matches an unvalued Probe $[uF:\_]$ to the closest Goal $[iF:v]$ in its c-command domain (subject to PIC), marking $[uF]$ for deletion at Phase Transfer $\tau$ to $(\text{SM}, \text{CI})$.
  2. **Stabler's Minimalist Grammar ($G = (\Sigma, \text{Base}, \text{Lex}, c)$):** Over $\text{Syn} = \{=f, f, +f, -f \mid f \in \text{Base}\}$, an expression is a sequence of chains $s \cdot \delta, \alpha_1, \dots, \alpha_k$ ($\cdot \in \{\text{::}, \text{:}\}$, $\gamma_i \in \{-f\}^+$), closed under five rules:
     $$\frac{s \text{::} =f\,\gamma \qquad t \cdot f, \alpha}{st \text{:} \gamma, \alpha}\;(\text{merge}_1) \qquad \frac{s \text{:} =f\,\gamma, \alpha \qquad t \cdot f, \beta}{ts \text{:} \gamma, \alpha, \beta}\;(\text{merge}_2)$$
     $$\frac{s \cdot =f\,\gamma, \alpha \qquad t \cdot f\,\delta, \beta}{s \text{:} \gamma, \alpha, t \text{:} \delta, \beta}\;(\text{merge}_3,\; \delta \neq \varepsilon)$$
     $$\frac{s \text{:} +f\,\gamma, \alpha_1, t \text{:} -f, \alpha_2}{ts \text{:} \gamma, \alpha_1, \alpha_2}\;(\text{move}_1) \qquad \frac{s \text{:} +f\,\gamma, \alpha_1, t \text{:} -f\,\delta, \alpha_2}{s \text{:} \gamma, \alpha_1, t \text{:} \delta, \alpha_2}\;(\text{move}_2,\; \delta \neq \varepsilon)$$
     *Shortest Move Constraint (SMC):* $\text{move}_1, \text{move}_2$ apply only if no chain in $\alpha_1$ or $\alpha_2$ begins with $-f$.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness (*Convergence*):* In BPS, a derivation whose transferred objects satisfy *Full Interpretation* at $\text{SM}$ and $\text{CI}$ (zero surviving unvalued/uninterpretable features). In Stabler's MG, derivability of the single-chain expression $w \cdot c$ (zero remaining moving chains, all non-categorial features canceled) under SMC.
  * *Failure Modes:* Derivational *crash* (unvalued $[uF]$ reaching $\text{SM}/\text{CI}$), PIC violation, uncanceled moving chain, or SMC violation (two competing $-f$ chains).

---

## 4. Order-Theoretic, Constraint, & Optimality Formedness

In order-theoretic and optimality systems, formedness is defined by partial orders of information (bounded complete partial orders under subsumption and unification) or by minimality in a lexicographic harmonic ordering over competing candidates.

### 4.1 Logic of Typed Feature Structures & HPSG (Carpenter, 1992; Pollard & Sag, 1994)

* **Sources:** Carl Pollard & Ivan A. Sag, *Information-Based Syntax and Semantics* (1987), *Head-Driven Phrase Structure Grammar* (1994); Bob Carpenter, *The Logic of Typed Feature Structures* (1992).
* **Native Lexicon:** *signature*, *type hierarchy*, *appropriateness*, *Attribute-Value Matrix* (AVM), *typed feature structure*, *reentrancy* (structure-sharing), *subsumption* ($\sqsubseteq$), *unification* ($\sqcup$), *sign* (`PHON`, `SYNSEM`, `LOCAL`, `NONLOCAL`, `DTRS`), *Head Feature Principle* (HFP), *Valence Principle*, *ID Schema*.
* **Domain Situation:** Declarative, non-derivational specification of linguistic signs in which phonological, syntactic, semantic, and contextual constraints are satisfied simultaneously as partial information structures.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Signature:** $(\text{Type}, \sqsubseteq, \text{Feat}, \text{Approp})$ where $(\text{Type}, \sqsubseteq)$ is a bounded complete partial order (BCPO) with least element $\bot$, and $\text{Approp} : \text{Feat} \times \text{Type} \rightharpoonup \text{Type}$ is monotonic with unique feature introduction.
  2. **Typed Feature Structure:** A finite rooted directed graph $F = (Q, \bar{q}, \theta, \delta)$ with typing $\theta : Q \to \text{Type}$ and partial transition $\delta : Q \times \text{Feat} \rightharpoonup Q$. *Reentrancy* holds between paths $\pi_1, \pi_2 \in \text{Feat}^*$ iff $\delta(\bar{q}, \pi_1) = \delta(\bar{q}, \pi_2)$. $F$ is *well-typed* iff $\delta(q, f) = q' \implies \text{Approp}(f, \theta(q)) \sqsubseteq \theta(q')$.
  3. **Subsumption & Unification:** $F_1 \sqsubseteq F_2$ iff there exists a total morphism $h : Q_1 \to Q_2$ preserving root, type monotonicity ($\theta_1(q) \sqsubseteq \theta_2(h(q))$), and transitions. Unification $F_1 \sqcup F_2$ is the least upper bound in $(\mathcal{F}, \sqsubseteq)$, yielding inconsistency ($\top$) when no upper bound exists.
  4. **HPSG Principles:** Universal constraints on `headed-phrase` subtypes (HFP: reentrancy of `SYNSEM|LOCAL|CAT|HEAD` between mother and head daughter; Valence Principle; ID Schemata).
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* A *totally well-typed* and *sort-resolved* feature structure $F \neq \top$ satisfying all lexical descriptions, ID schemata, and universal principles under unification.
  * *Failure Modes:* Unification clash ($\top$, incompatible types or reentrant values), failure of well-typing, or incomplete sort-resolution.

### 4.2 Optimality Theory (Prince & Smolensky, 1993)

* **Sources:** Alan Prince & Paul Smolensky, *Optimality Theory: Constraint Interaction in Generative Grammar* (1993/2004); Jane Grimshaw, *Projection, Heads, and Optimality* (1997).
* **Native Lexicon:** *Input* ($I$), *Generator* ($\mathrm{GEN}$), *Constraint Set* ($\mathrm{CON}$), *strict domination* ($\gg$), *violation profile*, *Harmony* ($\succ_{\mathcal{H}}$), *Evaluator* ($\mathrm{EVAL}$), *tableau*, *Faithfulness* / *Markedness*, *factorial typology*.
* **Domain Situation:** Phonological and syntactic analysis via parallel competition among candidate outputs evaluated against a universal set of violable, strictly ranked constraints.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  An OT grammar is $G = (\mathrm{GEN}, \mathrm{CON}, \gg)$ with $\mathrm{GEN} : \mathcal{I} \to \mathcal{P}(\mathcal{O})$ and violation-counting functions $C_k : \mathcal{I} \times \mathcal{O} \to \mathbb{N}$ strictly ordered $C_1 \gg C_2 \gg \dots \gg C_m$. Candidate $o_1$ is strictly more harmonic than $o_2$ ($o_1 \succ_{\mathcal{H}} o_2$) iff $\vec{v}(o_1)$ is lexicographically smaller than $\vec{v}(o_2)$:
  $$o_1 \succ_{\mathcal{H}} o_2 \iff \exists k \in \{1, \dots, m\}\; \Big[\; C_k(I, o_1) < C_k(I, o_2) \;\land\; \forall j < k,\; C_j(I, o_1) = C_j(I, o_2) \;\Big]$$
  $$\mathrm{EVAL}(I) = \{o \in \mathrm{GEN}(I) \mid \neg \exists o' \in \mathrm{GEN}(I),\; o' \succ_{\mathcal{H}} o\}$$
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness (*Optimality*):* Membership $o \in \mathrm{EVAL}(I)$—comparative minimality in the lexicographic violation order over $\mathrm{GEN}(I)$ (where optimal candidates may incur non-zero violations).
  * *Failure Modes:* Harmonic suboptimality (existence of a fatal violation at rank $k$ relative to a competing candidate $o' \in \mathrm{GEN}(I)$).

---

## 5. Algebraic & Derivative Formedness

In algebraic and derivative systems, formedness is defined by fixed points of polynomial systems over formal power series or by deterministic iterated derivative trajectories over predicate algebras.

### 5.1 Algebraic Characterization of CFGs (Chomsky & Schützenberger, 1963)

* **Sources:** Noam Chomsky & Marcel-Paul Schützenberger, *The Algebraic Theory of Context-Free Languages* (1963); Werner Kuich & Arto Salomaa, *Semirings, Automata, Languages* (1986).
* **Native Lexicon:** *formal power series* ($\mathbb{N}\langle\!\langle \Sigma^* \rangle\!\rangle$), *algebraic series*, *polynomial fixed point*, *ambiguity count*, *Dyck language* ($D_k$), *rational transduction*.
* **Domain Situation:** Characterizing context-free grammars as non-commutative algebraic equations and decomposing every context-free language into balanced-bracket and regular components.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Polynomial Fixed-Point System:** Every CFG $G = (V_N, \Sigma, P, S)$ induces a system of polynomial equations $X_i = p_i(X_1, \dots, X_n)$ over the non-commutative formal power series semiring $\mathbb{N}\langle\!\langle \Sigma^* \rangle\!\rangle$. Its least fixed point $r = \sum_{w \in \Sigma^*} \langle r, w \rangle w$ assigns to each string $w$ its exact ambiguity count $\langle r, w \rangle \in \mathbb{N} \cup \{\infty\}$.
  2. **Chomsky–Schützenberger Representation Theorem:** Every context-free language $L \subseteq \Sigma^*$ admits a representation $L = h(D_k \cap R)$ for a Dyck language $D_k$, a regular language $R$, and a monoid homomorphism $h$.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* The coefficient $\langle r_S, w \rangle \in \mathbb{N} \cup \{\infty\}$ of $w$ in the least fixed-point power series $r_S$ (with $\langle r_S, w \rangle = 1$ characterizing unambiguous formedness and $\langle r_S, w \rangle > 1$ quantifying structural ambiguity).
  * *Failure Modes:* Zero support ($\langle r_S, w \rangle = 0$).

### 5.2 Predicative Regular Derivative Algebras (Kleene, 1956; Brzozowski, 1964; Antimirov, 1996)

* **Sources:** Stephen C. Kleene, *Representation of Events in Nerve Nets and Finite Automata* (1956); Janusz A. Brzozowski, *Derivatives of Regular Expressions* (1964); Valentin Antimirov, *Partial Derivatives of Regular Expressions* (1996).
* **Native Lexicon:** *regular expression*, *nullability* ($\nu$), *Brzozowski derivative* ($D_a$), *partial derivative*, *labeled concatenation*, *ordered alternation*, *first-match precedence*, *scoped sub-expression*.
* **Domain Situation:** Algebraic, deterministic, linear-time recognition and proof-carrying structural decomposition of sequences over either finite alphabets $\Sigma$ or open-domain predicate spaces $\mathcal{P}$ acting on structured referents $\mathcal{R}$.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  Over unary predicates $\mathcal{P}$ on referents $r \in \mathcal{R}$, expressions are generated by $E ::= \emptyset \mid \varepsilon \mid p \mid E_1 \cdot E_2 \mid E_1 \mid E_2 \mid E^*$ (extended with labeled slots and scoped sub-expressions).
  1. **Nullability ($\nu : \mathcal{E} \to \{\emptyset, \varepsilon\}$):**
     $$\nu(\emptyset) = \emptyset, \quad \nu(\varepsilon) = \varepsilon, \quad \nu(p) = \emptyset, \quad \nu(E^*) = \varepsilon$$
     $$\nu(E_1 \cdot E_2) = \nu(E_1) \cap \nu(E_2), \quad \nu(E_1 \mid E_2) = \nu(E_1) \cup \nu(E_2)$$
  2. **Derivative Operator ($D_r : \mathcal{E} \to \mathcal{E}$):**
     $$D_r(\emptyset) = \emptyset, \qquad D_r(\varepsilon) = \emptyset, \qquad D_r(p) = \begin{cases} \varepsilon & \text{if } r \models p \\ \emptyset & \text{otherwise} \end{cases}$$
     $$D_r(E_1 \cdot E_2) = D_r(E_1) \cdot E_2 \;\mid\; \nu(E_1) \cdot D_r(E_2)$$
     $$D_r(E_1 \mid E_2) = D_r(E_1) \mid D_r(E_2), \qquad D_r(E^*) = D_r(E) \cdot E^*$$
  3. **Ordered Alternation:** Under $(k_1 : E_1 \prec \cdots \prec k_m : E_m)$, evaluation commits deterministically to the first branch $k_i$ with non-empty derivative, tagging $(k_i, \omega_i)$ in the witness without backtracking.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* Termination of the iterated derivative in nullability, $\nu(D_{r_n}(\cdots D_{r_1}(E)\cdots)) = \varepsilon$, with the sequence of non-empty derivative transitions defining the unique conformed parse witness.
  * *Failure Modes:* Collapse to the annihilator $\emptyset$ at an exact localized token index $t$ (or non-nullability $\nu(E_{\text{final}}) = \emptyset$ at end-of-sequence).

---

## 6. Measure-Theoretic & Probabilistic Formedness

In stochastic and nonparametric Bayesian systems, formedness is a graded algebraic or probabilistic valuation over $\Sigma^*$ or over constrained structural supports $\mathcal{Y}(x)$, governed by global measure-theoretic invariants (tightness, partition-function finiteness).

### 6.1 Semiring-Weighted Grammars & PCFGs (Booth & Thompson, 1973; Goodman, 1999; Chi, 1999)

* **Sources:** Taylor L. Booth & Richard A. Thompson, *Applying Probability Measures to Abstract Languages* (1973); Joshua Goodman, *Semiring Parsing* (1999); Zhiyi Chi, *Statistical Properties of Probabilistic Context-Free Grammars* (1999).
* **Native Lexicon:** *semiring*, *inside weight* ($\beta$), *outside weight* ($\alpha$), *Viterbi derivation*, *PCFG*, *consistency* (*tightness*), *first-moment expectation matrix* ($M$), *spectral radius* ($\rho(M)$).
* **Domain Situation:** Assigning algebraic valuations, probabilities, or optimization costs across ambiguous derivation sets $\mathrm{Der}_G(x)$.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Semiring Valuation:** Over semiring $\mathcal{S} = (K, \oplus, \otimes, \bar{0}, \bar{1})$ and weighted grammar $G = (V, \Sigma, R, S, w)$ ($w : R \to K$), the valuation of $x$ is:
     $$\mathcal{M}_G(x) = \bigoplus_{d \in \mathrm{Der}_G(x)} \bigotimes_{r \in d} w(r)$$
     Instantiations include Boolean $(\{0, 1\}, \lor, \land, 0, 1)$, Counting $(\mathbb{N} \cup \{\infty\}, +, \times, 0, 1)$, Inside/Probability $(\mathbb{R}_{\ge 0} \cup \{\infty\}, +, \times, 0, 1)$, and Tropical/Viterbi $(\mathbb{R}_{\ge 0} \cup \{\infty\}, \min, +, \infty, 0)$.
  2. **PCFG Tightness (Booth–Thompson & Chi):** For locally normalized rules ($\sum_{(A \to \alpha) \in R} w(A \to \alpha) = 1$), $G$ defines a tight probability measure ($\sum_{x \in \Sigma^*} \mathcal{M}_G(x) = 1$) if the spectral radius $\rho(M) < 1$ of the first-moment expectation matrix $M_{ij}$. By Chi's Theorem (1999), any PCFG estimated by MLE/EM from a finite corpus of finite trees/strings is guaranteed to be tight.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* Graded valuation $\mathcal{M}_G(x) \in K$, paired in the probabilistic regime with global tightness $\sum_{x \in \Sigma^*} \mathcal{M}_G(x) = 1$ and maximal-weight (Viterbi) derivation(s) $\arg\max_{d \in \mathrm{Der}_G(x)} W(d)$.
  * *Failure Modes:* Annihilator valuation $\bar{0}$ (zero support) or non-tight probability mass leakage ($\sum_{x \in \Sigma^*} \mathcal{M}_G(x) < 1$, $\rho(M) > 1$).

### 6.2 Data-Oriented Parsing (DOP) & Adaptor Grammars (Bod, 1998; Johnson et al., 2007)

* **Sources:** Rens Bod, *Beyond Grammar: An Experience-Based Theory of Language* (1998); Mark Johnson, Thomas L. Griffiths, & Sharon Goldwater, *Adaptor Grammars: A Framework for Specifying Compositional Nonparametric Bayesian Models* (2007).
* **Native Lexicon:** *Stochastic Tree-Substitution Grammar* (STSG), *elementary fragment*, *leftmost substitution* ($\circ$), *adapted nonterminal*, *Pitman–Yor Process* ($\mathrm{PY}(a, b, H)$), *Chinese Restaurant Process* (CRP), *exchangeability*, *power-law reuse*.
* **Domain Situation:** Extending generative productivity beyond depth-1 context-free rules by caching and reusing arbitrary memorized subtrees with nonparametric Bayesian probability weights.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  An **Adaptor Grammar** is $(G, \mathbf{A}, \mathbf{C})$ where $G$ is a PCFG, $\mathbf{A} \subseteq V$ are *adapted* nonterminals, and each $A \in \mathbf{A}$ has adaptor $C_A = \mathrm{PY}(a_A, b_A, H_A)$ ($0 \le a_A < 1$, $b_A > -a_A$, base distribution $H_A$ defined by $G$). After $n_A$ expansions across $K_A$ cached subtrees $t_1, \dots, t_{K_A}$ with counts $n_{A,1}, \dots, n_{A,K_A}$:
  $$P(t \mid \text{cache}_A) = \begin{cases} \dfrac{n_{A,k} - a_A}{n_A + b_A} & \text{if } t = t_k \text{ (reuse cached subtree } t_k\text{)} \\[10pt] \dfrac{K_A a_A + b_A}{n_A + b_A} \, H_A(t) & \text{if } t \text{ is newly generated from } G \end{cases}$$
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* Exchangeable marginal posterior likelihood $P(\mathbf{w} \mid G, \mathbf{A}, \mathbf{C}) = \sum_{\mathbf{t}} P(\mathbf{w}, \mathbf{t} \mid G, \mathbf{A}, \mathbf{C})$ over joint latent derivation forests and cached subtree tables.
  * *Failure Modes:* Zero base support ($H_A(t) = 0$) or invalid Pitman–Yor hyperparameter regime ($b_A \le -a_A$).

### 6.3 Globally Normalized Log-Linear, CRF, & SAVG Models (Abney, 1997; Lafferty et al., 2001)

* **Sources:** Steven P. Abney, *Stochastic Attribute-Value Grammars* (1997); John Lafferty, Andrew McCallum, & Fernando Pereira, *Conditional Random Fields* (2001); Noah A. Smith & Mark Johnson, *Weighted and Probabilistic Context-Free Grammars Are Equally Expressive* (2007).
* **Native Lexicon:** *feature function* ($\phi_k$), *parameter vector* ($\theta$), *exponential family*, *partition function* ($Z_\theta$), *global normalization*, *label bias*, *conditional likelihood*, *Stochastic Attribute-Value Grammar* (SAVG).
* **Domain Situation:** Defining valid probability distributions over non-context-free structures (such as reentrant HPSG/LFG feature structures) or globally normalized parse trees where local rule independence fails.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  Given symbolic grammar $\mathcal{G}$ defining admissible support $\mathcal{Y}(x)$ (or global support $\Omega = L_{\text{struct}}(\mathcal{G})$), feature map $\phi : \mathcal{X} \times \mathcal{Y} \to \mathbb{R}^d$, and weights $\theta \in \mathbb{R}^d$:
  $$P_\theta(y \mid x) = \frac{1}{Z_\theta(x)} \exp\!\left(\theta^\top \phi(x, y)\right), \qquad Z_\theta(x) = \sum_{y' \in \mathcal{Y}(x)} \exp\!\left(\theta^\top \phi(x, y')\right)$$
  In Abney's SAVG, $P_\theta(F) = Z_\theta^{-1} \exp(\theta^\top \phi(F))$ normalizes globally over the infinite set $\Omega$ of valid feature structures.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* Hard admissibility via symbolic support $\mathcal{Y}(x)$, refined by globally normalized probability $P_\theta(y \mid x) \in (0, 1]$ and MAP decoding $\hat{y} = \arg\max_{y \in \mathcal{Y}(x)} \theta^\top \phi(x, y)$.
  * *Failure Modes:* Empty symbolic support ($\mathcal{Y}(x) = \emptyset$) or divergent global partition function ($Z_\theta = \infty$).

---

## 7. Circuit-Theoretic & Continuous Geometric Formedness

In neural sequence architectures, formedness operates simultaneously as a continuous autoregressive probability measure over $\Sigma^* \cdot \mathrm{eos}$, a uniform circuit-complexity acceptance class under bounded precision, and a linearly recoverable metric geometry in activation space $\mathbb{R}^d$.

### 7.1 Autoregressive Tightness & Transformer Sequence Transducers (2017–Present)

* **Sources:** Ashish Vaswani et al., *Attention Is All You Need* (2017); Li Du et al., *A Measure-Theoretic Characterization of Tight Language Models* (2023).
* **Native Lexicon:** *autoregressive language model*, *tightness*, *residual stream*, *multi-head self-attention*, *causal mask*, *positional encoding*, *surprisal*.
* **Domain Situation:** Parameterizing conditional token distributions over $\Sigma \cup \{\mathrm{eos}\}$ via parallelizable depth-$L$ self-attention networks.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **Autoregressive Measure:** Given $f_\theta : \Sigma^{<t} \to \mathbb{R}^{|\Sigma| + 1}$:
     $$P_\theta(w_1 \cdots w_n \cdot \mathrm{eos}) = \prod_{t=1}^{n+1} \mathrm{softmax}\!\left(f_\theta(w_{<t})\right)_{w_t}, \qquad w_{n+1} = \mathrm{eos}$$
     The model is **tight** iff $\sum_{w \in \Sigma^*} P_\theta(w \cdot \mathrm{eos}) = 1$ (zero probability mass leaked to infinite sequences $\Sigma^\omega$).
  2. **Transformer Transducer:** Embedding $w_1 \cdots w_n$ into $H^{(0)} \in \mathbb{R}^{n \times d}$ ($E(w_i) + p_i$), each layer $\ell \in \{1, \dots, L\}$ computes:
     $$\mathrm{Attn}_h(H) = \mathrm{softmax}\!\left(\frac{(H W_h^Q)(H W_h^K)^\top}{\sqrt{d_k}} + M\right)(H W_h^V)$$
     $$H^{(\ell)} = \mathrm{LN}\!\Big(\tilde{H}^{(\ell)} + \mathrm{FFN}\!\big(\tilde{H}^{(\ell)}\big)\Big), \qquad \tilde{H}^{(\ell)} = \mathrm{LN}\!\Big(H^{(\ell-1)} + \mathrm{Concat}_h\!\big(\mathrm{Attn}_h(H^{(\ell-1)})\big) W^O\Big)$$
     with causal mask $M_{ij} = -\infty$ for $j > i$.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* Continuous log-likelihood $\log P_\theta(w \cdot \mathrm{eos}) \in (-\infty, 0]$, token-level surprisal $S(w_t \mid w_{<t}) = -\log_2 P_\theta(w_t \mid w_{<t})$, and minimal-pair comparative preference $\log P_\theta(w_1) > \log P_\theta(w_2)$ subject to global tightness.
  * *Failure Modes:* Non-tightness (mass leakage to $\Sigma^\omega$) or minimal-pair surprisal inversion.

### 7.2 Formal Expressivity, Circuit Complexity, & C-RASP (2020–Present)

* **Sources:** Michael Hahn, *Theoretical Limitations of Self-Attention in Neural Sequence Models* (2020); Gail Weiss, Yoav Goldberg, & Eran Yahav, *Thinking Like Transformers* (2021); William Merrill, Ashish Sabharwal, & Noah A. Smith, *Saturated Transformers are Constant-Depth Threshold Circuits* (2022); Lena Strobl et al., *What Formal Languages Can Transformers Express? A Survey* (2024); Andy Yang & David Chiang, *Counting Like Transformers: Compiling Temporal Counting Logic to Softmax Transformers* (2024).
* **Native Lexicon:** *Unique Hard-Attention Transformer* (UHAT), *Average Hard-Attention Transformer* (AHAT), *log-precision Transformer*, *RASP*, *C-RASP*, *circuit complexity* ($\mathsf{AC}^0, \mathsf{TC}^0, \mathsf{NC}^1$), *temporal counting logic* ($\mathsf{FO}[\text{M}], \mathsf{FO}(\text{COUNT})$).
* **Domain Situation:** Determining the exact formal-language recognition capacity of fixed-depth, fixed-width Transformers as sequence length $n \to \infty$ under specified attention and arithmetic-precision regimes.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  1. **UHAT:** Argmax attention restricts recognition to $\mathsf{AC}^0$ (constant-depth, polynomial-size Boolean circuits with unbounded fan-in) and first-order logic with arbitrary numerical predicates; excludes $\text{PARITY}$ and unbounded $\text{DYCK}_2$.
  2. **AHAT & Log-Precision Softmax:** With $O(\log n)$-bit precision, every fixed-depth Transformer is simulable in uniform $\mathsf{TC}^0$ (constant-depth threshold circuits, strictly inside $\mathsf{NC}^1$ assuming $\mathsf{TC}^0 \subsetneq \mathsf{NC}^1$).
  3. **C-RASP:** Temporal counting logic providing an exact compilation correspondence with fixed-precision masked self-attention, capturing bounded-depth hierarchical structures and counting languages (e.g., $a^n b^n c^n$) while excluding non-$\mathsf{TC}^0$ regular languages such as $A_5$-group word problems.
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* Discrete acceptance $w \in L(T)$ via readout classifier on $H^{(L)}$ under a specified precision/attention regime, witnessed by the layerwise attention-routing graph or C-RASP program.
  * *Failure Modes:* Circuit-class non-expressibility (asymptotic collapse of recognition accuracy on $\text{PARITY}$, unbounded $\text{DYCK}_2$, or $A_5$ word problems as $n \to \infty$).

### 7.3 Continuous Syntactic Geometry (Structural Probing)

* **Sources:** John Hewitt & Christopher D. Manning, *A Structural Probe for Finding Syntax in Word Representations* (2019).
* **Native Lexicon:** *structural probe*, *Mahalanobis inner product*, *dependency tree distance* ($d_T$), *parse tree depth*, *low-rank linear subspace*.
* **Domain Situation:** Testing whether discrete hierarchical syntactic relations are linearly recoverable from continuous contextual representations $h_i^{(\ell)} \in \mathbb{R}^d$.
* **Carrier Space ($\mathcal{X}$) & Formal Apparatus ($\mathcal{R}$):**
  A low-rank linear map $B \in \mathbb{R}^{k \times d}$ defines a squared Mahalanobis distance and norm on hidden states:
  $$d_B(h_i, h_j)^2 = (h_i - h_j)^\top B^\top B (h_i - h_j) \approx d_T(w_i, w_j), \qquad \|B h_i\|_2^2 \approx \mathrm{depth}_T(w_i)$$
* **Structure of Formedness ($\mathbf{\Omega}_{\mathcal{G}}$) & Native Failure Modes:**
  * *Formedness:* Linear isometric embeddability of the dependency tree metric $(T, d_T)$ into $(\mathbb{R}^k, \|\cdot\|_2^2)$, with recovered minimum spanning tree $\hat{T}_B$ witnessing hierarchical structure.
  * *Failure Modes:* Metric distortion (failure of $d_B^2$ to separate syntactic attachment levels or reconstruct the gold dependency arborescence).