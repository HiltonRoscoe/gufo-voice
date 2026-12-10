package com.hiltonroscoe.gufo.voice;

import com.hiltonroscoe.gufo.harness.eventb.CamilleProject;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Camille text is the Event-B source. The test generates each Rodin save
 * and checks it against the coverage rows. A Rodin save is not committed.
 */
class EventBBehaviorTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final String VOCABULARY = "https://hiltonroscoe.com/ns/gufo/eventb-coverage#";
    private static final String VOICE = "https://hiltonroscoe.com/ns/gufo/voice#";
    private static final Pattern RATIONALE = Pattern.compile("ebcov:rationale \"([^\"]*)\"");
    private static final List<String> SAVES = List.of(
            ".buc", ".bum", ".bpr", ".bps", ".bpo", ".bcm", ".bcc");
    private static final List<String> DEVELOPMENTS = List.of(
            "fia-enter",
            "fia-enter-utterance",
            "fia-select",
            "fia-exit",
            "fia-collect",
            "fia-block",
            "fia-process-return",
            "fia-leave",
            "fia-reprompt",
            "fia-queue",
            "fia-queue-skip",
            "fia-grammar-modal",
            "fia-grammar-scoped",
            "session-begin",
            "session-end",
            "event-throw",
            "blind-disconnect",
            "blind-cancel",
            "consultation-bridge",
            "consultation-return",
            "consultation-busy",
            "consultation-network",
            "consultation-noanswer",
            "consultation-cancel",
            "consultation-unknown");

    @Test
    void reasonedModulesDoNotNameTheEventBVocabulary() throws Exception {
        for (Path dir : List.of(ROOT.resolve("ontology"), ROOT.resolve("cq"))) {
            try (Stream<Path> paths = Files.walk(dir)) {
                for (Path file : paths.filter(path -> path.toString().endsWith(".ttl")).toList()) {
                    String text = Files.readString(file, StandardCharsets.UTF_8);
                    assertFalse(text.contains(VOCABULARY), file.toString());
                    assertFalse(text.contains("eventb/"), file.toString());
                }
            }
        }
    }

    @Test
    void registriesDoNotImportTheClosure() throws Exception {
        try (Stream<Path> paths = Files.list(ROOT.resolve("eventb"))) {
            List<Path> registries = paths.filter(path -> path.toString().endsWith(".ttl")).toList();
            assertFalse(registries.isEmpty());
            for (Path file : registries) {
                String text = Files.readString(file, StandardCharsets.UTF_8);
                assertTrue(text.contains("owl:imports <" + VOCABULARY + ">"), file.toString());
                assertFalse(text.contains("owl:imports <" + VOICE), file.toString());
                Matcher rationales = RATIONALE.matcher(text);
                assertTrue(rationales.find(), file.toString());
                rationales.reset();
                while (rationales.find()) {
                    assertTrue(rationales.group(1).startsWith("event: "), file + " " + rationales.group(1));
                }
            }
        }
    }

    @Test
    void promptCounterFormulaIsRejected() throws Exception {
        var rejected = assertThrows(IllegalArgumentException.class,
                () -> EventBText.parseAssignment("counter \u2254 counter+1"));
        assertTrue(rejected.getMessage().contains("not Event-B text"), rejected.getMessage());
        String recorded = Files.readString(ROOT.resolve("eventb/refused-coverage.ttl"), StandardCharsets.UTF_8);
        assertTrue(recorded.contains("voice:EventB-prompt-counter a ebcov:EventBCoverage ;"));
        assertTrue(recorded.contains("ebcov:status \"recorded\" ;"));
        assertTrue(recorded.contains("counter \u2254 counter+1 is not Event-B text"));
        assertTrue(recorded.contains("does not replace that step with a Boolean"));
    }

    @Test
    void concreteMachinesKeepTheGluingInvariant() throws Exception {
        assertNoCommittedSave();
        Path eventb = ROOT.resolve("eventb");
        List<Path> developments;
        try (Stream<Path> paths = Files.list(eventb)) {
            developments = paths.filter(Files::isDirectory).sorted(Comparator.comparing(Path::getFileName)).toList();
        }
        assertEquals(DEVELOPMENTS.stream().sorted().toList(),
                developments.stream().map(path -> path.getFileName().toString()).toList());
        for (Path development : developments) {
            String name = development.getFileName().toString();
            Path project = CamilleProject.generate(development);
            String registry = Files.readString(eventb.resolve(name + "-coverage.ttl"), StandardCharsets.UTF_8);
            Set<String> ids = EventBText.check(project, registry, "voice:EventB-");
            assertTrue(ids.contains("voice:EventB-" + name + "-phase"), name);
            assertTrue(ids.contains("voice:EventB-" + name + "-glue"), name);
            assertEquals(5, ids.size(), name);
        }
    }

    private static void assertNoCommittedSave() throws Exception {
        try (Stream<Path> paths = Files.walk(ROOT.resolve("eventb"))) {
            for (Path path : paths.filter(Files::isRegularFile).toList()) {
                String file = path.getFileName().toString();
                for (String extension : SAVES) {
                    assertFalse(file.endsWith(extension), path.toString());
                }
            }
        }
    }
}
