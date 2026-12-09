package de.phl.crashkurs.k21;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Kapitel 21: eine gebuchte Zugverbindung mit Start, Ziel und den Halten unterwegs.
 * Nach dem Buchen soll sich eine Verbindung nie mehr ändern.
 * Aufgabe 1: Mach die Klasse unveränderlich. Die Methodenköpfe bleiben unverändert.
 */
public class Journey {

    // TODO: Aufgabe 1: Alle drei Attribute sollen sich nach dem Konstruktor nie mehr ändern.
    private String start;
    private String destination;
    private List<String> stops;

    public Journey(String start, String destination, List<String> stops) {
        this.start = start;
        this.destination = destination;
        // TODO: Aufgabe 1: Speichere eine eigene Kopie der Liste, nicht die Liste des Aufrufers.
        this.stops = stops;
    }

    public String getStart() {
        return start;
    }

    public String getDestination() {
        return destination;
    }

    /**
     * Kapitel 21, Aufgabe 1: die Halte unterwegs, in der Reihenfolge der Fahrt.
     * Wer die zurückgegebene Liste ändert, darf die Verbindung damit nicht ändern.
     */
    public List<String> getStops() {
        // TODO: Aufgabe 1: Gib eine Kopie der Liste zurück. Die Zeile darüber bleibt unverändert.
        return stops;
    }

    /** Die Zahl der Halte unterwegs (Start und Ziel zählen nicht mit). */
    public int stopCount() {
        return stops.size();
    }

    /** Der erste Halt unterwegs, oder eine leere Hülle, wenn der Zug ohne Halt durchfährt. */
    public Optional<String> firstStop() {
        if (stops.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(stops.get(0));
    }
}
