package de.phl.crashkurs.k27;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Kapitel 27, Aufgabe 1: Season.homeWins")
class HomeWinsTest {

    @Test
    @DisplayName("Gemischte Saison: Heimsiege, Unentschieden und Auswärtssiege")
    void gemischt() {
        Season season = K27Pruefung.saison(
                new Match("Union", "Dynamo", 2, 1),
                new Match("Kickers", "Union", 0, 0),
                new Match("Dynamo", "Kickers", 1, 3),
                new Match("Kickers", "Dynamo", 4, 0),
                new Match("Union", "Kickers", 1, 1));
        assertEquals(2, season.homeWins(),
                "Union 2:1 Dynamo und Kickers 4:0 Dynamo sind Heimsiege. Unentschieden (0:0, 1:1) zählen nicht, ein Auswärtssieg (1:3) auch nicht. "
                        + "Die Bedingung im filter heißt: Das Heimteam hat mehr Tore als das Gastteam, also > und nicht >=.");
    }

    @Test
    @DisplayName("Nur Unentschieden: kein Heimsieg")
    void nurUnentschieden() {
        Season season = K27Pruefung.saison(
                new Match("Union", "Dynamo", 1, 1),
                new Match("Kickers", "Union", 0, 0),
                new Match("Dynamo", "Kickers", 2, 2));
        assertEquals(0, season.homeWins(),
                "Bei einem Unentschieden hat das Heimteam nicht mehr Tore als das Gastteam. Benutzt du >= statt >?");
    }

    @Test
    @DisplayName("Nur Heimsiege")
    void nurHeimsiege() {
        Season season = K27Pruefung.saison(
                new Match("Union", "Dynamo", 3, 0),
                new Match("Kickers", "Union", 2, 1),
                new Match("Dynamo", "Kickers", 1, 0));
        assertEquals(3, season.homeWins(), "Alle drei Spiele hat das Heimteam gewonnen.");
    }

    @Test
    @DisplayName("Leere Saison: 0")
    void leer() {
        assertEquals(0, K27Pruefung.saison().homeWins(),
                "In einer Saison ohne Spiele gibt es keinen Heimsieg. count() liefert dann von selbst 0.");
    }

    @Test
    @DisplayName("homeWins benutzt einen Stream")
    void stream() {
        K27Pruefung.benutztStream("homeWins");
    }
}
