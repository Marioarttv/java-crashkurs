package de.phl.crashkurs.k15;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 15, Aufgabe 1: TrackingNumber.year")
class TrackingNumberTest {

    private static int jahr(String code) {
        try {
            return TrackingNumber.year(code);
        } catch (RuntimeException e) {
            fail("year(\"" + code + "\") bricht ab mit " + e + ". Zerlegst du die Nummer mit split(\"-\") und nimmst den Teil mit der Nummer 1?");
            return 0;
        }
    }

    @Test
    @DisplayName("PS-2026-004211 liefert 2026")
    void beispiel() {
        assertEquals(2026, jahr("PS-2026-004211"), "Das Jahr steht zwischen den beiden Bindestrichen: 2026. Wandelst du den Teil mit Integer.parseInt in eine Zahl um?");
    }

    @Test
    @DisplayName("Andere Nummern mit verschieden langen Teilen")
    void andereLaengen() {
        assertEquals(2025, jahr("LOCKER7-2025-88"), "Bei \"LOCKER7-2025-88\" ist das Kürzel länger. Feste Stellen wie substring(3, 7) passen dann nicht mehr. Zerleg die Nummer an den Bindestrichen.");
        assertEquals(1999, jahr("P-1999-1"), "Bei \"P-1999-1\" ist das Kürzel nur ein Zeichen lang. Das Jahr ist 1999.");
        assertEquals(2030, jahr("XY-2030-000000077"), "Bei \"XY-2030-000000077\" ist die laufende Nummer lang. Das Jahr ist 2030.");
    }

    @Test
    @DisplayName("null: IllegalArgumentException mit dem richtigen Text")
    void nullCode() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> TrackingNumber.year(null),
                "year(null) muss eine IllegalArgumentException werfen. Kommt eine NullPointerException? "
                        + "Dann rufst du isEmpty() auf, bevor du null geprüft hast. Prüf code == null zuerst.");
        assertEquals("Keine Sendungsnummer", e.getMessage(), "Der Text der Exception stimmt noch nicht. Schreib ihn genau so wie in der Aufgabe.");
    }

    @Test
    @DisplayName("Leerer Text: IllegalArgumentException mit dem richtigen Text")
    void leer() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> TrackingNumber.year(""),
                "year(\"\") muss eine IllegalArgumentException werfen. Prüfst du auch mit isEmpty(), ob der Text leer ist?");
        assertEquals("Keine Sendungsnummer", e.getMessage(), "Der Text der Exception stimmt noch nicht. Schreib ihn genau so wie in der Aufgabe.");
    }
}
