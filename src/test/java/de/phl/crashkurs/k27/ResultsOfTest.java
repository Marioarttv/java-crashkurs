package de.phl.crashkurs.k27;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Kapitel 27, Aufgabe 2: Season.resultsOf")
class ResultsOfTest {

    private static Season saison() {
        return K27Pruefung.saison(
                new Match("Union", "Dynamo", 2, 1),
                new Match("Kickers", "Union", 1, 2),
                new Match("Dynamo", "Kickers", 3, 1),
                new Match("Union", "Kickers", 0, 3),
                new Match("Dynamo", "Union", 4, 1));
    }

    /** Baut den Namen erst beim Laufen zusammen. So fällt ein Vergleich mit == auf. */
    private static String name(String anfang, String rest) {
        return new StringBuilder(anfang).append(rest).toString();
    }

    private static List<String> ergebnis(Season season, String team) {
        List<String> zeilen = season.resultsOf(team);
        assertNotNull(zeilen, "resultsOf muss eine Liste zurückgeben, nicht null. Am Ende des Streams steht .toList().");
        return zeilen;
    }

    @Test
    @DisplayName("Union: zwei Heimspiele und zwei Auswärtsspiele, in der Reihenfolge der Saison")
    void union() {
        assertEquals(Arrays.asList("H 2:1", "A 2:1", "H 0:3", "A 1:4"), ergebnis(saison(), name("Uni", "on")),
                "Union spielt in Spiel 1, 2, 4 und 5. Bei einem Auswärtsspiel (A) stehen zuerst die Tore von Union, dann die des Gegners: "
                        + "Kickers 1:2 Union wird \"A 2:1\". Vergleichst du die Teamnamen mit equals (Kapitel 14)?");
    }

    @Test
    @DisplayName("Kickers: ein Heimspiel und zwei Auswärtsspiele")
    void kickers() {
        assertEquals(Arrays.asList("H 1:2", "A 1:3", "A 3:0"), ergebnis(saison(), name("Kick", "ers")),
                "Kickers 1:2 Union ist ein Heimspiel (\"H 1:2\"), Dynamo 3:1 Kickers ein Auswärtsspiel mit den eigenen Toren zuerst (\"A 1:3\").");
    }

    @Test
    @DisplayName("Dynamo: Auswärtsspiel zuerst, dann zwei Heimspiele")
    void dynamo() {
        assertEquals(Arrays.asList("A 1:2", "H 3:1", "H 4:1"), ergebnis(saison(), name("Dyn", "amo")),
                "Union 2:1 Dynamo ist für Dynamo ein Auswärtsspiel: \"A 1:2\".");
    }

    @Test
    @DisplayName("Ein Team, das nicht mitspielt: leere Liste")
    void nichtDabei() {
        assertEquals(Arrays.asList(), ergebnis(saison(), "Eintracht"),
                "Eintracht spielt in keinem Spiel mit. Das filter lässt dann nichts durch, und toList() liefert eine leere Liste.");
        assertEquals(Arrays.asList(), ergebnis(K27Pruefung.saison(), "Union"), "In einer leeren Saison gibt es keine Ergebnisse.");
    }

    @Test
    @DisplayName("Die Saison selbst bleibt unverändert")
    void quelleBleibt() {
        Season season = saison();
        List<String> vorher = K27Pruefung.alsText(season);
        ergebnis(season, "Union");
        assertEquals(vorher, K27Pruefung.alsText(season), "resultsOf darf die Liste matches nicht verändern. Ein Stream lässt seine Quelle unverändert.");
    }

    @Test
    @DisplayName("resultsOf benutzt einen Stream")
    void stream() {
        K27Pruefung.benutztStream("resultsOf");
    }
}
