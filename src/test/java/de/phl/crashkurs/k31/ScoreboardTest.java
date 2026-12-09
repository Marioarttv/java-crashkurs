package de.phl.crashkurs.k31;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Kapitel 31, Aufgabe 4: Scoreboard.bestTimes und Scoreboard.teamsWithin")
class ScoreboardTest {

    /** Sechs Teams; Anker kam nicht heraus (Zeit abgelaufen), Delta hat nach 25 Minuten aufgegeben. Die Liste ist veränderlich. */
    private static Scoreboard tafel() {
        return new Scoreboard(new ArrayList<>(Arrays.asList(
                new TeamResult("Komet", 48, true),
                new TeamResult("Anker", 60, false),
                new TeamResult("Pixel", 35, true),
                new TeamResult("Delta", 25, false),
                new TeamResult("Orbit", 52, true),
                new TeamResult("Tango", 41, true))));
    }

    private static String alsText(Scoreboard s) {
        return s.getResults().toString();
    }

    @Test
    @DisplayName("bestTimes: nur Teams, die herausgekommen sind, die beste Zeit zuerst")
    void besteZeiten() {
        Scoreboard s = tafel();
        String vorher = alsText(s);
        assertEquals(List.of(35, 41, 48, 52), s.bestTimes(),
                "Herausgekommen sind Komet (48), Pixel (35), Orbit (52) und Tango (41), sortiert also 35, 41, 48, 52. "
                        + "Anker (60) und Delta (25) sind nicht herausgekommen und fallen mit filter weg. Danach map auf die Minuten, sorted, toList.");
        assertEquals(vorher, alsText(s), "bestTimes darf die Liste results nicht verändern. Ein Stream lässt seine Quelle unverändert.");
    }

    @Test
    @DisplayName("bestTimes: gleiche Zeiten stehen zweimal, eine leere Tafel gibt eine leere Liste")
    void gleicheZeiten() {
        Scoreboard s = new Scoreboard(new ArrayList<>(Arrays.asList(
                new TeamResult("Komet", 44, true), new TeamResult("Pixel", 39, true), new TeamResult("Orbit", 44, true))));
        assertEquals(List.of(39, 44, 44), s.bestTimes(), "Komet und Orbit brauchten beide 44 Minuten. Die 44 steht deshalb zweimal in der Liste.");
        assertEquals(List.of(), new Scoreboard(new ArrayList<>()).bestTimes(), "Ohne Ergebnisse gibt es keine Zeiten: eine leere Liste, nicht null.");
    }

    @Test
    @DisplayName("teamsWithin: herausgekommen und höchstens so viele Minuten")
    void schnellGenug() {
        Scoreboard s = tafel();
        String vorher = alsText(s);
        assertEquals(List.of("Komet", "Pixel", "Tango"), s.teamsWithin(48),
                "Höchstens 48 Minuten und herausgekommen: Komet (48), Pixel (35), Tango (41), in der Reihenfolge der Ergebnisse. "
                        + "„höchstens“ heißt <=, damit zählt Komet mit genau 48 Minuten mit. Delta (25) ist nicht herausgekommen: "
                        + "Beide Bedingungen gehören mit && in den filter.");
        assertEquals(List.of("Pixel"), s.teamsWithin(40), "Höchstens 40 Minuten und herausgekommen: nur Pixel (35).");
        assertEquals(vorher, alsText(s), "teamsWithin darf die Liste results nicht verändern.");
    }

    @Test
    @DisplayName("teamsWithin: kein Team schnell genug gibt eine leere Liste")
    void keinesSchnellGenug() {
        assertEquals(List.of(), tafel().teamsWithin(30), "Kein Team ist in höchstens 30 Minuten herausgekommen. Delta hat nach 25 Minuten aufgegeben, zählt also nicht.");
    }

    @Test
    @DisplayName("Beide Methoden benutzen einen Stream")
    void stream() {
        K31Pruefung.benutztStream("bestTimes");
        K31Pruefung.benutztStream("teamsWithin");
    }
}
