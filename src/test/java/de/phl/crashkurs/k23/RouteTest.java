package de.phl.crashkurs.k23;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Prüft Route.totalMinutes und Route.slowest mit gemischten Listen aus FlatSegment, ClimbSegment und FerrySegment.
 */
@DisplayName("Kapitel 23, Aufgabe 3: Route.totalMinutes und Route.slowest")
class RouteTest {

    private static List<Segment> liste(Segment... abschnitte) {
        List<Segment> l = new ArrayList<>();
        for (Segment s : abschnitte) {
            l.add(s);
        }
        return l;
    }

    private static Segment langsamster(List<Segment> l, String fall) {
        Optional<Segment> o = Route.slowest(l);
        assertNotNull(o, fall + ": slowest darf nie null zurückgeben, sondern immer ein Optional.");
        assertTrue(o.isPresent(), fall + ": Die Liste ist nicht leer, also muss das Optional einen Abschnitt enthalten. "
                + "Optional.empty() gehört nur zur leeren Liste.");
        return o.get();
    }

    @Test
    @DisplayName("totalMinutes addiert die Minuten aller Abschnitte")
    void summe() {
        List<Segment> l = liste(new FlatSegment(2400), new ClimbSegment(1200, 150), new FerrySegment(20, 15), new FlatSegment(800));
        assertEquals(120, Route.totalMinutes(l), "Weg 2400 m (30 min), Anstieg (45 min), Fähre (35 min), Weg 800 m (10 min): zusammen 120 Minuten. "
                + "Ruf in der Schleife bei jedem Abschnitt minutes() auf und addiere.");
        assertEquals(35, Route.totalMinutes(liste(new FerrySegment(20, 15))), "Nur die Fähre: 35 Minuten.");
        assertEquals(0, Route.totalMinutes(liste()), "Eine leere Liste ergibt 0 Minuten.");
        assertEquals(4, l.size(), "totalMinutes darf die Liste nicht verändern.");
    }

    @Test
    @DisplayName("slowest findet den langsamsten Abschnitt, egal an welchem Platz")
    void langsamster() {
        Segment flat = new FlatSegment(2400), climb = new ClimbSegment(1200, 150), ferry = new FerrySegment(20, 15);
        assertSame(climb, langsamster(liste(flat, climb, ferry), "Weg (30), Anstieg (45), Fähre (35)"),
                "Weg (30), Anstieg (45), Fähre (35): Der Anstieg ist am langsamsten.");
        assertSame(climb, langsamster(liste(climb, flat, ferry), "Anstieg (45) vorn"),
                "Anstieg (45), Weg (30), Fähre (35): Der langsamste steht vorn. Vergleichst du auch den ersten Abschnitt?");
        Segment steep = new ClimbSegment(1600, 200);  // 20 + 40 = 60 Minuten
        assertSame(steep, langsamster(liste(flat, ferry, steep), "langer Anstieg (60) hinten"),
                "Weg (30), Fähre (35), Anstieg (60): Der langsamste steht hinten. Läuft deine Schleife bis zum letzten Abschnitt?");
    }

    @Test
    @DisplayName("Bei Gleichstand gilt der erste der Liste")
    void gleichstand() {
        Segment ferry = new FerrySegment(30, 15), climb = new ClimbSegment(1200, 150), flat = new FlatSegment(800);
        assertSame(ferry, langsamster(liste(ferry, climb, flat), "Fähre (45), Anstieg (45), Weg (10)"),
                "Fähre (45) und Anstieg (45) sind gleich langsam. Dann gilt der erste, die Fähre. Ersetz nur bei echt größerer Gehzeit: > statt >=.");
    }

    @Test
    @DisplayName("Ein Abschnitt mit 0 Minuten, dann die leere Liste")
    void nullUndLeer() {
        Segment kurz = new FlatSegment(50);  // 50 / 80 = 0 Minuten
        assertSame(kurz, langsamster(liste(kurz), "ein Weg von 50 m (0 Minuten)"),
                "Ein Weg von 50 m dauert 0 Minuten. Er ist trotzdem der langsamste Abschnitt seiner Liste. "
                        + "Starte nicht mit einem Höchstwert 0, sondern mit dem ersten Abschnitt der Liste.");
        Optional<Segment> leer = Route.slowest(liste());
        if (leer == null) {
            fail("Leere Liste: slowest darf nicht null zurückgeben, sondern Optional.empty().");
        }
        assertTrue(leer.isEmpty(), "Leere Liste: Das Ergebnis muss Optional.empty() sein.");
    }
}
