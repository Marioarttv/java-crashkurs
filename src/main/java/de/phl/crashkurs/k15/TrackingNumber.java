package de.phl.crashkurs.k15;

/**
 * Kapitel 15, Aufgabe 1: Das Jahr aus einer Sendungsnummer holen.
 * Eine Sendungsnummer hat drei Teile mit Bindestrich dazwischen: Kürzel, Jahr, laufende Nummer.
 * Beispiele: "PS-2026-004211" oder "LOCKER7-2025-88". Die Teile sind verschieden lang.
 */
public class TrackingNumber {

    /**
     * Gibt das Jahr aus der Sendungsnummer als Zahl zurück.
     * Zuerst prüft die Methode, ob code null oder leer ist. Dann wirft sie eine
     * IllegalArgumentException mit dem Text "Keine Sendungsnummer".
     *
     * @param code die Sendungsnummer, zum Beispiel "PS-2026-004211"
     * @return das Jahr, zum Beispiel 2026
     * @throws IllegalArgumentException wenn code null oder leer ist
     */
    public static int year(String code) {
        // TODO: Ersetz die Zeile darunter. Die Zeile mit "public static int year" bleibt unverändert.
        return -1;
    }
}
