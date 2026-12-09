package de.phl.crashkurs.k30;

/**
 * Kapitel 30: die Preise im Waschsalon. Diese Datei ist fertig und bleibt unverändert.
 * Du testest dieses Interface, nicht eine bestimmte Klasse. Das Objekt holst du immer mit {@link Laundry#create()}.
 *
 * <p>Die Maschine hängt vom Gewicht der Wäsche ab:</p>
 * <ul>
 *   <li>1 bis 6 Kilo: kleine Maschine, 400 Cent</li>
 *   <li>7 bis 10 Kilo: mittlere Maschine, 600 Cent</li>
 *   <li>ab 11 Kilo: große Maschine, 900 Cent</li>
 * </ul>
 */
public interface WashPrice {

    /**
     * Der Preis für eine Ladung Wäsche.
     *
     * @param kilos das Gewicht der Ladung in Kilo, mindestens 1
     * @return der Preis in Cent: 400, 600 oder 900
     * @throws IllegalArgumentException wenn {@code kilos} 0 oder kleiner ist
     */
    int cents(int kilos);

    /**
     * Braucht die Ladung die große Maschine?
     *
     * @param kilos das Gewicht der Ladung in Kilo
     * @return true ab 11 Kilo, sonst false (auch bei 0 oder weniger Kilo)
     */
    boolean needsLargeMachine(int kilos);

    /**
     * Die Preise für mehrere Ladungen auf einmal.
     *
     * @param kilos das Gewicht jeder Ladung, jedes mindestens 1
     * @return ein neues Array gleicher Länge: an jeder Stelle der Preis der Ladung an derselben Stelle.
     *         Ein leeres Array ergibt ein leeres Array.
     * @throws IllegalArgumentException wenn eine Ladung 0 oder weniger Kilo hat
     */
    int[] centsForLoads(int[] kilos);
}
