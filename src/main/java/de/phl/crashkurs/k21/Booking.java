package de.phl.crashkurs.k21;

import java.util.Optional;

/**
 * Kapitel 21: eine Buchung für eine Person. Ein Sitzplatz ist reserviert oder nicht.
 * Am Anfang ist kein Platz reserviert. Ein Platz kommt nur über reserve dazu.
 * Aufgabe 2: der Startwert von seat, reserve, getSeat und seatText. Alles andere ist fertig und bleibt unverändert.
 */
public class Booking {

    private final String passenger;
    // TODO: Aufgabe 2: Gib seat als Startwert eine leere Hülle.
    private Optional<String> seat;

    public Booking(String passenger) {
        this.passenger = passenger;
    }

    public String getPassenger() {
        return passenger;
    }

    /** Ist ein Sitzplatz reserviert? */
    public boolean hasSeat() {
        return seat.isPresent();
    }

    /**
     * Kapitel 21, Aufgabe 2: reserviert einen Sitzplatz, zum Beispiel "Wagen 5, Platz 61".
     * Ein schon reservierter Platz wird dabei ersetzt.
     *
     * @param seat der Sitzplatz, nicht null
     * @throws IllegalArgumentException mit dem Text "Ohne Platz keine Reservierung", wenn seat null ist
     */
    public void reserve(String seat) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    /**
     * Kapitel 21, Aufgabe 2: der reservierte Sitzplatz.
     *
     * @return der Platz, zum Beispiel "Wagen 5, Platz 61"
     * @throws java.util.NoSuchElementException wenn kein Platz reserviert ist
     */
    public String getSeat() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return "";
    }

    /**
     * Kapitel 21, Aufgabe 2: der Platz als Text für die Fahrkarte.
     *
     * @return der reservierte Platz, ohne Reservierung "freie Platzwahl"
     */
    public String seatText() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return "";
    }
}
