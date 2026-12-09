package de.phl.crashkurs.k27;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 27, Aufgabe 3: Season.goalTotalsSorted und Season.everyMatchHasGoals")
class GoalStatsTest {

    private static Season saison() {
        return K27Pruefung.saison(
                new Match("Union", "Dynamo", 2, 1),
                new Match("Kickers", "Union", 0, 0),
                new Match("Dynamo", "Kickers", 4, 1),
                new Match("Union", "Kickers", 1, 1),
                new Match("Kickers", "Dynamo", 2, 1),
                new Match("Dynamo", "Union", 3, 3));
    }

    private static List<Integer> torzahlen(Season season) {
        List<Integer> zahlen = null;
        try {
            zahlen = season.goalTotalsSorted();
        } catch (ClassCastException e) {
            fail("goalTotalsSorted bricht mit einer ClassCastException ab. Steht sorted() vor map? Spiele lassen sich nicht sortieren, Zahlen schon. "
                    + "Mach zuerst mit map aus jedem Spiel seine Torzahl, dann sortier.");
        }
        assertNotNull(zahlen, "goalTotalsSorted muss eine Liste zurückgeben, nicht null. Am Ende des Streams steht .toList().");
        return zahlen;
    }

    @Test
    @DisplayName("Torzahlen der Spiele mit mindestens 3 Toren, aufsteigend, Doppelte bleiben")
    void torreich() {
        assertEquals(Arrays.asList(3, 3, 5, 6), torzahlen(saison()),
                "Torreich sind 2:1 (3 Tore), 4:1 (5), 2:1 (3) und 3:3 (6). Genau 3 Tore zählen schon (>= 3). "
                        + "Die 3 kommt zweimal vor und bleibt zweimal stehen. Sortiert heißt: die kleinste Zahl zuerst (sorted()).");
    }

    @Test
    @DisplayName("Kein torreiches Spiel und leere Saison: leere Liste")
    void keine() {
        Season wenig = K27Pruefung.saison(new Match("Union", "Dynamo", 1, 0), new Match("Kickers", "Union", 1, 1));
        assertEquals(Arrays.asList(), torzahlen(wenig), "1:0 und 1:1 haben weniger als 3 Tore. Dann ist die Liste leer.");
        assertEquals(Arrays.asList(), torzahlen(K27Pruefung.saison()), "Eine leere Saison ergibt eine leere Liste.");
    }

    @Test
    @DisplayName("Die Saison selbst bleibt unverändert")
    void quelleBleibt() {
        Season season = saison();
        List<String> vorher = K27Pruefung.alsText(season);
        torzahlen(season);
        assertEquals(vorher, K27Pruefung.alsText(season), "goalTotalsSorted darf die Liste matches nicht verändern oder umsortieren.");
    }

    @Test
    @DisplayName("everyMatchHasGoals: eine Saison mit 0:0 und eine ohne")
    void mitUndOhneNullNull() {
        assertFalse(saison().everyMatchHasGoals(),
                "Kickers 0:0 Union ist ein Spiel ohne Tor. Dann ist das Ergebnis false. Benutzt du allMatch und nicht anyMatch?");
        Season torreich = K27Pruefung.saison(new Match("Union", "Dynamo", 0, 2), new Match("Kickers", "Union", 1, 0), new Match("Dynamo", "Kickers", 3, 3));
        assertTrue(torreich.everyMatchHasGoals(),
                "0:2, 1:0 und 3:3: In jedem Spiel fiel mindestens ein Tor. Auch bei 0:2 trifft ein Team. Zählst du die Tore beider Teams (totalGoals)?");
    }

    @Test
    @DisplayName("everyMatchHasGoals: 0:0 als letztes Spiel und leere Saison")
    void randfaelle() {
        Season season = K27Pruefung.saison(new Match("Union", "Dynamo", 1, 2), new Match("Kickers", "Union", 2, 0), new Match("Dynamo", "Kickers", 0, 0));
        assertFalse(season.everyMatchHasGoals(), "Das letzte Spiel endete 0:0. Dann ist das Ergebnis false.");
        assertTrue(K27Pruefung.saison().everyMatchHasGoals(),
                "In einer leeren Saison gibt es kein Spiel ohne Tor. allMatch liefert dann von selbst true.");
    }

    @Test
    @DisplayName("Beide Methoden benutzen einen Stream")
    void stream() {
        K27Pruefung.benutztStream("goalTotalsSorted");
        K27Pruefung.benutztStream("everyMatchHasGoals");
    }
}
