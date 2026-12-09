package de.phl.crashkurs.k30;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.platform.launcher.listeners.TestExecutionSummary;

/**
 * Prüftest des Kurses für Aufgabe 3: sucht DEINE Testklasse DryerTest über ihren Namen (damit das Projekt auch ohne sie
 * kompiliert) und startet sie mit der richtigen und mit absichtlich fehlerhaften Fassungen des Trockners.
 * Diese Datei bleibt unverändert.
 */
@DisplayName("Kapitel 30, Aufgabe 3: deine Testklasse DryerTest")
class DryerTestCheck {

    private static final String KLASSE = "de.phl.crashkurs.k30.DryerTest";
    private static final String DATEI_IM_PROJEKT = "src/test/java/de/phl/crashkurs/k30/DryerTest.java";
    private static final Path DATEI = datei();

    /**
     * Sucht DryerTest.java: zuerst vom Arbeitsordner aus (Gradle), sonst von dort aus, wo diese Klasse übersetzt liegt,
     * Ordner für Ordner nach oben (VS Code startet Tests nicht immer im Projektordner).
     */
    private static Path datei() {
        Path hier = Path.of(DATEI_IM_PROJEKT);
        if (Files.exists(hier.getParent())) {
            return hier;
        }
        try {
            Path p = Path.of(DryerTestCheck.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            while (p != null) {
                if (Files.exists(p.resolve(DATEI_IM_PROJEKT).getParent())) {
                    return p.resolve(DATEI_IM_PROJEKT);
                }
                p = p.getParent();
            }
        } catch (Exception e) {
            // dann bleibt es beim Pfad vom Arbeitsordner aus
        }
        return hier;
    }

    /**
     * Gibt es ein assertEquals mit drei Werten in den Klammern (Sollwert, Istwert, Toleranz)
     * oder mit vier (dazu eine Meldung als vierter Wert)?
     * Gezählt werden nur Kommas, die direkt in den Klammern von assertEquals stehen, nicht in inneren Klammern oder Texten.
     * Ein dritter Wert in Anführungszeichen ist eine Meldung, keine Toleranz.
     */
    static boolean hatToleranz(String text) {
        int start = 0;
        while (true) {
            int i = text.indexOf("assertEquals", start);
            if (i < 0) {
                return false;
            }
            start = i + 1;
            boolean wortanfang = i == 0 || !Character.isJavaIdentifierPart(text.charAt(i - 1));
            int k = i + "assertEquals".length();
            while (k < text.length() && Character.isWhitespace(text.charAt(k))) {
                k++;
            }
            if (!wortanfang || k >= text.length() || text.charAt(k) != '(') {
                continue;
            }
            int tiefe = 0;
            int kommas = 0;
            int zweitesKomma = -1;
            int letztesKomma = -1;
            boolean inText = false;
            for (int j = k; j < text.length(); j++) {
                char c = text.charAt(j);
                if (inText) {
                    if (c == '\\') {
                        j++;
                    } else if (c == '"') {
                        inText = false;
                    }
                    continue;
                }
                if (c == '"') {
                    inText = true;
                } else if (c == '(') {
                    tiefe++;
                } else if (c == ')') {
                    tiefe--;
                    if (tiefe == 0) {
                        if (kommas == 2 && !text.substring(letztesKomma, j).contains("\"")) {
                            return true;
                        }
                        if (kommas == 3 && !text.substring(zweitesKomma, letztesKomma).contains("\"")) {
                            return true;
                        }
                        break;
                    }
                } else if (c == ',' && tiefe == 1) {
                    kommas++;
                    if (kommas == 2) {
                        zweitesKomma = j;
                    }
                    letztesKomma = j;
                }
            }
        }
    }

    /** Bricht mit einem Hinweis ab, wenn es die Klasse DryerTest nicht gibt. */
    private static void gibtEs() {
        try {
            Class.forName(KLASSE);
        } catch (ClassNotFoundException e) {
            if (Files.exists(DATEI)) {
                fail("Die Datei DryerTest.java gibt es, aber ihre package-Zeile fehlt oder ist falsch. Die erste Zeile muss lauten: package de.phl.crashkurs.k30;");
            }
            fail("Die Klasse DryerTest gibt es noch nicht. Leg im Ordner src/test/java/de/phl/crashkurs/k30 die Datei DryerTest.java an: "
                    + "Rechtsklick auf den Ordner k30, New Java File, Class..., Name DryerTest.");
        }
    }

    private static boolean erwischt(java.util.function.Supplier<Dryer> fehlerhaft) {
        gibtEs();
        return K30Pruefung.erwischt(KLASSE, StandardWashPrice::new, fehlerhaft);
    }

    @Test
    @DisplayName("Aufgabe 3: DryerTest mit import static, @BeforeEach und Toleranz, alle Tests grün mit der richtigen Fassung")
    void richtigeFassungIstGruen() throws IOException {
        gibtEs();
        String text = Files.readString(DATEI, StandardCharsets.UTF_8).replaceAll("(?s)/\\*.*?\\*/", "").replaceAll("//[^\\n]*", "");
        assertTrue(text.matches("(?s).*\\bimport\\s+static\\s+org\\.junit\\.jupiter\\.api\\.Assertions\\.\\*\\s*;.*"),
                "In DryerTest.java fehlt die Zeile import static org.junit.jupiter.api.Assertions.*; Sie holt assertEquals, assertThrows und die anderen herein.");
        assertTrue(text.matches("(?s).*@BeforeEach\\b.*"),
                "In DryerTest.java fehlt eine Methode mit @BeforeEach, die vor jedem Test mit Laundry.dryer() einen frischen Trockner holt.");
        assertTrue(hatToleranz(text),
                "In DryerTest.java vergleicht noch kein assertEquals mit einer Toleranz. Ein Preis wie bei 20 Minuten geht nicht auf. "
                        + "Gib als dritten Wert die Toleranz mit: assertEquals(Sollwert, dryer.euros(…), 0.005);");
        TestExecutionSummary s = K30Pruefung.richtig(KLASSE);
        assertTrue(s.getTestsFoundCount() >= 1, "In DryerTest steht noch kein Test. Schreib eine Methode mit @Test darüber.");
        assertEquals(0, s.getTotalFailureCount(), "Mit der richtigen Fassung sind diese deiner Tests rot: " + K30Pruefung.roteTests(s)
                + ". Prüfst du Kommazahlen mit einer Toleranz, zum Beispiel assertEquals(1.67, dryer.euros(20), 0.005)?");
    }

    @Test
    @DisplayName("Aufgabe 3: findet den Trockner, der um wenige Cent falsch rechnet")
    void findetCentFehler() {
        assertTrue(erwischt(BrokenCentsDryer::new),
                "Eine Fassung, die um ein paar Cent falsch rechnet, besteht alle deine Tests. "
                        + "Tipp: Ist deine Toleranz kleiner als ein Cent, zum Beispiel 0.005? Nimm eine längere Zeit, nicht nur 1 Minute. "
                        + "Holst du den Trockner in @BeforeEach mit Laundry.dryer(), nicht mit new und nicht in einem static-Attribut?");
    }

    @Test
    @DisplayName("Aufgabe 3: findet die fehlende Exception bei 0 Minuten")
    void findetFehlendeException() {
        assertTrue(erwischt(BrokenZeroDryer::new),
                "Eine Fassung, die bei 0 Minuten keine Exception wirft, besteht alle deine Tests. Tipp: assertThrows mit einem Lambda. "
                        + "Holst du den Trockner in @BeforeEach mit Laundry.dryer()?");
    }
}
