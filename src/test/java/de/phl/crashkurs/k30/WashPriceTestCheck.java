package de.phl.crashkurs.k30;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.platform.launcher.listeners.TestExecutionSummary;

/**
 * Prüftest des Kurses: startet DEINE Testklasse WashPriceTest mehrmals, jedes Mal mit einer anderen Fassung der Preise.
 * Deine Tests müssen mit der richtigen Fassung grün sein und jede absichtlich fehlerhafte Fassung erwischen: Mindestens ein
 * Test, der mit der richtigen Fassung grün ist, wird mit der fehlerhaften rot. Diese Datei bleibt unverändert.
 */
@DisplayName("Kapitel 30, Aufgaben 1 und 2: deine Tests in WashPriceTest")
class WashPriceTestCheck {

    private static final String KLASSE = "de.phl.crashkurs.k30.WashPriceTest";

    /** Hängt an jede Meldung den Hinweis, wie die Tests die Preise holen müssen, damit der Prüftest umschalten kann. */
    private static final String HOLEN = " Holst du die Preise in @BeforeEach mit Laundry.create(), nicht mit new und nicht in einem static-Attribut?";

    private static boolean erwischt(java.util.function.Supplier<WashPrice> fehlerhaft) {
        return K30Pruefung.erwischt(KLASSE, fehlerhaft, StandardDryer::new);
    }

    @Test
    @DisplayName("Aufgabe 1: mindestens ein Test, alle grün mit der richtigen Fassung")
    void richtigeFassungIstGruen() {
        TestExecutionSummary s = K30Pruefung.richtig(KLASSE);
        assertTrue(s.getTestsFoundCount() >= 1, "In WashPriceTest steht noch kein Test. Schreib eine Methode mit @Test darüber.");
        assertEquals(0, s.getTotalFailureCount(), "Mit der richtigen Fassung sind diese deiner Tests rot: " + K30Pruefung.roteTests(s)
                + ". Dann stimmt dort der Sollwert nicht. Lies die Beschreibung in WashPrice.java noch einmal. "
                + "Steht der Sollwert zuerst? Vergleichst du Arrays mit assertArrayEquals statt mit assertEquals?");
    }

    @Test
    @DisplayName("Aufgabe 1: findet den falschen Preis der mittleren Maschine")
    void findetMittlerePreis() {
        assertTrue(erwischt(BrokenMiddlePrice::new),
                "Eine Fassung mit falschem Preis für die mittlere Maschine besteht alle deine Tests. "
                        + "Tipp: Hast du aus jeder Äquivalenzklasse von cents einen Wert aus der Mitte getestet?" + HOLEN);
    }

    @Test
    @DisplayName("Aufgabe 1: findet den Fehler bei needsLargeMachine in der großen Stufe")
    void findetGrosseMaschine() {
        assertTrue(erwischt(BrokenLargeFlag::new),
                "Eine Fassung, bei der needsLargeMachine mitten in der großen Stufe false liefert, besteht alle deine Tests. "
                        + "Tipp: Teste needsLargeMachine mit assertTrue und assertFalse, mit einem Wert aus der Mitte jeder Klasse." + HOLEN);
    }

    @Test
    @DisplayName("Aufgabe 2: findet den Fehler an einer Grenze")
    void findetGrenzfehler() {
        assertTrue(erwischt(BrokenBoundaryPrice::new),
                "Eine Fassung, die genau an einer Grenze zwischen zwei Maschinen falsch rechnet, besteht alle deine Tests. "
                        + "Tipp: Teste bei jeder Grenze den letzten Wert der einen und den ersten Wert der nächsten Klasse." + HOLEN);
    }

    @Test
    @DisplayName("Aufgabe 2: findet die vertauschte Reihenfolge bei centsForLoads")
    void findetReihenfolge() {
        assertTrue(erwischt(BrokenOrderPrice::new),
                "Eine Fassung, die bei centsForLoads die Preise in falscher Reihenfolge liefert, besteht alle deine Tests. "
                        + "Tipp: Nimm mehrere Ladungen mit verschiedenen Preisen und vergleich das ganze Array mit assertArrayEquals." + HOLEN);
    }

    @Test
    @DisplayName("Aufgabe 2: findet den Absturz bei null Ladungen")
    void findetLeeresArray() {
        assertTrue(erwischt(BrokenEmptyPrice::new),
                "Eine Fassung, die bei einem leeren Array abstürzt, besteht alle deine Tests. Tipp: Denk an den Grenzfall ganz ohne Ladung." + HOLEN);
    }
}
