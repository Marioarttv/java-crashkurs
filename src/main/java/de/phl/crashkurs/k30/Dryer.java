package de.phl.crashkurs.k30;

/**
 * Kapitel 30: der Trockner im Waschsalon. Diese Datei ist fertig und bleibt unverändert.
 * Du testest dieses Interface. Das Objekt holst du immer mit {@link Laundry#dryer()}.
 *
 * <p>Der Trockner kostet 1 Euro für je 12 Minuten und rechnet minutengenau ab:
 * Der Preis ist die Zahl der Minuten geteilt durch 12. 20 Minuten kosten also 1,666… Euro, gerundet 1,67 Euro.
 * Diese Zahl geht nicht auf: Eine Kommazahl im Computer ist dann nur fast genau.</p>
 */
public interface Dryer {

    /**
     * Der Preis für eine Trocknerzeit.
     *
     * @param minutes die Zeit in Minuten, mindestens 1
     * @return der Preis in Euro als Kommazahl, genau minutes / 12.0
     * @throws IllegalArgumentException wenn {@code minutes} 0 oder kleiner ist
     */
    double euros(int minutes);
}
