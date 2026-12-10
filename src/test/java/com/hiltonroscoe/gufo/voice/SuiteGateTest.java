package com.hiltonroscoe.gufo.voice;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The reasoned Voice Browser modules, loaded together.
 * The spine stays free of domain classes. This gate is the global coverage check.
 * Citations are a separate module and are not loaded here.
 */
class SuiteGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/voice#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    private static final List<String> REASONED = List.of(
            "ontology/foundational.ttl",
            "ontology/voicexml.ttl",
            "ontology/ssml.ttl",
            "ontology/srgs.ttl",
            "ontology/pls.ttl",
            "ontology/emma.ttl",
            "ontology/mediatypes.ttl",
            "ontology/alignment.ttl",
            "ontology/foundational-abox.ttl",
            "ontology/suite-abox.ttl");

    private static final List<String> NOT_IMPORTED = List.of(
            "https://hiltonroscoe.com/ns/gufo/citation#",
            "https://hiltonroscoe.com/ns/gufo/xml#",
            "https://hiltonroscoe.com/ns/gufo/xmlns#",
            "https://hiltonroscoe.com/ns/gufo/dom#",
            "https://hiltonroscoe.com/ns/gufo/xmlbase#",
            "https://hiltonroscoe.com/ns/gufo/xdm#",
            "https://hiltonroscoe.com/ns/gufo/grove#",
            "https://hiltonroscoe.com/ns/gufo/xpath-functions#",
            "https://hiltonroscoe.com/ns/gufo/serialization#");

    @Test
    void suitePassesTheGlobalGate() throws Exception {
        var files = REASONED.stream().map(relative -> ROOT.resolve(relative)).toList();
        assertTrue(PublicationTransform.countSpecQuotes(NS + "specQuote", files) == 0);

        for (String relative : REASONED) {
            String text = Files.readString(ROOT.resolve(relative), StandardCharsets.UTF_8);
            for (String iri : NOT_IMPORTED) {
                assertFalse(text.contains("owl:imports <" + iri + ">"), relative + " imports " + iri);
                assertFalse(text.contains("rdfs:subClassOf <" + iri), relative + " subclasses " + iri);
            }
        }
        String alignment = Files.readString(ROOT.resolve("ontology/alignment.ttl"), StandardCharsets.UTF_8);
        assertTrue(alignment.contains("markup:alignsWith"));

        var cqs = CqCatalog.read(ROOT.resolve("cq/suite-cq.ttl"));
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        assertTrue(Files.isRegularFile(markup), "sibling ontology is required and was not found: " + markup);

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup)),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }
}
