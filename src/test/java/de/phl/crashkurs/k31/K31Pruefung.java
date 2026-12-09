package de.phl.crashkurs.k31;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;
import org.junit.platform.launcher.listeners.TestExecutionSummary;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClass;

/** Hilfen für die Tests von Kapitel 31. Diese Datei ist fertig und bleibt unverändert. */
final class K31Pruefung {

    private K31Pruefung() {
    }

    /** Startet die Testklasse (voller Name) mit der gegebenen Fassung des Takts und gibt die Zusammenfassung zurück. */
    static TestExecutionSummary starte(String testklasse, Supplier<HintTimer> takt) {
        Supplier<HintTimer> vorher = GameMaster.timerFactory;
        GameMaster.timerFactory = takt;
        try {
            LauncherDiscoveryRequest anfrage = LauncherDiscoveryRequestBuilder.request().selectors(selectClass(testklasse)).build();
            Launcher launcher = LauncherFactory.create();
            SummaryGeneratingListener zuhoerer = new SummaryGeneratingListener();
            launcher.execute(anfrage, zuhoerer);
            return zuhoerer.getSummary();
        } finally {
            GameMaster.timerFactory = vorher;
        }
    }

    /** Mit der richtigen Fassung. */
    static TestExecutionSummary richtig(String testklasse) {
        return starte(testklasse, StandardHintTimer::new);
    }

    /** Die Namen der roten Tests, durch Komma getrennt. */
    static String roteTests(TestExecutionSummary s) {
        return s.getFailures().stream().map(f -> f.getTestIdentifier().getDisplayName()).collect(Collectors.joining(", "));
    }

    private static Set<String> rot(TestExecutionSummary s) {
        return s.getFailures().stream().map(f -> f.getTestIdentifier().getUniqueId()).collect(Collectors.toSet());
    }

    /**
     * Erwischt die Testklasse die fehlerhafte Fassung? Es zählen nur Tests, die mit der richtigen Fassung grün sind:
     * Ein Test, der immer rot ist, erwischt nichts.
     */
    static boolean erwischt(String testklasse, Supplier<HintTimer> fehlerhaft) {
        Set<String> immerRot = rot(richtig(testklasse));
        Set<String> rotHier = rot(starte(testklasse, fehlerhaft));
        rotHier.removeAll(immerRot);
        return !rotHier.isEmpty();
    }

    /**
     * Prüft, dass der Rumpf der Methode in Scoreboard.java einen Stream benutzt (results.stream()).
     * Texte in Anführungszeichen und Kommentare zählen nicht.
     */
    static void benutztStream(String methode) {
        String text;
        try {
            text = Files.readString(Path.of("src/main/java/de/phl/crashkurs/k31/Scoreboard.java"), StandardCharsets.UTF_8);
        } catch (IOException e) {
            fail("Scoreboard.java lässt sich nicht lesen: " + e.getMessage());
            return;
        }
        text = text.replaceAll("\"(?:[^\"\\\\]|\\\\.)*\"", "\"\"").replaceAll("(?s)/\\*.*?\\*/", "").replaceAll("//[^\\n]*", "");
        int kopf = text.indexOf(" " + methode + "(");
        if (kopf < 0) {
            fail("In Scoreboard.java fehlt die Methode " + methode + ". Ihr Methodenkopf bleibt unverändert.");
        }
        int start = text.indexOf('{', kopf);
        int tiefe = 0;
        int ende = start;
        for (int i = start; i < text.length(); i++) {
            if (text.charAt(i) == '{') {
                tiefe++;
            } else if (text.charAt(i) == '}') {
                tiefe--;
                if (tiefe == 0) {
                    ende = i;
                    break;
                }
            }
        }
        String rumpf = text.substring(start, ende);
        assertTrue(rumpf.matches("(?s).*\\bresults\\s*\\.\\s*stream\\s*\\(\\s*\\).*"),
                "Löse " + methode + " mit einem Stream: Fang mit results.stream() an und häng die Stationen mit Punkt an (Kapitel 27). "
                        + "Eine Schleife rechnet zwar auch richtig, aber diese Aufgabe übt Streams.");
    }
}
