package de.phl.crashkurs.k31;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.platform.launcher.listeners.TestExecutionSummary;

/**
 * Prüftest des Kurses: startet DEINE Testklasse HintTimerTest mehrmals, jedes Mal mit einer anderen Fassung des Takts.
 * Deine Tests müssen mit der richtigen Fassung grün sein und jede absichtlich fehlerhafte Fassung erwischen: Mindestens ein
 * Test, der mit der richtigen Fassung grün ist, wird mit der fehlerhaften rot. Diese Datei bleibt unverändert.
 */
@DisplayName("Kapitel 31, Aufgabe 5: deine Tests in HintTimerTest")
class HintTimerTestCheck {

    private static final String KLASSE = "de.phl.crashkurs.k31.HintTimerTest";

    /** Hängt an jede Meldung den Hinweis, wie die Tests den Takt holen müssen, damit der Prüftest umschalten kann. */
    private static final String HOLEN = " Holst du den Takt in @BeforeEach mit GameMaster.hintTimer(), nicht mit new und nicht in einem static-Attribut?";

    @Test
    @DisplayName("mindestens ein Test, alle grün mit der richtigen Fassung")
    void richtigeFassungIstGruen() {
        TestExecutionSummary s = K31Pruefung.richtig(KLASSE);
        assertTrue(s.getTestsFoundCount() >= 1, "In HintTimerTest steht noch kein Test. Schreib eine Methode mit @Test darüber.");
        assertEquals(0, s.getTotalFailureCount(), "Mit der richtigen Fassung sind diese deiner Tests rot: " + K31Pruefung.roteTests(s)
                + ". Dann stimmt dort der Sollwert nicht. Lies die Beschreibung in HintTimer.java noch einmal. Steht der Sollwert zuerst?");
    }

    @Test
    @DisplayName("findet den falschen Wert in einer Äquivalenzklasse")
    void findetMitte() {
        assertTrue(K31Pruefung.erwischt(KLASSE, BrokenMiddleTimer::new),
                "Eine Fassung, die in einer der fünf Stufen die falsche Zahl liefert, besteht alle deine Tests. "
                        + "Tipp: Hast du aus jeder Äquivalenzklasse einen Wert aus der Mitte getestet?" + HOLEN);
    }

    @Test
    @DisplayName("findet den Fehler an den Grenzen")
    void findetGrenze() {
        assertTrue(K31Pruefung.erwischt(KLASSE, BrokenBorderTimer::new),
                "Eine Fassung, die jeden Hinweis eine Minute zu spät gibt, besteht alle deine Tests. "
                        + "Tipp: Teste an einer Grenze den letzten Wert der einen und den ersten Wert der nächsten Stufe." + HOLEN);
    }

    @Test
    @DisplayName("findet die fehlende Exception")
    void findetException() {
        assertTrue(K31Pruefung.erwischt(KLASSE, BrokenNoExceptionTimer::new),
                "Eine Fassung, die bei ungültigen Minuten keine Exception wirft, besteht alle deine Tests. "
                        + "Tipp: Was soll laut Beschreibung bei -1 oder 61 Minuten passieren? Das prüfst du mit assertThrows." + HOLEN);
    }
}
