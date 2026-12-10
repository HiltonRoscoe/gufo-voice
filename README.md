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
```
