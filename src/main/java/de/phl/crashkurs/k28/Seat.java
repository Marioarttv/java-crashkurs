package de.phl.crashkurs.k28;

/**
 * Kapitel 28: ein Platz in einer Reihe. Er hat eine Nummer und ist frei oder gebucht.
 * Im Klassendiagramm führt eine gestrichelte Linie mit leerem Dreieck von Seat zu Bookable (Realisierung).
 * Diese Datei ist fertig und bleibt unverändert.
 */
public class Seat implements Bookable {

    private int number;
    private boolean booked;

    public Seat(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean isBooked() {
        return booked;
    }

    @Override
    public void book() {
        if (booked) {
            throw new IllegalStateException("Platz " + number + " ist schon gebucht");
        }
        booked = true;
    }
}
