package de.phl.crashkurs.k29;

import java.util.List;
import java.util.Optional;

/**
 * Kapitel 29: die App, mit der Kundinnen und Kunden online einen Friseurtermin buchen.
 * Sie fragt den Kalender des Salons (Attribut calendar) und rechnet mit seinen Antworten weiter.
 * Konstruktor und status sind fertig (status ist die Methode aus dem Lauf). Aufgabe 1 ist book, Aufgabe 2 ist firstFree.
 */
public class BookingApp {

    private SalonCalendar calendar;

    public BookingApp(SalonCalendar calendar) {
        this.calendar = calendar;
    }

    public String status(String slot) {
        boolean free = calendar.isFree(slot);
        if (free) {
            return slot + " ist frei";
        }
        int left = calendar.countFree();
        return slot + " ist belegt, noch " + left + " frei";
    }

    /**
     * Kapitel 29, Aufgabe 1: Bucht eine Zeit, so wie es das Sequenzdiagramm „Termin buchen“ zeigt.
     * Zuerst fragt die App den Kalender mit isFree. Ist die Zeit frei, reserviert sie sie mit reserve
     * und gibt "Gebucht: " und die Zeit zurück. Sonst gibt sie "Belegt: " und die Zeit zurück und reserviert nichts.
     *
     * @param slot die Uhrzeit, zum Beispiel "09:00"
     * @return "Gebucht: 09:00" oder "Belegt: 09:00"
     */
    public String book(String slot) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return "";
    }

    /**
     * Kapitel 29, Aufgabe 2: Sucht die erste freie Zeit, so wie es das Sequenzdiagramm „Freie Zeit suchen, dann buchen“ zeigt.
     * Die App fragt den Kalender der Reihe nach mit isFree, bis eine Zeit frei ist. Danach fragt sie nicht weiter.
     * Sie reserviert nichts.
     *
     * @param slots die Zeiten, in der Reihenfolge, in der die Kundin sie am liebsten hätte
     * @return die erste freie Zeit, oder ein leeres Optional, wenn keine frei ist
     */
    public Optional<String> firstFree(List<String> slots) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
        return Optional.empty();
    }
}
