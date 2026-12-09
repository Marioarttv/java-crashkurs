package de.phl.crashkurs.k14;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Kapitel 14, Aufgabe 2: Distance.kilometers und fullKilometers")
class DistanceTest {

    private static final double TOLERANZ = 0.000001;

    @Test
    @DisplayName("13000 Schritte zu 75 cm sind 9.75 km")
    void beispiel() {
        assertEquals(9.75, Distance.kilometers(13000, 75), TOLERANZ, "13000 * 75 = 975000 Zentimeter, geteilt durch 100000 sind 9.75 Kilometer. "
                + "Kommt 9.0 heraus? Dann teilst du zwei ganze Zahlen (Ganzzahldivision). Teil durch 100000.0.");
    }

    @Test
    @DisplayName("Unter einem Kilometer: 1000 Schritte zu 75 cm sind 0.75 km, nicht 0")
    void unterEinemKilometer() {
        assertEquals(0.75, Distance.kilometers(1000, 75), TOLERANZ, "1000 * 75 = 75000 Zentimeter sind 0.75 Kilometer. "
                + "Kommt 0.0 heraus? Dann schneidet eine Ganzzahldivision die Nachkommastellen ab, bevor das Ergebnis double wird.");
        assertEquals(0.08, Distance.kilometers(100, 80), TOLERANZ, "100 * 80 = 8000 Zentimeter sind 0.08 Kilometer.");
    }

    @Test
    @DisplayName("Weitere Strecken mit Nachkommastellen")
    void weitere() {
        assertEquals(6.4, Distance.kilometers(8000, 80), TOLERANZ, "8000 * 80 = 640000 Zentimeter sind 6.4 Kilometer.");
        assertEquals(1.23375, Distance.kilometers(1645, 75), TOLERANZ, "1645 * 75 = 123375 Zentimeter sind 1.23375 Kilometer.");
        assertEquals(3.0, Distance.kilometers(4000, 75), TOLERANZ, "4000 * 75 = 300000 Zentimeter sind genau 3.0 Kilometer.");
        assertEquals(0.0, Distance.kilometers(0, 75), TOLERANZ, "Ohne Schritte ist die Strecke 0.0 Kilometer.");
    }

    @Test
    @DisplayName("Ganze Kilometer: 9.75 km sind 9, nicht 10")
    void ganzeAbgeschnitten() {
        assertEquals(9, Distance.fullKilometers(13000, 75), "9.75 Kilometer sind 9 ganze Kilometer. Kommt 10 heraus? Dann rundest du. "
                + "Ein Cast mit (int) schneidet die Nachkommastellen ab, ohne zu runden.");
        assertEquals(6, Distance.fullKilometers(8000, 80), "6.4 Kilometer sind 6 ganze Kilometer.");
        assertEquals(1, Distance.fullKilometers(2000, 75), "1.5 Kilometer sind 1 ganzer Kilometer, nicht 2.");
    }

    @Test
    @DisplayName("Ganze Kilometer: genau 3 km und unter einem Kilometer")
    void ganzeGrenzen() {
        assertEquals(3, Distance.fullKilometers(4000, 75), "Genau 3.0 Kilometer sind 3 ganze Kilometer.");
        assertEquals(0, Distance.fullKilometers(1000, 75), "0.75 Kilometer sind 0 ganze Kilometer.");
    }
}
