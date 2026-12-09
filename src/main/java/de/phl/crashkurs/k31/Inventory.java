package de.phl.crashkurs.k31;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Kapitel 31, Aufgabe 2: das Inventar des Teams. Es merkt sich, in welchem Raum jeder Gegenstand gefunden wurde.
 * Das Attribut places und die Methode found sind fertig und bleiben unverändert.
 */
public class Inventory {

    /** Schlüssel: der Gegenstand, zum Beispiel "Lupe". Wert: der Raum, in dem er lag, zum Beispiel "Labor". */
    private final Map<String, String> places = new HashMap<>();

    /**
     * Trägt einen gefundenen Gegenstand ein. Jeder Gegenstand liegt in genau einem Raum.
     *
     * @param item der Gegenstand
     * @param room der Raum, in dem er lag
     */
    public void found(String item, String room) {
        places.put(item, room);
    }

    /**
     * Kapitel 31, Aufgabe 2: In welchem Raum wurde der Gegenstand gefunden?
     *
     * @param item der Gegenstand, nach dem gesucht wird
     * @return eine Hülle mit dem Raum; eine leere Hülle, wenn der Gegenstand nicht im Inventar steht (nie null)
     */
    public Optional<String> roomOf(String item) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public Optional<String> roomOf" bleibt unverändert.
        return null;
    }

    /**
     * Kapitel 31, Aufgabe 2: Wie viele Gegenstände wurden in diesem Raum gefunden?
     *
     * @param room der Raum, zum Beispiel "Labor"
     * @return die Zahl der Gegenstände aus diesem Raum, 0 bei einem Raum ohne Fund
     */
    public int countIn(String room) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public int countIn" bleibt unverändert.
        return -1;
    }
}
