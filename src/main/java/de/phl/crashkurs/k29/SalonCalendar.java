package de.phl.crashkurs.k29;

import java.util.ArrayList;
import java.util.List;

/**
 * Kapitel 29: der Kalender des Friseursalons. Er kennt die freien Zeiten eines Tages
 * und zählt, wie oft jemand mit isFree nach einer Zeit gefragt hat.
 * Diese Datei ist fertig und bleibt unverändert.
 */
public class SalonCalendar {

    private List<String> freeSlots = new ArrayList<>();
    private int requests;

    public SalonCalendar(String[] free) {
        for (String slot : free) {
            freeSlots.add(slot);
        }
    }

    /**
     * Ist diese Zeit noch frei? Jeder Aufruf zählt als Anfrage.
     *
     * @param slot die Uhrzeit, zum Beispiel "10:00"
     * @return true, wenn die Zeit frei ist
     */
    public boolean isFree(String slot) {
        requests++;
        return freeSlots.contains(slot);
    }

    /**
     * Reserviert eine freie Zeit. Danach ist sie nicht mehr frei.
     *
     * @param slot die Uhrzeit
     * @throws IllegalStateException wenn die Zeit nicht frei ist
     */
    public void reserve(String slot) {
        if (!freeSlots.remove(slot)) {
            throw new IllegalStateException(slot + " ist nicht frei");
        }
    }

    public int countFree() {
        return freeSlots.size();
    }

    public int getRequests() {
        return requests;
    }
}
