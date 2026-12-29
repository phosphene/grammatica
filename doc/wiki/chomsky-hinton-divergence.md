---
uri: grammatica/wiki/chomsky-hinton-divergence
title: Formal Divergences Between Symbolic-Generative and Connectionist-Neural Formedness (Grodzinsky, 2026)
owner: edphos
status: living
updated: 2026-12-29
description: "Expanded mathematical formalization and genealogical specification of the structural, empirical, and mechanistic divergences separating Transformational Generative / Minimalist Grammar from Deep Neural Language Models, grounded in Yosef Grodzinsky's How Deeply Human Is Language? (MIT Press, 2026) and its primary theoretical and experimental prior art."
---

# Formal Divergences: Symbolic-Generative vs. Connectionist-Neural Formedness

**Primary Analytical Anchor:** Yosef Grodzinsky, *How Deeply Human Is Language? Chomsky, the Brain, and the AI Fantasy* (Cambridge, MA: MIT Press, 2026).

Within `phosphene/grammatica`, the architectural and epistemological tension between the **Chomsky tradition** (Transformational Generative Grammar, Principles & Parameters, and Minimalist Syntax, denoted $\mathcal{G}_{\text{TGG}}$) and the **Hinton tradition** (connectionist neural networks, backpropagation-trained deep architectures, and autoregressive Transformer Large Language Models, denoted $\mathcal{G}_{\text{LLM}}$) is formalized as a structural incommensurability between two distinct formedness triples:

$$\mathcal{G}_{\text{TGG}} = \langle \mathcal{X}_{\text{TGG}},\; \mathcal{R}_{\text{TGG}},\; \mathbf{\Omega}_{\text{TGG}} \rangle, \qquad \mathcal{M}_{\text{TGG}} : \mathcal{X}_{\text{TGG}} \longrightarrow \mathbf{\Omega}_{\text{TGG}}$$

$$\mathcal{G}_{\text{LLM}} = \langle \mathcal{X}_{\text{LLM}},\; \mathcal{R}_{\text{LLM}},\; \mathbf{\Omega}_{\text{LLM}} \rangle, \qquad \mathcal{M}_{\text{LLM}} : \mathcal{X}_{\text{LLM}} \longrightarrow \mathbf{\Omega}_{\text{LLM}}$$

Here, $\mathcal{X}_{\text{TGG}}$ ranges over hierarchical syntactic objects and their terminal yields, with $\mathbf{\Omega}_{\text{TGG}}$ structured as a discrete witness space of convergent multi-level representations or interface pairs $(\text{PF}, \text{LF})$ / $(\text{SM}, \text{CI})$ partitioned strictly into admissible derivations and excluded structural violations. By contrast, $\mathcal{X}_{\text{LLM}} = \Sigma^* \cdot \mathrm{eos}$ ranges over finite linear token sequences over a subword/lexical vocabulary $\Sigma$, with $\mathbf{\Omega}_{\text{LLM}}$ structured as a continuous conditional probability measure $P_\theta : \Sigma^* \cdot \mathrm{eos} \to (0, 1]$ induced by a parameterized nonlinear dynamical map $f_\theta$ over $\mathbb{R}^{n \times d}$.

This document formalizes the genealogical lineages of both systems, specifies their shared commitments and seven primary axes of formal divergence, defines the cross-grammar commutator $[\mathcal{G}_{\text{TGG}}, \mathcal{G}_{\text{LLM}}]$ over four rigorously specified classes of bidirectional boundary specimens (`GRAM-ARCH-007`), and states the meta-formal and mechanistic criteria governing explanatory adequacy.

---

## 1. Dual Genealogical Provenance & Prior Art

To situate the divergence without teleological framing (`GRAM-ARCH-002`), each tradition is anchored in its distinct historical lineage of formal primitives.

### 1.1 The Symbolic-Generative & Modular Neurolinguistic Lineage ($\mathcal{G}_{\text{TGG}}$)
* **Rationalist & Structuralist Precursors:** Plato (*Meno*, innate conceptual structure), René Descartes (rationalist epistemology), Wilhelm von Humboldt (*Über die Verschiedenheit des menschlichen Sprachbaues*, 1836: infinite use of finite means), Leonard Bloomfield (*Language*, 1933: immediate constituent analysis), and Zellig S. Harris (*Methods in Structural Linguistics*, 1951: formal distributional transformations).
* **Generative Syntax & Locality Theory:** Noam Chomsky (*Three Models for the Description of Language*, 1956; *Syntactic Structures*, 1957; *Aspects of the Theory of Syntax*, 1965; *Lectures on Government and Binding*, 1981; *Knowledge of Language*, 1986; *The Minimalist Program*, 1995), Noam Chomsky & George A. Miller (1963: mathematical psycholinguistics and competence–performance factorization), Victor H. Yngve (1960: depth hypothesis in sentence embedding), John Robert Ross (*Constraints on Variables in Syntax*, 1967: island constraints), Luigi Rizzi (*Relativized Minimality*, 1990; featural intervention, 2004), and Daniel Büring (*Binding Theory*, 2005).
* **Ellipsis & Logical Form Parallelism:** Ivan A. Sag (*Deletion and Logical Form*, 1976), Edwin Williams (*Discourse and Logical Form*, 1977), Robert Fiengo & Robert May (*Indices and Identity*, 1994), and Danny Fox (*Economy and Semantic Interpretation*, 2000).
* **Modular Neurolinguistics & Cytoarchitectonic Parcellation:** Paul Broca (1861: *le siège de la faculté du langage articulé*), Ludwig Lichtheim (1885), Korbinian Brodmann (1909: cytoarchitectonic cortical parcellation), Roman Jakobson & Nikolai Trubetzkoy (1930s; Jakobson 1941: distinctive phonological features and aphasic breakdown), Norman Geschwind (1970: classical connectionist anatomical map), Jerry A. Fodor (*The Modularity of Mind*, 1983), Yosef Grodzinsky (1986, 2000: trace-deletion and syntactic selectivity in Broca's aphasia), Katrin Amunts & Karl Zilles (1999, 2013: Jülich probabilistic cytoarchitectonic atlas and *BigBrain*), Angela D. Friederici et al. (2006), Andrea Santi & Yosef Grodzinsky (2007, 2010: dissociation of $\mathrm{MOVE}$ from binding and embedding in BA 44/45), Nima Mesgarani & Edward F. Chang (2014: direct ECoG decoding of distinctive phonetic features in human STG), Yosef Grodzinsky et al. (2020: logical negation localized to left anterior insula $\text{Id7}$; 2021: cross-linguistic meta-analysis of $\mathrm{MOVE}$ in BA 44/45), and Marco Riva, Edward F. Chang et al. (2022: awake intraoperative cortical stimulation selectively disrupting $\mathrm{MOVE}$).

### 1.2 The Quantitative, Connectionist, & Neural Sequence Lineage ($\mathcal{G}_{\text{LLM}}$)
* **Quantitative & Distributional Foundations:** Andrey A. Markov (1913: stochastic chains over *Eugene Onegin*), George K. Zipf (1935: rank-frequency power law), Claude E. Shannon (*A Mathematical Theory of Communication*, 1948: entropy and noisy-channel coding), George A. Miller (*Language and Communication*, 1951: early statistical next-word prediction prior to his shift to TGG), Ludwig Wittgenstein (*Philosophical Investigations*, 1953: use-theoretic semantics), and John Rupert Firth (1957: distributional hypothesis).
* **Cellular Neurobiology & Early Connectionism:** Santiago Ramón y Cajal & Camillo Golgi (1906: Neuron Doctrine), Warren S. McCulloch & Walter Pitts (1943: threshold logic calculus of nervous activity), Donald O. Hebb (1949: synaptic plasticity), Alan M. Turing (1950: imitation game), Frank Rosenblatt (1958: modifiable-weight perceptron and convergence), and Marvin Minsky & Seymour Papert (*Perceptrons*, 1969: linear inseparability of $\text{XOR}$ and limits of single-layer perceptrons).
* **Deep Learning, Statistical Corpora, & Sequence Transducers:** David E. Rumelhart, Geoffrey E. Hinton, & Ronald J. Williams (1986: error backpropagation via reverse-mode chain rule), Mitch Marcus, Beatrice Santorini, & Mary Ann Marcinkiewicz (1993: Penn Treebank), Sepp Hochreiter & Jürgen Schmidhuber (1997: Long Short-Term Memory gating), Alex Krizhevsky, Ilya Sutskever, & Geoffrey E. Hinton (2012: AlexNet deep CNN), Ashish Vaswani et al. (2017: multi-head self-attention Transformer), Jacob Devlin et al. (2018: BERT), Alec Radford et al. (2019: GPT-2), and Rich Sutton (2019: *The Bitter Lesson*—general compute-scaling methods over domain-specific symbolic structure).
* **Neural-Brain Alignment & Linguistic Probing Literature:** Thomas Serre, Aude Oliva, & Tomaso Poggio (2007: anatomically constrained feedforward ventral-stream vision model), Daniel L. Yamins & James J. DiCarlo (2016: goal-driven sensory cortex models), Alex Warstadt et al. (2020: BLiMP minimal pairs), Yair Lakretz et al. (2021: recursive nested agreement in RNNs), Martin Schrimpf, Evelina Fedorenko et al. (2021: predictive processing alignment in the language network), Ariel Goldstein, Uri Hasson et al. (2022, 2024: ECoG alignment of cortical signals with GPT-2 next-word embeddings), Steven T. Piantadosi (2023: claim that LLMs refute Chomskyan linguistics), Danny Fox & Roni Katzir (2024), Nur Lan, Emmanuel Chemla, & Roni Katzir (2024: poverty-of-the-stimulus failures of LLMs on multi-gap and island dependencies), Julie Kallini et al. (2024: *impossible language* perturbation tests), and Rosa Cao & Daniel Yamins (2024: mechanistic abstraction requirements for explanatory neural models).

---

## 2. Shared Foundational Commitments & Seven Axes of Formal Divergence

### 2.1 Shared Structural Commitments (Grodzinsky 2026, Ch. 5)
Despite formal incommensurability, $\mathcal{G}_{\text{TGG}}$ and $\mathcal{G}_{\text{LLM}}$ intersect on four meta-theoretical axioms that render cross-system comparison via $[\mathcal{G}_{\text{TGG}}, \mathcal{G}_{\text{LLM}}]$ well-defined:
* **Computationalism:** Both systems formalize linguistic capacity as an effective computational procedure acting on formal structures.
* **Representationalism:** Both reject behaviorist stimulus-response reduction (Skinner 1957; Quine), positing internal representational states (hierarchical phrase markers / feature matrices vs. layered continuous activation tensors $H^{(\ell)} \in \mathbb{R}^{n \times d}$).
* **Empirical Predictiveness:** Both induce falsifiable predictions over novel unseen inputs $w \in \Sigma^* \setminus \mathcal{D}_{\text{train}}$.
* **Biomarker Coupling:** Both map internal computational states or complexity metrics onto measurable behavioral or neurophysiological observables (acceptability judgments, reaction times, fMRI BOLD contrasts, ECoG potentials, intraoperative disruption profiles).

### 2.2 Axis 1: Primitive Combinatorial Apparatus & Carrier Topology
* **$\mathcal{G}_{\text{TGG}}$:** Operates over discrete, recursively constructed hierarchical objects (set-theoretic Bare Phrase Structure or four-level Take Two representations $\langle D, S, \text{PF}, \text{LF} \rangle$) generated from a finite lexicon $\mathrm{Lex}$ by binary structure-building $\mathrm{MERGE}(\alpha, \beta) = \{\alpha, \beta\}$, displacement $\mathrm{MOVE}$ (Internal Merge / copy-and-delete linking positions in a tree), and stationary structural relations ($\text{Agree}$ for $\phi$-features, Binding, and Ellipsis reconstruction). Distance is defined **structurally** via dominance and c-command ($\mathrm{c-comm}(\alpha, \beta)$), never by linear token index.
* **$\mathcal{G}_{\text{LLM}}$:** Operates over flat indexed token sequences $w = w_1 \cdots w_n \in \Sigma^n$ embedded via $E : \Sigma \to \mathbb{R}^d$ with positional encodings $p_i \in \mathbb{R}^d$. Dependencies are mediated by continuous pairwise dot-product attention matrices across $L$ layers and $H$ heads:
  $$\mathrm{Attn}_h^{(\ell)}(H) = \mathrm{softmax}\!\left(\frac{(H W_h^Q)(H W_h^K)^\top}{\sqrt{d_k}} + M\right)(H W_h^V)$$
  All linguistic relations (movement, agreement, coreference, lexical association) are collapsed into a single uniform continuous routing mechanism.
* **Consequence for $\mathbf{\Omega}_{\mathcal{G}}$:** $\mathbf{\Omega}_{\text{TGG}}$ consists of discrete, inspectable derivation trees and typed dependency chains; $\mathbf{\Omega}_{\text{LLM}}$ consists of continuous log-probabilities $\log P_\theta(w \cdot \mathrm{eos}) = \sum_{t=1}^{n+1} \log P_\theta(w_t \mid w_{<t})$ and token-level surprisal $S_\theta(w_t \mid w_{<t}) = -\log_2 P_\theta(w_t \mid w_{<t})$.

### 2.3 Axis 2: Constraint Regimes & Negative Space of Formedness
* **$\mathcal{G}_{\text{TGG}}$:** Explanatory adequacy (Chomsky 1965) is defined by **restricting the hypothesis space of possible grammars** $\mathfrak{G}_{\text{UG}}$ (analogous to Mendeleev's periodic table constraining chemically possible elements and predicting structural gaps). Endocentric projection constraints (X-bar theory / Labeling), locality barriers (Relativized Minimality), Binding Principles (A, B, C), and syntactic parallelism strictly partition $\mathcal{X}$ so that impossible rules (e.g., $V \to NP + VP$) and impossible dependencies are excluded on principled grounds.
* **$\mathcal{G}_{\text{LLM}}$:** Neural architectures are designed as unconstrained universal function approximators (Cybenko 1989; Hornik et al. 1989) guided by Sutton's scaling hypothesis. Bounds on $\mathcal{G}_{\text{LLM}}$ are hardware-, energy-, and optimization-imposed rather than structurally linguistic. Moreover, softmax output layers assign strictly positive probability $P_\theta(w \cdot \mathrm{eos}) > 0$ to every finite string $w \in \Sigma^*$.
* **Consequence for $\mathbf{\Omega}_{\mathcal{G}}$:** $\mathbf{\Omega}_{\text{TGG}}$ possesses an explicit, principled **negative space** ($\mathcal{X} \setminus L(\mathcal{G}_{\text{TGG}})$) with typed failure modes; $\mathbf{\Omega}_{\text{LLM}}$ possesses no structural exclusion boundary, distinguishing formed from unformed only via relative density ratios $\log \frac{P_\theta(w_+)}{P_\theta(w_-)}$.

### 2.4 Axis 3: Competence–Performance Factorization
* **$\mathcal{G}_{\text{TGG}}$:** Explicitly factorizes observed linguistic behavior $\mathcal{B}$ into an unbounded recursive knowledge state $\mathcal{G}$ (competence) and a resource-bounded real-time execution parser $\Pi_{\text{mem}}$ (performance), with $\mathcal{B} = \Pi_{\text{mem}}(\mathcal{G})$ (Chomsky & Miller 1963; Chomsky 1965). Idealization removes orthogonal performance noise (memory exhaustion, attention lapses, slips of the tongue; cf. Fromkin's speech-error corpus, Newton's frictionless air track, and the domain-general Weber–Fechner law).
* **$\mathcal{G}_{\text{LLM}}$:** Collapses knowledge and execution into a single operational estimator $P_\theta$ (explicitly defended as a rejection of the competence–performance distinction by Piantadosi 2023 and Hamilton & Huth 2020).
* **Consequence for $\mathbf{\Omega}_{\mathcal{G}}$:** Because $\mathcal{G}_{\text{LLM}}$ lacks an independent parser-resource constraint $\Pi_{\text{mem}}$, it exhibits **superhuman** performance on deeply center-embedded structures where human processing collapses (Section 3.1).

### 2.5 Axis 4: Runnability, Transparency, & Implementation Bias
* **$\mathcal{G}_{\text{TGG}}$:** High modularity and analytical transparency: every prediction or failure traces deductively to a specific axiom, rule, or filter. Historically low off-the-shelf engineering *runnability* over unrestricted raw text (e.g., ALPAC report 1966; Jelinek's statistical turn; Bender & Emerson 2021).
* **$\mathcal{G}_{\text{LLM}}$:** High runtime *runnability* across arbitrary text tasks (classification, generation, translation, coreference), coupled with extreme internal opacity across $10^8\text{--}10^{12}$ nonlinearly coupled parameters (Singh et al. 2024).
* **Consequence for $\mathbf{\Omega}_{\mathcal{G}}$:** Elevation of runnability as a scientific criterion introduces **Implementation Bias** (Grodzinsky 2026, Ch. 5): unexamined engineering degrees of freedom (subword tokenization, positional encoding schemes, post-hoc RLHF/fine-tuning, or single-pixel crop sensitivity in vision CNNs; Azulay & Weiss 2019; Shifman & Weiss 2024) confound the formal behavior of $\mathcal{M}_{\text{LLM}}$ without corresponding to any invariant of the target domain.

### 2.6 Axis 5: Initial State, Inductive Bias, & Sample Complexity
* **$\mathcal{G}_{\text{TGG}}$:** Models acquisition as a mapping $\mathcal{A} : \text{UG} \times \mathcal{D}_{\text{PLD}} \to \mathcal{G}_{\text{adult}}$ from a domain-specific initial state ($\text{UG}$) and lean, unannotated, largely positive-only primary linguistic data ($|\mathcal{D}_{\text{PLD}}| \approx 10^7$ words by early childhood; Gleitman et al. 2019) without systematic negative feedback (Poverty of the Stimulus).
* **$\mathcal{G}_{\text{LLM}}$:** Initializes parameters $\theta_0 \sim \mathcal{N}(0, \sigma^2 I)$ and optimizes cross-entropy loss $\mathcal{L}(\theta) = -\mathbb{E}_{w \sim \mathcal{D}}[\log P_\theta(w)]$ via backpropagation over corpora of $10^9\text{--}10^{13}$ tokens, frequently relying directly or indirectly on human-curated annotations (Penn Treebank POS/parse inventories, PropBank, supervised fine-tuning) and biologically unverified bidirectional error propagation (Lillicrap et al. 2020).
* **Consequence for $\mathbf{\Omega}_{\mathcal{G}}$:** Achieving high in-distribution next-token accuracy under superhuman sample complexity and indirect supervision does not falsify domain-specific inductive biases (Lan, Chemla, & Katzir 2024).

### 2.7 Axis 6: Evaluation Regimes & Adversarial Perturbations
* **$\mathcal{G}_{\text{TGG}}$:** Evaluates theories via targeted minimal-pair contrasts, grammaticality/acceptability judgments, truth-value/reference verification, and extreme structural boundary cases (islands, ellipsis parallelism, nested dependencies) designed to isolate specific formal laws.
* **$\mathcal{G}_{\text{LLM}}$:** Evaluates systems primarily via perplexity / next-token entropy reduction over naturalistic corpora, aggregate benchmark accuracy (GLUE, BLiMP, Winograd Schema Challenge), and surface imitation (Turing test). Unlike continuous perceptual domains (vision/audio) where norm-bounded adversarial perturbations $x + \delta$ ($\|\delta\|_p \le \epsilon$; Goodfellow et al. 2014) probe security, discrete sentence-level adversarial perturbations remain poorly formalized (closest approximations being controlled syntactic shuffles; Kallini et al. 2024).
* **Consequence for $\mathbf{\Omega}_{\mathcal{G}}$:** High aggregate benchmark scores mask systematic structural failures on low-frequency, high-constraint constructions—exemplified by the Winograd Schema Challenge (Levesque et al. 2012; Kocijan et al. 2023), where models exceeding $90\%$ accuracy on forced-choice disambiguation fail direct meta-linguistic ambiguity probes (Grodzinsky 2026, Ch. 6).

### 2.8 Axis 7: Neuroanatomical Granularity & Functional Mapping
* **$\mathcal{G}_{\text{TGG}}$:** Aligns discrete linguistic operations with microanatomically delineated cortical parcels in the Jülich cytoarchitectonic atlas (Amunts et al. 1999, 2013): superior temporal gyrus (STG) for distinctive phonetic feature encoding (Mesgarani et al. 2014), left Broca's region (BA 44/45, $\approx 3 \times 10^8$ neurons per area) selectively for syntactic $\mathrm{MOVE}$ across lesion, fMRI, and awake stimulation paradigms (Santi & Grodzinsky 2007, 2010; Grodzinsky et al. 2021; Riva et al. 2022), and left anterior insula ($\text{Id7}$) for logical negation / downward-entailing inference reversal (Grodzinsky et al. 2020).
* **$\mathcal{G}_{\text{LLM}}$:** Correlates continuous hidden-state embeddings of autoregressive models (e.g., GPT-2) with broad, low-resolution functional ROIs ("the language network"; Fedorenko et al. 2010; Blank, Kanwisher, & Fedorenko 2014; Schrimpf et al. 2021) or distributed ECoG electrode arrays during passive comprehension of structurally uniform naturalistic stories (Goldstein et al. 2022, 2024).
* **Consequence for $\mathbf{\Omega}_{\mathcal{G}}$:** Because naturalistic story stimuli predominantly contain simple active declarative SVO clauses and lack systematic contrasts for movement, islands, ellipsis, negation, and quantifier scope, global brain–LLM linear encoding correlations underdetermine the underlying modular computational code.

---

## 3. Formal Cross-Grammar Commutator & Constructive Boundary Specimens (`GRAM-ARCH-007`)

Define the **cross-grammar commutator** over a shared test space $\mathcal{X}$ with human adult competence/performance reference $\mathcal{H} = \langle \mathcal{H}_{\text{comp}}, \mathcal{H}_{\text{perf}} \rangle$:

$$[\mathcal{G}_{\text{TGG}}, \mathcal{G}_{\text{LLM}}](x) = \Big\langle \mathcal{M}_{\text{TGG}}(x),\; \mathcal{M}_{\text{LLM}}(x),\; \Delta_{\text{regime}}(x),\; \Delta_{\text{struct}}(x) \Big\rangle$$

Grodzinsky's empirical probes establish **bidirectional separation** under $[\mathcal{G}_{\text{TGG}}, \mathcal{G}_{\text{LLM}}]$: there exist specimens where $\mathcal{G}_{\text{LLM}}$ **over-performs** relative to $\mathcal{H}_{\text{perf}}$ (failing to model human resource boundaries) and specimens where $\mathcal{G}_{\text{LLM}}$ **overgenerates** or **under-tracks** relative to $\mathcal{H}_{\text{comp}}$ (violating negative structural constraints).

### 3.1 Specimen Class I: The Embedding Paradox (Center-Embedding vs. Right-Branching)
* **Prior Art:** Yngve (1960); Chomsky & Miller (1963); Miller & Isard (1964).
* **Formal Construction:** Let $R_{\text{rel}} : \text{NP} \to \text{Det}\; \text{N}\; \text{CP}$ with $\text{CP} \to \text{wh}\; [\text{S}\; \text{NP}\; \text{V}\; t_{\text{wh}}]$ be the recursive object-relative embedding rule. Iterating $R_{\text{rel}}$ $k$ times yields two structurally isomorphic families with identical lexical inventories and rule counts:
  1. **Center-embedded (subject-modifying) family** $w_{\text{center}}^{(k)}$:
     $$w_{\text{center}}^{(k)} = \text{NP}_0\; [\text{whom}\; \text{NP}_1\; [\text{whom}\; \dots [\text{whom}\; \text{NP}_k\; V_k]\; \dots V_2]\; V_1]\; V_0$$
     For $k = 6$, the dependency structure is nested cross-symmetrically: each $\text{NP}_i$ is the object of $V_{i+1}$ and subject of $V_i$, requiring stack depth $d_{\text{stack}}(w_{\text{center}}^{(k)}) = k + 1$ open filler-gap and subject-verb dependencies simultaneously.
  2. **Right-branching (object-modifying) family** $w_{\text{right}}^{(k)}$:
     $$w_{\text{right}}^{(k)} = \text{NP}_0\; V_0\; \text{NP}_1\; [\text{who}\; V_1\; \text{NP}_2\; [\text{who}\; \dots [\text{who}\; V_k\; \text{NP}_{k+1}]\dots]]$$
     Here, each clause discharges its subject-verb dependency immediately before opening the next relative clause, keeping stack depth bounded at $d_{\text{stack}}(w_{\text{right}}^{(k)}) = O(1)$.
* **Commutator Behavior:**
  * $\mathcal{M}_{\text{TGG}}$ assigns both $w_{\text{center}}^{(k)}$ and $w_{\text{right}}^{(k)}$ identical grammatical formedness in competence ($\mathcal{H}_{\text{comp}}$), while $\Pi_{\text{mem}}$ predicts comprehension collapse for $w_{\text{center}}^{(k)}$ at $k \ge 2$ and sustained comprehension for $w_{\text{right}}^{(k)}$ at arbitrary $k$.
  * $\mathcal{M}_{\text{LLM}}$ (ChatGPT-4o; Grodzinsky 2026, Ch. 5) resolves the predicate-argument bindings of $w_{\text{center}}^{(6)}$ cleanly, yielding a **superhuman execution divergence**: $\mathcal{M}_{\text{LLM}}(w_{\text{center}}^{(6)}) = \text{valid}$ while $\mathcal{H}_{\text{perf}}(w_{\text{center}}^{(6)}) = \text{collapse}$.

### 3.2 Specimen Class II: Relativized Minimality & Multi-Gap Dependencies
* **Prior Art:** Ross (1967); Rizzi (1990, 2004); Lan, Chemla, & Katzir (2024).
* **Formal Construction:**
  1. **Featural Relativized Minimality (RM):** In a syntactic configuration $[ \dots X \dots [ \dots Z \dots [ \dots Y \dots ] ] ]$ where $X$ c-commands $Z$ and $Z$ c-commands $Y$, a local $\mathrm{MOVE}$ relation $\langle X, Y \rangle$ is **blocked** iff $Z$ shares the morphosyntactic feature class $\mathcal{F}_{\text{type}}$ of the probe attracting $X$:
     $$\mathrm{Blocked}_{\text{RM}}(X, Y) \iff \exists Z \; \Big( \mathrm{c-comm}(X, Z) \land \mathrm{c-comm}(Z, Y) \land \mathrm{Type}_{\mathcal{F}}(Z) = \mathrm{Type}_{\mathcal{F}}(X) \Big)$$
     RM unifies two surface-distinct constructions under a single negative invariant:
     * *Wh-island ($\bar{A}$-intervention, $\mathcal{F}_{\text{type}} = [+Q]$):* $* [\text{How}_X\; \text{do you wonder}\; [\text{who}_Z\; \text{could solve this problem}\; \langle\text{how}\rangle_Y]]$.
     * *Head-movement constraint ($X^0$-intervention, $\mathcal{F}_{\text{type}} = [+V_{\text{aux}}]$):* $* [\text{Have}_X\; \text{they}\; \text{could}_Z\; \langle\text{have}\rangle_Y\; \text{left}]$ vs. grammatical $[\text{Could}_X\; \text{they}\; \langle\text{could}\rangle_Y\; \text{have}\; \text{left}]$.
  2. **Multi-Gap / Parasitic-Gap Surprisal Contrast (Lan, Chemla, & Katzir 2024):** Compare single-gap filler licensing against coupled subject-island + matrix-object gap licensing:
     $$w_{\text{1-gap}} = \text{\textit{I know who}}_i\text{\textit{ you talked with }} t_i \text{\textit{ yesterday.}}$$
     $$w_{\text{2-gap}} = \text{\textit{I know who}}_i\text{\textit{ [John's talking to }} e_i \text{\textit{] is going to annoy }} t_i \text{\textit{ soon.}}$$
     In $w_{\text{2-gap}}$, the obligatorily transitive verb *annoy* must license its object gap $t_i$ via the distant *wh*-filler *who*$_i$, predicting low surprisal for the post-gap temporal adverb *soon* ($S(w_{\text{adv}} \mid w_{\text{prefix}}) < S(w_{\text{NP}} \mid w_{\text{prefix}})$).
* **Commutator Behavior:**
  * $\mathcal{M}_{\text{TGG}}$ derives both the RM exclusions and the obligatory gap-licensing in $w_{\text{2-gap}}$ from unified hierarchical locality and $\theta$-discharge principles.
  * $\mathcal{M}_{\text{LLM}}$ assigns appropriate gap expectations on $w_{\text{1-gap}}$, but its conditional expectation for the post-gap continuation (*soon*) collapses on $w_{\text{2-gap}}$ and degrades sharply when expectations depend on RM/island constraints (Lan et al. 2024; Grodzinsky 2026, Ch. 6).

### 3.3 Specimen Class III: VP-Ellipsis & Strict/Sloppy Parallelism Constraints
* **Prior Art:** Sag (1976); Williams (1977); Fiengo & May (1994); Fox (2000); Grodzinsky, Deschamps, & Shapiro (2019).
* **Formal Construction:** Consider coordinate VP-ellipsis with a possessive pronoun inside the antecedent VP:
  $$w_{\text{ellip}} = [\text{S}_1\; \text{John}_1\; [\text{VP}_1\; \text{walked his}_1\; \text{dog}]],\; \text{and}\; [\text{S}_2\; \text{Bill}_2\; \text{did}\; \Delta_2,\; \text{too}],\; \text{and}\; [\text{S}_3\; \text{so did Mary}_3\; \Delta_3]$$
  Under LF parallelism (Sag 1976; Fox 2000), the antecedent $\text{VP}_1$ is abstracted into a single $\lambda$-predicate $\mathcal{P}_{\text{VP}}$ that must be copied uniformly across the elided sites $\Delta_2, \Delta_3$:
  1. **Sloppy (bound-variable) abstraction:** $\mathcal{P}_{\text{sloppy}} = \lambda x.\, \mathrm{walk}(x, \mathrm{dog}(x))$, yielding $\mathrm{walk}(j, \mathrm{dog}(j)) \land \mathrm{walk}(b, \mathrm{dog}(b)) \land \mathrm{walk}(m, \mathrm{dog}(m))$.
  2. **Strict (referential) abstraction:** $\mathcal{P}_{\text{strict}} = \lambda x.\, \mathrm{walk}(x, \mathrm{dog}(j))$, yielding $\mathrm{walk}(j, \mathrm{dog}(j)) \land \mathrm{walk}(b, \mathrm{dog}(j)) \land \mathrm{walk}(m, \mathrm{dog}(j))$.
  Let $\mathcal{A}_{\text{prag}} = \{j, b, m\}^2$ be the $9$ pragmatically conceivable assignments of $(\text{Bill's walked dog}, \text{Mary's walked dog})$ in a discourse where friends share dogs. Parallelism strictly restricts the admissible set to $|\mathcal{A}_{\text{TGG}}| = 2$ (specifically $\{(b, m), (j, j)\}$), **excluding all mixed assignments** such as $(j, m)$ (*Bill walked John's dog and Mary walked her own dog*).
* **Commutator Behavior:**
  * $\mathcal{M}_{\text{TGG}}$ enforces uniform $\lambda$-copying across $\Delta_2, \Delta_3$, predicting zero inter-speaker variability in rejecting $(j, m)$ (a constraint acquired by children under age three; Grodzinsky et al. 2019).
  * $\mathcal{M}_{\text{LLM}}$ (ChatGPT-4o; Grodzinsky 2026, Ch. 6) accepts the excluded mixed assignment $(j, m)$ on the basis of pragmatic/distributional plausibility, failing to enforce the negative syntactic parallelism boundary.

### 3.4 Specimen Class IV: Structural Ambiguity & One-Shot Structural Generalization
* **Prior Art:** Chomsky (1957); Bock (1986: syntactic priming); Tooley & Traxler (2010).
* **Formal Construction:** Consider left- vs. right-branching nominal compounds of the form $[\text{Det}\; \text{Adj}\; N_1\; N_2]$:
  $$T_L(w) = [\text{DP}\; \text{the}\; [\text{NP}\; [\text{NP}\; \text{first}\; N_1]\; N_2]], \qquad T_R(w) = [\text{DP}\; \text{the}\; [\text{NP}\; \text{first}\; [\text{NP}\; N_1\; N_2]]]$$
  Define two lexically disjoint, structurally isomorphic instances:
  $$w_1 = \text{\textit{The first police commissioner was a woman.}}, \qquad w_2 = \text{\textit{The first army commander was six foot tall.}}$$
  Both admit the exact ambiguity witness set $\mathrm{Der}_{\text{TGG}}(w_i) = \{T_L(w_i), T_R(w_i)\}$ with cardinality $|\mathrm{Der}_{\text{TGG}}(w_i)| = 2$. Furthermore, consider **neutral context padding**: extending an ambiguous matrix clause $w_{\text{amb}}$ (*Visiting relatives can be annoying*) with semantically non-disambiguating adjuncts $c_1, \dots, c_m$ preserves $|\mathrm{Der}_{\text{TGG}}(w_{\text{amb}} \cdot c_1 \cdots c_m)| = 2$ invariantly.
* **Commutator Behavior:**
  * $\mathcal{M}_{\text{TGG}}$ predicts structural priming across the lexical isomorphism $w_1 \mapsto w_2$ (identical phrase-structure derivation schema) and invariance of ambiguity cardinality under neutral context padding.
  * $\mathcal{M}_{\text{LLM}}$ (ChatGPT-4o; Grodzinsky 2026, Ch. 6 & Epilogue) exhibits two systematic failures: (a) under neutral context padding, ambiguity detection **degrades** as context length increases (inverting the standard entropy-reduction heuristic), and (b) after explicit interactive correction revealing $\{T_L(w_1), T_R(w_1)\}$, the model fails to generalize the structural ambiguity to the immediately subsequent isomorphic specimen $w_2$.

---

## 4. Meta-Formal & Mechanistic Adequacy Criteria

For `phosphene/grammatica`, comparing symbolic and neural models requires explicit meta-formal criteria that prevent conflating engineering performance with explanatory theory.

### 4.1 The $\text{GPT-}n$ Deductive Delta Criterion (Fox; Grodzinsky 2026, Ch. 6)
Let $\{\mathcal{M}_1, \mathcal{M}_2, \dots, \mathcal{M}_n\}$ be a sequence of iteratively scaled language models and let $x \in \mathcal{X}$ be a boundary specimen such that $\mathcal{M}_{n-1}$ fails on $x$ while $\mathcal{M}_n$ succeeds on $x$. Convergence on a finite test suite $B \subset \mathcal{X}$ is insufficient for scientific explanation. Explanatory adequacy requires an explicit formal specification of the architectural or constraint difference $\Delta(\mathcal{M}_{n-1}, \mathcal{M}_n)$ together with a deductive derivation:

$$\Delta(\mathcal{M}_{n-1}, \mathcal{M}_n) \;\vdash\; \Big( \mathcal{M}_n(x) \in \mathbf{\Omega}_{\text{target}} \;\land\; \mathcal{M}_{n-1}(x) \notin \mathbf{\Omega}_{\text{target}} \Big)$$

Where improved classification stems solely from unconstrained parameter or corpus scaling ($|\theta_n| \gg |\theta_{n-1}|$, $|\mathcal{D}_n| \gg |\mathcal{D}_{n-1}|$) without a principled structural invariant, the transition increases divergence from human resource-bounded competence (the *bulldozer* / superhuman-capacity failure).

### 4.2 Mechanistic Abstraction & Causal Homomorphism (Cao & Yamins 2024; Grodzinsky 2026, Ch. 7–8)
Let $\mathcal{N}_{\text{model}} = (V_M, E_M, \Phi_M)$ be a neural network model and $\mathcal{N}_{\text{brain}} = (V_B, E_B, \Phi_B)$ be a cytoarchitectonically parcellated cortical system (where $V_B$ ranges over microanatomically coherent parcels such as BA 44, BA 45, STG, and $\text{Id7}$, and $E_B$ ranges over white-matter tracts such as the arcuate fasciculus). Following Cao & Yamins (2024), $\mathcal{N}_{\text{model}}$ constitutes an **explanatory mechanistic model** of $\mathcal{N}_{\text{brain}}$ iff there exists a structure-preserving mapping $\psi : V_M \to V_B$ satisfying:
1. **Component Correspondence:** Model variables and modular sub-networks $v \in V_M$ map onto identifiable anatomical-functional units $\psi(v) \in V_B$ (mirroring ventral-stream vision models such as Serre, Oliva, & Poggio 2007 and Margalit et al. 2024).
2. **Causal Dependency Preservation:** Functional dependencies $(u, v) \in E_M$ correspond to directed causal pathways $(\psi(u), \psi(v)) \in E_B$ verifiable under interventional perturbation (focal stroke lesion, awake intraoperative direct electrical stimulation, or targeted BOLD modulation).

High linear encoding correlation $r(H_{\text{LLM}}, Y_{\text{ECoG/fMRI}})$ over structurally uniform narrative stimuli satisfies neither condition.

### 4.3 The Parcellate-and-Model Synthesis
Grodzinsky (2026, Ch. 7–8 & Epilogue) proposes a formal bridge between $\mathcal{G}_{\text{TGG}}$ and $\mathcal{G}_{\text{LLM}}$ that replaces monolithic, unconstrained sequence models with a **modular neuro-symbolic decomposition**:
1. **Functional Parcellation (Linguistic):** Decompose linguistic capacity into discrete, formally constrained operations ($\mathrm{MERGE}$, $\mathrm{MOVE}$, Binding, Ellipsis parallelism, distinctive phonetic feature extraction, logical negation).
2. **Microanatomical Parcellation (Neurobiological):** Map each isolated operation onto cytoarchitectonically defined cortical substrates via targeted minimal-pair localizers.
3. **Constrained Local Neural Modeling:** Construct small, domain-constrained local neural circuits implementing each parcellated operation and its causal interfaces, combining the structural constraints and interpretability of $\mathcal{G}_{\text{TGG}}$ with the mechanistic runnability of neural computation.