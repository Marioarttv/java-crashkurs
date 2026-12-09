package de.phl.crashkurs.k20;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Kapitel 20, Aufgabe 1: Plant.getDays")
class PlantTest {

    private static void pruefe(Plant p, int tage) {
        assertEquals(tage, p.getDays(), p + ".getDays() muss " + tage + " liefern, die Zahl in Klammern hinter " + p
                + ". Speicherst du im Konstruktor den Parameter mit this.days = days; im Attribut, und gibt getDays() das Attribut zurück?");
    }

    @Test
    @DisplayName("TOMATO braucht 80 Tage, BASIL 30")
    void zweiWerte() {
        pruefe(Plant.TOMATO, 80);
        pruefe(Plant.BASIL, 30);
    }

    @Test
    @DisplayName("Jeder Wert liefert seine eigene Zahl")
    void alleWerte() {
        pruefe(Plant.RADISH, 25);
        pruefe(Plant.BASIL, 30);
        pruefe(Plant.LETTUCE, 45);
        pruefe(Plant.MINT, 60);
        pruefe(Plant.CARROT, 75);
        pruefe(Plant.TOMATO, 80);
        pruefe(Plant.PUMPKIN, 110);
    }

    @Test
    @DisplayName("values(): alle Pflanzen zusammen brauchen 425 Tage")
    void summeUeberValues() {
        int summe = 0;
        for (Plant p : Plant.values()) {
            summe = summe + p.getDays();
        }
        assertEquals(425, summe, "Über alle Werte aus Plant.values() zusammengezählt müssen es 25 + 30 + 45 + 60 + 75 + 80 + 110 = 425 Tage sein. "
                + "Liefert getDays() bei jedem Wert seine eigene Zahl?");
    }
}
