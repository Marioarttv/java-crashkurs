package de.phl.crashkurs.k19;

/**
 * Kapitel 19: ein Aufzug in einem Wohnhaus.
 * Er fährt vom untersten Stockwerk lowest bis zum obersten Stockwerk highest. 0 ist das Erdgeschoss.
 * Klasseninvariante: floor liegt zwischen lowest und highest (beide zählen mit), und das Erdgeschoss 0 liegt ebenfalls dazwischen.
 * Aufgabe 1 ist goTo, Aufgabe 2 sind openDoors, closeDoors, isOpen und die Türprüfung in goTo,
 * Aufgabe 3 ist travelSeconds. Attribute, Konstruktor und getFloor sind fertig und bleiben unverändert.
 */
public class Elevator {

    private int lowest;
    private int highest;
    private int floor;
    private boolean open;

    /**
     * Baut einen Aufzug. Er steht im Erdgeschoss 0, und seine Tür ist zu.
     *
     * @param lowest  das unterste Stockwerk, höchstens 0
     * @param highest das oberste Stockwerk, mindestens 0
     * @throws IllegalArgumentException wenn das Erdgeschoss 0 nicht zwischen lowest und highest liegt
     */
    public Elevator(int lowest, int highest) {
        if (lowest > 0 || highest < 0) {
            throw new IllegalArgumentException("Das Erdgeschoss 0 muss zwischen lowest und highest liegen");
        }
        this.lowest = lowest;
        this.highest = highest;
        this.floor = 0;
        this.open = false;
    }

    /**
     * Gibt das Stockwerk zurück, in dem der Aufzug gerade steht.
     *
     * @return das aktuelle Stockwerk
     */
    public int getFloor() {
        return floor;
    }

    /**
     * Kapitel 19, Aufgaben 1 und 2: Fährt den Aufzug zum Stockwerk floor.
     * Vorbedingung: floor liegt zwischen lowest und highest (beide zählen mit), und die Tür ist zu.
     * Nachbedingung: Der Aufzug steht im Stockwerk floor.
     * Die Methode prüft zuerst das Argument floor, danach die Tür. Ist eine Vorbedingung verletzt, ändert sie nichts.
     *
     * @param floor das Zielstockwerk
     * @throws IllegalArgumentException wenn floor nicht zwischen lowest und highest liegt (Aufgabe 1)
     * @throws IllegalStateException    wenn die Tür offen ist (Aufgabe 2)
     */
    public void goTo(int floor) {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    /**
     * Kapitel 19, Aufgabe 2: Öffnet die Tür. Ist sie schon offen, bleibt sie offen.
     */
    public void openDoors() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    /**
     * Kapitel 19, Aufgabe 2: Schließt die Tür. Ist sie schon zu, bleibt sie zu.
     */
    public void closeDoors() {
        // TODO: Schreib deinen Code hier zwischen die geschweiften Klammern. Die Zeile darüber bleibt unverändert.
    }

    /**
     * Kapitel 19, Aufgabe 2: Fragt, ob die Tür offen ist.
     *
     * @return true, wenn die Tür offen ist
     */
    public boolean isOpen() {
        // TODO: Ersetz die Zeile mit return true durch deinen Code. Die Zeile mit dem Methodenkopf bleibt unverändert.
        return true;
    }

    // TODO: Kapitel 19, Aufgabe 3: Schreib hier direkt über travelSeconds einen Javadoc-Kommentar mit @param, @return und @throws.
    public int travelSeconds(int target) {
        // TODO: Ersetz die Zeile mit return -1 durch deinen Code. Die Zeile mit dem Methodenkopf bleibt unverändert.
        return -1;
    }
}
