# gUFO-Voice Browser Suite

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/voice#`. Turtle prefix `voice`.

The ontology is licensed under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). The pinned recommendation texts in `references/` stay under their publishers' document licenses.

## Editions

VoiceXML 2.1 (19 June 2007) is the tracked edition. VoiceXML 2.0 (16 March 2004) is the base it incorporates, axiomatized in the same namespace. SSML 1.0 (7 September 2004), SSML 1.1 (7 September 2010), SRGS 1.0 (16 March 2004), PLS 1.0 (14 October 2008), EMMA (10 February 2009), and RFC 4267 are the other members. The reference rows, including XML, Namespaces, and DOM, are in `docs/clause-map.md` and in the comment of `ontology/foundational.ttl`.

Elements that only SSML 1.1 adds are disjoint with `voice:Ssml10Element`. The SSML Candidate Recommendation of 18 December 2003 and the SRGS Proposed Recommendation of 18 December 2003 are citations. Their anchors repeat the Recommendations, so those drafts are not pinned.

This ontology does not import gUFO-XML, gUFO-XMLNS, gUFO-DOM, or the citation vocabulary from a reasoned module. Alignment is `markup:alignsWith` in `ontology/alignment.ttl`. Citations are `ontology/citations.ttl`.

## Gate

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`. The spine declares `cov:clauseNumber` and does not import the vocabulary.

`ci/upstream.lock` names each upstream by its default branch. Callers of `HiltonRoscoe/gufo-ci` use `@main`.

```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. A negative is an inconsistency probe or an asserted `owl:disjointWith`. The sibling checkout `../gufo-markup` supplies the markup import. `../gufo-citation` supplies the citation vocabulary for `CitationGateTest`.

## Event-B

Read with `skills/eventb-spec-reading/SKILL.md` against the pinned editions in `references/`. Camille text under `eventb/` is the behavioral source. The Rodin job translates it and discharges the proof obligations. A Rodin save is not committed. No reasoned module imports `https://hiltonroscoe.com/ns/gufo/eventb-coverage#`. The ontology text stays CC BY 4.0.

The closure document for `voice:FormInterpretation`, `voice:Session`, `voice:VoiceXmlEvent`, `voice:TransferAttempt`, and `voice:ConsultationTransfer` is `https://hiltonroscoe.com/ns/gufo/voice#voicexml`. That document imports the spine, which imports gUFO and markup. It does not import `https://hiltonroscoe.com/ns/gufo/voice#ssml`, `https://hiltonroscoe.com/ns/gufo/voice#srgs`, XML, or an ECMAScript ontology. Phase constants are machine state. A row for them has no subject.

Each concrete machine repeats the abstract guard and adds a flag. The gluing invariant is `phase=<after> ⇔ <flag>=TRUE`. A later after-state of the same event is its own abstract machine.

`eventb/fia-enter/` initializes a form that was not entered by a carried utterance and enables select. `eventb/fia-enter-utterance/` initializes a form entered by an utterance from another form and starts in process. `eventb/fia-select/` chooses an eligible item and enables collect. `eventb/fia-exit/` exits when select finds no eligible item. `eventb/fia-collect/` ends a non-block visit in process. `eventb/fia-block/` visits a block and returns to select. `eventb/fia-process-return/` returns to select when process does not transfer control. `eventb/fia-leave/` terminates when process executes a transfer of control. `eventb/fia-reprompt/` sets the prompt flag without terminating. `eventb/fia-queue/` queues prompts before the next collection. `eventb/fia-queue-skip/` skips that queue after a catch that omitted reprompt. `eventb/fia-grammar-modal/` listens only for the modal item's grammars. `eventb/fia-grammar-scoped/` also listens for form, document, and root grammars.

`eventb/session-begin/` begins a session when the user starts to interact. `eventb/session-end/` ends it when the user, a document, or the interpreter context requests the end. `eventb/event-throw/` throws an event so a catch may handle it. The throw element and the catch element are not that event. `eventb/blind-disconnect/` begins a blind transfer and disconnects the interpreter. `eventb/blind-cancel/` cancels that attempt when the caller barges in before the outgoing call. `eventb/consultation-bridge/` disconnects the interpreter once the callee answers. `eventb/consultation-return/` returns control when the connection cannot be established. `eventb/consultation-busy/`, `eventb/consultation-network/`, `eventb/consultation-noanswer/`, `eventb/consultation-cancel/`, and `eventb/consultation-unknown/` record the clause 9.1 form-item results busy, network busy, no answer, near-end disconnect, and unknown.

`eventb/refused-coverage.ttl` records the passages with no machine. An ECMAScript value, an SRGS grammar document, and an SSML prompt document are outside the VoiceXML closure. Document order of initialization, of the selected item, of catches, and of filled actions is a shape. A menu read as a form stays disjoint from `voice:Form`. The collect phase does not choose an utterance or an event. A blind transfer does not choose a connection status. The cause behind the unknown consultation token is not named. The prompt counter step is rejected: `counter ≔ counter+1` is not Event-B text, and the queue machine does not replace that step with a Boolean. SSML 1.2 has no closure document: no class declares that clause, text normalization does not choose a spoken form, and prosody and waveform production are processor-specific.

Definitions in the Turtle are original wording. `voice:specQuote` is declared and unused. `copyright-policy` in `ci/policy.properties` is `w3c` because the source editions are W3C recommendations. That policy is separate from the CC BY 4.0 ontology license.

```
references/                    pinned editions
ontology/foundational.ttl      Phase 1 spine. Imports gUFO and markup. No domain class
ontology/voicexml.ttl          VoiceXML 2.0 and 2.1
ontology/ssml.ttl              SSML 1.0 and 1.1
ontology/srgs.ttl              SRGS 1.0
ontology/pls.ttl               PLS 1.0
ontology/emma.ttl              EMMA 1.0
ontology/mediatypes.ttl        RFC 4267
ontology/alignment.ttl         markup:alignsWith, not subclass
ontology/citations.ttl         cited edition versus modeled edition
ontology/suite-abox.ttl        examples for the competency questions
ontology/clauses.ttl           leaf manifest
ontology/coverage.ttl          one coverage entry per leaf
ontology/extracted-manifest.txt
ontology/provisions.tsv
cq/                            competency-question catalogs
docs/clause-map.md
eventb/                        Camille refinements and coverage rows
```
