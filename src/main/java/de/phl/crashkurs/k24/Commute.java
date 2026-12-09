package de.phl.crashkurs.k24;

/**
 * Kapitel 24: der Weg zu einem Termin. Die Fahrzeit ergibt sich aus Strecke und Tempo.
 * Aufgabe 1: Ergänze im Klassenkopf implements Plannable und schreib die Methode minutes().
 */
public class Commute {

    public static final int BUFFER = 10;

    private int kilometers;
    private int kmPerHour;

    public Commute(int kilometers, int kmPerHour) {
        this.kilometers = kilometers;
        this.kmPerHour = kmPerHour;
    }

    /**
     * Fahrzeit in ganzen Minuten (abgeschnitten).
     *
     * @return Strecke mal 60 geteilt durch Tempo
     */
    public int travelMinutes() {
        return kilometers * 60 / kmPerHour;
    }

    // TODO: Kapitel 24, Aufgabe 1: Schreib hier die Methode minutes() aus dem Interface Plannable:
    // Fahrzeit (travelMinutes()) plus der Puffer BUFFER.
}
