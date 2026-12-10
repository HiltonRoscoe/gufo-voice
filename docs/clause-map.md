# Voice Browser clause map

Namespace `https://hiltonroscoe.com/ns/gufo/voice#`, prefix `voice`.

This map is the reference decision. The same rows are in the comment of `ontology/foundational.ttl`, and they are fixed before any domain axiom. Every extractor leaf is one row of `ontology/clauses.ttl` and one row of `ontology/coverage.ttl`. Clause numbers are the extractor section ids. A shared anchor across two pinned editions is one leaf. Parents are not registry entries, except a parent whose opening states a requirement: that opening is a leaf.

## Editions in force

| Edition | Date | Where it is axiomatized |
| --- | --- | --- |
| VoiceXML 2.1 | 19 June 2007 | This namespace. Tracked edition. |
| VoiceXML 2.0 | 16 March 2004 | This namespace. The base that 2.1 incorporates. Not a second ontology. |
| SSML 1.0 | 7 September 2004 | `ontology/ssml.ttl`. The synthesis edition VoiceXML 2.1 cites. |
| SSML 1.1 | 7 September 2010 | `ontology/ssml.ttl`. Elements only 1.1 adds are disjoint with `voice:Ssml10Element`. |
| SRGS 1.0 | 16 March 2004 | `ontology/srgs.ttl`. |
| PLS 1.0 | 14 October 2008 | `ontology/pls.ttl`. |
| EMMA 1.0 | 10 February 2009 | `ontology/emma.ttl`. |
| RFC 4267 | November 2005 | `ontology/mediatypes.ttl`. The speech media types. |

The SSML Candidate Recommendation of 18 December 2003 and the SRGS Proposed Recommendation of 18 December 2003 are citations in `ontology/citations.ttl`. Their anchors repeat the Recommendations, so those drafts are not pinned and are not a second extract.

## Reference rows

| Cited work | Cited edition | Decision |
| --- | --- | --- |
| XML 1.0 | VoiceXML 2.1 cites February 2004. VoiceXML 2.0 cites 6 October 2000. | gUFO-XML models the Fifth Edition, 26 November 2008. T2. Not an import. Not a subclass. `ontology/alignment.ttl` uses `markup:alignsWith`. |
| Namespaces in XML | VoiceXML 2.1 cites the Second Edition, 16 August 2006, and also the undated latest version. VoiceXML 2.0 cites January 1999. | gUFO-XMLNS models the Third Edition, 8 December 2009. T2. Not an import. Not a subclass. |
| DOM Level 2 | November 2000. | gUFO-DOM models the DOM Standard Review Draft of 15 June 2020. T2. Not an import. No DOM class is declared here. |
| XML Base | June 2001, cited by VoiceXML 2.0. | gUFO-XML-Base models the Second Edition, 28 January 2009. Citation only. Not an import. Base URI is not re-axiomatized here. |
| ECMA-262 | December 1999. | Citation only. No ECMAScript class. `voice:ScriptElement` is the VoiceXML element. |
| SSML 1.0 CR | 18 December 2003. | Citation. The modeled module is the SSML 1.0 Recommendation. |
| SRGS 1.0 PR | 18 December 2003. | Citation. The modeled module is the SRGS 1.0 Recommendation. |
| RFC 2119, RFC 2388, RFC 2616, RFC 3023 | As cited by VoiceXML 2.1. | Citation only. No classes. |
| RFC 3987 | Informative in VoiceXML 2.1. | Citation only. No IRI class. |
| CCXML 1.0 | Named by the CCXML media type in RFC 4267. | Not a language module. The media type is an individual of `voice:SpeechMediaType`. |
| XDM, XPath functions, serialization, grove | Not incorporated. | Not imported. No classes. |

## Phases

| Phase | Module | What it owns |
| --- | --- | --- |
| P1 | `ontology/foundational.ttl` | Spine. Imports gUFO and markup. No domain class. No leaf. |
| P2 | `ontology/voicexml.ttl` | VoiceXML 2.1 and the VoiceXML 2.0 it incorporates. |
| P3 | `ontology/ssml.ttl` | SSML 1.0 and SSML 1.1. |
| P4 | `ontology/srgs.ttl` | SRGS 1.0. |
| P5 | `ontology/pls.ttl` | PLS 1.0. |
| P6 | `ontology/emma.ttl` | EMMA 1.0. |
| P7 | `ontology/mediatypes.ttl` | RFC 4267 media types. |

`ontology/alignment.ttl` and `ontology/suite-abox.ttl` are loaded with those modules. `ontology/citations.ttl` is not loaded by a reasoned gate.

## Encoded constructs

VoiceXML. `voice:VoiceXmlLanguage` is the rule-set. VoiceXML 2.0 and VoiceXML 2.1 are two individuals of that class. `voice:VoiceXmlDocument`, `voice:VoiceXmlElement`, and `voice:VoiceXmlAttribute` are the document, the element, and the attribute. Concrete elements (`voice:Form`, `voice:Menu`, `voice:Field`, and the rest of the element list in `ontology/voicexml.ttl`) are subkinds and instances of `voice:VoiceXmlElementType`. `voice:Dialog` generalizes form and menu. `voice:FormItem` is disjoint with dialog. `voice:Link` is the relator. `voice:LinkElement` is the element, and the two are disjoint. `voice:GrammarElement` indicates an `voice:SrgsGrammarDocument`. It is not that document. `voice:GrammarWeight` is the quality. `voice:FormInterpretation`, `voice:Session`, `voice:VoiceXmlEvent`, `voice:TransferAttempt`, and `voice:ConsultationTransfer` are events. `voice:Application` is the collection of documents. `voice:VoiceXmlProcessor` is the program. `voice:VoiceXmlConstraint` and `voice:VoiceXmlViolation` are the constraint and the situation.

SSML. `voice:SsmlLanguage`, `voice:SsmlDocument`, `voice:SsmlElement`, and `voice:Ssml10Element`. The 1.0 elements are subkinds of `voice:Ssml10Element`. `voice:LookupElement`, `voice:TokenElement`, `voice:WordElement`, and `voice:LangElement` exist only in 1.1 and are disjoint with `voice:Ssml10Element`. `voice:LexiconElement` is the SSML element that points at a lexicon. It is not the PLS root.

SRGS. `voice:SrgsLanguage`, `voice:SrgsGrammarDocument`, `voice:SrgsXmlDocument`, `voice:SrgsAbnfDocument`, and `voice:SrgsRule`. The XML form and the ABNF form are disjoint. Neither is a VoiceXML document.

PLS. `voice:PlsLanguage`, `voice:LexiconDocument`, and `voice:PlsElement`. The root `voice:PlsLexiconRoot` and the lexeme children specialize that kind. The root is disjoint with the SSML lexicon element. `voice:PlsPhoneme` is disjoint with the SSML phoneme element.

EMMA. `voice:EmmaLanguage`, `voice:EmmaDocument`, `voice:EmmaElement`, and `voice:Interpretation`. `voice:Confidence` is the quality, with `voice:hasConfidenceValue`.

Media types. `voice:SpeechMediaType`. The six types registered by RFC 4267 are individuals, including `application/ccxml+xml`.

## Extractor anchors

The clause number is the extractor id, including these anchors whose id is not the section title:

| Clause number | Section |
| --- | --- |
| `get_address` | VoiceXML 2.1 section 3, Referencing Scripts Dynamically. Encoded by `voice:ScriptElement`. |
| `play_quote` | VoiceXML 2.1 section 5.1, data fetching properties. Encoded by `voice:DataElement`. |
| `9-1-consultation-transfer` | VoiceXML 2.1 section 9.1. Encoded by `voice:ConsultationTransfer`. |
| `consultation_xfer` | The VoiceXML 2.0 DTD appendix. Recorded. It is not the consultation-transfer event. |

A recorded leaf names the expressivity limit in `ontology/coverage.ttl`: a processor procedure, a grammar listing, front matter, or an open token set. A requirement sentence is encoded by the class of that section, or recorded with a rationale written for that section.
