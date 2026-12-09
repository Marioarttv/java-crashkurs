package de.phl.crashkurs.k14;

/**
 * Kapitel 14, Aufgabe 2: Die Fitnessuhr rechnet aus Schritten und Schrittlänge die Strecke aus.
 * Ein Kilometer hat 100000 Zentimeter. steps sind die Schritte eines Tages oder einer Woche (höchstens 200000).
 */
public class Distance {

    /**
     * Rechnet die Strecke in Kilometern aus, mit Nachkommastellen.
     * Beispiel: 13000 Schritte zu je 75 Zentimetern sind 9.75 Kilometer.
     *
     * @param steps die Zahl der Schritte
     * @param strideCm die Länge eines Schritts in Zentimetern
     * @return die Strecke in Kilometern, mit Nachkommastellen
     */
    public static double kilometers(int steps, int strideCm) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public static double kilometers" bleibt unverändert.
        return -1.0;
    }

    /**
     * Gibt nur die ganzen Kilometer zurück. Die Nachkommastellen fallen weg, es wird nicht gerundet.
     * Ruf dafür kilometers auf und schneide das Ergebnis mit einem Cast ab.
     * Beispiel: 9.75 Kilometer sind 9 ganze Kilometer.
     *
     * @param steps die Zahl der Schritte
     * @param strideCm die Länge eines Schritts in Zentimetern
     * @return die ganzen Kilometer
     */
    public static int fullKilometers(int steps, int strideCm) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public static int fullKilometers" bleibt unverändert.
        return -1;
    }
}
