package de.phl.crashkurs.k22;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Kapitel 22, Aufgabe 1: Lamp.setBrightness")
class LampTest {

    @Test
    @DisplayName("Eine neue Lampe: Helligkeit 100, aus, verbraucht nichts")
    void neueLampe() {
        Lamp lamp = new Lamp("L1", "Flur");
        assertEquals(100, lamp.getBrightness(), "Eine neue Lampe beginnt mit der Helligkeit 100. Diese Zeilen sind vorgegeben, ändere sie nicht.");
        assertFalse(lamp.isOn(), "Eine neue Lampe ist aus.");
        assertEquals(0, lamp.wattHours(60), "Eine Lampe, die aus ist, verbraucht nichts.");
    }

    @Test
    @DisplayName("Auf 50 Prozent dimmen: Helligkeit 50")
    void helligkeit() {
        Lamp lamp = new Lamp("L1", "Flur");
        lamp.setBrightness(50);
        assertEquals(50, lamp.getBrightness(), "Nach setBrightness(50) muss getBrightness() 50 liefern. Setzt du das Attribut brightness?");
    }

    @Test
    @DisplayName("Dimmen schaltet eine Lampe ein, die aus war")
    void schaltetEin() {
        Lamp lamp = new Lamp("L1", "Flur");
        lamp.setBrightness(50);
        assertTrue(lamp.isOn(), "Die Lampe war aus. Nach setBrightness(50) muss sie an sein. Rufst du die geerbte Methode switchOn() auf, wenn isOn() falsch ist?");
    }

    @Test
    @DisplayName("50 Prozent: 6 Watt, also 6 Wattstunden in 60 Minuten")
    void leistungHalb() {
        Lamp lamp = new Lamp("L1", "Flur");
        lamp.switchOn();
        lamp.setBrightness(50);
        assertEquals(6, lamp.wattHours(60), "Bei 50 Prozent ist die Leistung 12 * 50 / 100 = 6 Watt, in 60 Minuten also 6 Wattstunden. "
                + "Setzt du das geerbte Attribut watts auf MAX_WATTS * percent / 100? Erst malnehmen, dann teilen.");
        assertEquals(3, lamp.wattHours(30), "Bei 6 Watt sind es in 30 Minuten 3 Wattstunden.");
    }

    @Test
    @DisplayName("25 und 75 Prozent: 3 und 9 Watt")
    void andereStufen() {
        Lamp lamp = new Lamp("L2", "Bad");
        lamp.setBrightness(25);
        assertEquals(3, lamp.wattHours(60), "Bei 25 Prozent ist die Leistung 12 * 25 / 100 = 3 Watt, in 60 Minuten also 3 Wattstunden.");
        lamp.setBrightness(75);
        assertEquals(9, lamp.wattHours(60), "Bei 75 Prozent ist die Leistung 12 * 75 / 100 = 9 Watt, in 60 Minuten also 9 Wattstunden.");
        assertEquals(75, lamp.getBrightness(), "Nach setBrightness(75) muss getBrightness() 75 liefern.");
    }

    @Test
    @DisplayName("100 Prozent: volle Leistung von 12 Watt")
    void voll() {
        Lamp lamp = new Lamp("L1", "Flur");
        lamp.setBrightness(100);
        assertTrue(lamp.isOn(), "Nach setBrightness(100) muss die Lampe an sein. 100 ist noch erlaubt.");
        assertEquals(12, lamp.wattHours(60), "Bei 100 Prozent ist die Leistung 12 Watt, in 60 Minuten also 12 Wattstunden.");
    }

    @Test
    @DisplayName("0 Prozent schaltet aus, Hochdimmen schaltet wieder ein")
    void ausUndWiederAn() {
        Lamp lamp = new Lamp("L1", "Flur");
        lamp.setBrightness(50);
        lamp.setBrightness(0);
        assertFalse(lamp.isOn(), "Nach setBrightness(0) muss die Lampe aus sein. Rufst du bei 0 die geerbte Methode switchOff() auf?");
        assertEquals(0, lamp.getBrightness(), "Nach setBrightness(0) muss getBrightness() 0 liefern. 0 ist noch erlaubt.");
        assertEquals(0, lamp.wattHours(60), "Eine Lampe, die aus ist, verbraucht nichts.");
        lamp.setBrightness(75);
        assertTrue(lamp.isOn(), "Die Lampe war bei 0 aus. Nach setBrightness(75) muss sie wieder an sein.");
        assertEquals(9, lamp.wattHours(60), "Bei 75 Prozent sind es 9 Watt, in 60 Minuten also 9 Wattstunden.");
    }

    @Test
    @DisplayName("Eine Lampe, die schon an ist, bleibt beim Dimmen an")
    void bleibtAn() {
        Lamp lamp = new Lamp("L1", "Flur");
        lamp.switchOn();
        lamp.setBrightness(25);
        assertTrue(lamp.isOn(), "Die Lampe war schon an. Nach setBrightness(25) muss sie an bleiben.");
        assertEquals(3, lamp.wattHours(60), "Bei 25 Prozent sind es 3 Watt, in 60 Minuten also 3 Wattstunden.");
    }

    @Test
    @DisplayName("101 Prozent: IllegalArgumentException mit dem richtigen Text, nichts ändert sich")
    void zuHoch() {
        Lamp lamp = new Lamp("L1", "Flur");
        lamp.setBrightness(50);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> lamp.setBrightness(101),
                "setBrightness(101) muss eine IllegalArgumentException werfen. Prüfst du ganz am Anfang, ob percent größer als 100 ist?");
        assertEquals("Erlaubt sind 0 bis 100 Prozent", e.getMessage(), "Der Text der Exception stimmt noch nicht. Schreib ihn genau so wie in der Aufgabe.");
        assertEquals(50, lamp.getBrightness(), "Nach der Exception muss die Helligkeit 50 bleiben. Prüf zuerst und ändere erst danach etwas.");
        assertEquals(6, lamp.wattHours(60), "Nach der Exception muss der Verbrauch bleiben, wie er war (6 Wattstunden in 60 Minuten). Prüf zuerst und ändere erst danach etwas.");
        assertTrue(lamp.isOn(), "Nach der Exception muss die Lampe an bleiben.");
    }

    @Test
    @DisplayName("-1 Prozent: IllegalArgumentException, nichts ändert sich")
    void zuNiedrig() {
        Lamp lamp = new Lamp("L1", "Flur");
        lamp.setBrightness(75);
        assertThrows(IllegalArgumentException.class, () -> lamp.setBrightness(-1),
                "setBrightness(-1) muss eine IllegalArgumentException werfen. Prüfst du auch, ob percent kleiner als 0 ist?");
        assertEquals(75, lamp.getBrightness(), "Nach der Exception muss die Helligkeit 75 bleiben.");
        assertTrue(lamp.isOn(), "Nach der Exception muss die Lampe an bleiben. Prüf zuerst und schalte erst danach.");
        assertEquals(9, lamp.wattHours(60), "Nach der Exception muss der Verbrauch bleiben, wie er war (9 Wattstunden in 60 Minuten).");
    }
}
