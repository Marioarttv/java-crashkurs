package de.phl.crashkurs.k22;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Kapitel 22, Aufgabe 3: Device.equals und Device.hashCode")
class DeviceTest {

    /** Baut die Kennung erst beim Laufen zusammen. So ist jede Kennung ein eigenes String-Objekt, auch bei gleichem Inhalt. */
    private static String kennung(String buchstabe, int nummer) {
        return buchstabe + nummer;
    }

    @Test
    @DisplayName("Gleiche Kennung: equals liefert true")
    void gleicheKennung() {
        Device a = new Device(kennung("D", 1), "Küche", 1200);
        Device b = new Device(kennung("D", 1), "Küche", 1200);
        assertTrue(a.equals(b), "Zwei Geräte mit der Kennung D1 müssen gleich sein. Vergleichst du die Kennungen mit equals? "
                + "Mit == prüfst du nur, ob beide Marken auf dasselbe String-Objekt zeigen (Kapitel 14).");
        assertTrue(b.equals(a), "Auch umgekehrt: b.equals(a) muss true liefern.");
    }

    @Test
    @DisplayName("Nur die Kennung zählt, nicht Raum und Leistung")
    void nurKennung() {
        Device a = new Device(kennung("D", 2), "Küche", 1200);
        Device b = new Device(kennung("D", 2), "Bad", 40);
        assertTrue(a.equals(b), "Zwei Geräte mit derselben Kennung D2 sind gleich, auch wenn Raum und Leistung verschieden sind.");
    }

    @Test
    @DisplayName("Ein Gerät ist sich selbst gleich")
    void selbst() {
        Device a = new Device(kennung("D", 3), "Küche", 1200);
        assertTrue(a.equals(a), "a.equals(a) muss true liefern. Vergleichst du die Kennung dieses Geräts mit der Kennung von other?");
    }

    @Test
    @DisplayName("Andere Kennung: equals liefert false")
    void andereKennung() {
        Device a = new Device(kennung("D", 1), "Küche", 1200);
        Device b = new Device(kennung("D", 2), "Küche", 1200);
        assertFalse(a.equals(b), "D1 und D2 sind verschiedene Geräte. equals muss false liefern.");
    }

    @Test
    @DisplayName("equals(null) und ein Text liefern false")
    void keinGeraet() {
        Device a = new Device(kennung("D", 1), "Küche", 1200);
        assertFalse(a.equals(null), "a.equals(null) muss false liefern. Die vorgegebenen Zeilen mit instanceof erledigen das, lass sie stehen.");
        assertFalse(a.equals("D1"), "Ein Text ist kein Device. equals muss false liefern. Die vorgegebenen Zeilen mit instanceof erledigen das.");
    }

    @Test
    @DisplayName("Gleiche Kennung: hashCode liefert dieselbe Zahl")
    void hashCodeGleich() {
        Device a = new Device(kennung("D", 7), "Küche", 1200);
        Device b = new Device(kennung("D", 7), "Bad", 40);
        assertEquals(a.hashCode(), b.hashCode(), "Gleiche Geräte müssen dieselbe Zahl liefern. Bildest du die Zahl in hashCode aus der Kennung (id.hashCode())?");
        assertEquals(kennung("D", 7).hashCode(), a.hashCode(), "hashCode soll die Zahl aus der Kennung liefern: return id.hashCode();");
    }

    @Test
    @DisplayName("Ein HashSet nimmt ein Gerät mit gleicher Kennung kein zweites Mal auf")
    void menge() {
        Set<Device> devices = new HashSet<>();
        devices.add(new Device(kennung("D", 1), "Küche", 1200));
        devices.add(new Device(kennung("D", 2), "Küche", 2000));
        devices.add(new Device(kennung("D", 1), "Bad", 40));
        assertEquals(2, devices.size(), "In der Menge stehen D1, D2 und noch einmal D1. Gleiche Geräte zählen nur einmal, also muss size() 2 sein. "
                + "Ein HashSet braucht dafür beides: equals und hashCode.");
        assertTrue(devices.contains(new Device(kennung("D", 2), "Flur", 5)), "contains muss ein Gerät mit der Kennung D2 finden, auch wenn es ein anderes Objekt "
                + "mit anderem Raum ist. Das HashSet fragt zuerst hashCode, dann equals: Beide müssen nur die Kennung benutzen.");
    }

    @Test
    @DisplayName("Lampen mit gleicher Kennung sind gleich (equals wird geerbt)")
    void lampen() {
        Lamp a = new Lamp(kennung("L", 1), "Flur");
        Lamp b = new Lamp(kennung("L", 1), "Flur");
        assertTrue(a.equals(b), "Lamp erbt equals von Device. Zwei Lampen mit der Kennung L1 müssen deshalb gleich sein.");
        assertEquals(a.hashCode(), b.hashCode(), "Lamp erbt auch hashCode. Zwei Lampen mit der Kennung L1 müssen dieselbe Zahl liefern.");
    }

    @Test
    @DisplayName("Ein Device und eine Lamp mit gleicher Kennung sind gleich")
    void geraetUndLampe() {
        Device d = new Device(kennung("X", 9), "Flur", 12);
        Lamp l = new Lamp(kennung("X", 9), "Flur");
        assertTrue(d.equals(l), "Eine Lamp ist auch ein Device (instanceof Device ist wahr). Mit derselben Kennung X9 muss equals true liefern.");
        assertTrue(l.equals(d), "Auch umgekehrt: l.equals(d) muss true liefern.");
        assertEquals(d.hashCode(), l.hashCode(), "Gleiche Geräte müssen dieselbe Zahl liefern, auch wenn eines davon eine Lamp ist.");
    }
}
