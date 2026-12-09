package de.phl.crashkurs.k23;

import java.util.List;
import java.util.Optional;

/**
 * Kapitel 23, Aufgabe 3: Auswertungen für eine ganze Route.
 * Die Liste kann Abschnitte aller Arten enthalten. Du rufst bei jedem Abschnitt nur minutes() auf;
 * welche Fassung dabei läuft, entscheidet das Objekt.
 */
public class Route {

    /**
     * Kapitel 23, Aufgabe 3: Gesamte Gehzeit einer Route.
     * Addiert die Minuten aller Abschnitte. Eine leere Liste ergibt 0.
     *
     * @param segments die Abschnitte der Route, in ihrer Reihenfolge
     * @return die Summe der Minuten aller Abschnitte
     */
    public static int totalMinutes(List<Segment> segments) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return 0;
    }

    /**
     * Kapitel 23, Aufgabe 3: Der Abschnitt mit der längsten Gehzeit.
     * Haben mehrere Abschnitte dieselbe längste Gehzeit, gilt der erste davon in der Liste.
     * Ist die Liste leer, ist das Ergebnis Optional.empty().
     *
     * @param segments die Abschnitte der Route, in ihrer Reihenfolge
     * @return der langsamste Abschnitt, oder ein leeres Optional bei leerer Liste
     */
    public static Optional<Segment> slowest(List<Segment> segments) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return Optional.empty();
    }
}
