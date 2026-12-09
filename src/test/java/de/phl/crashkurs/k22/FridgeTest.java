package de.phl.crashkurs.k22;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Prüft die Klasse Fridge, die du selbst anlegst. Der Test sucht die Klasse über ihren Namen,
 * damit das Projekt auch ohne sie kompiliert. Danach ruft er ihre Methoden an einer Variable vom Typ Device auf.
 */
@DisplayName("Kapitel 22, Aufgabe 2: neue Klasse Fridge")
class FridgeTest {

    private static final String NAME = "de.phl.crashkurs.k22.Fridge";
    private static final Path DATEI = Path.of("src/main/java/de/phl/crashkurs/k22/Fridge.java");

    private static Class<?> klasse() {
        try {
            return Class.forName(NAME);
        } catch (ClassNotFoundException e) {
            if (Files.exists(DATEI)) {
                return fail("Die Datei Fridge.java gibt es, aber ihre package-Zeile fehlt oder ist falsch. Die erste Zeile muss lauten: package de.phl.crashkurs.k22;");
            }
            return fail("Die Klasse Fridge gibt es noch nicht. Leg im Ordner src/main/java/de/phl/crashkurs/k22 die Datei Fridge.java an: "
                    + "Rechtsklick auf den Ordner k22, New Java File, Class..., Name Fridge.");
        }
    }

    private static Device neu(String id, String room) {
        Class<?> c = klasse();
        if (c.getSuperclass() != Device.class) {
            fail("Fridge muss von Device erben. Der Klassenkopf heißt: public class Fridge extends Device {");
        }
        Constructor<?> k;
        try {
            k = c.getConstructor(String.class, String.class);
        } catch (NoSuchMethodException e) {
            return fail("Fridge braucht einen öffentlichen Konstruktor mit zwei Parametern vom Typ String: public Fridge(String id, String room)");
        }
        try {
            return (Device) k.newInstance(id, room);
        } catch (InvocationTargetException e) {
            return fail("Der Konstruktor von Fridge bricht mit einer Exception ab: " + e.getCause());
        } catch (ReflectiveOperationException e) {
            return fail("Fridge lässt sich nicht bauen: " + e);
        }
    }

    @Test
    @DisplayName("Fridge gibt es, sie erbt von Device und ist keine abstrakte Klasse")
    void erbt() {
        Class<?> c = klasse();
        assertEquals(Device.class, c.getSuperclass(), "Fridge muss von Device erben. Der Klassenkopf heißt: public class Fridge extends Device {");
        assertFalse(Modifier.isAbstract(c.getModifiers()), "Fridge darf nicht abstract sein. Schreib den Klassenkopf genau so: public class Fridge extends Device {");
    }

    @Test
    @DisplayName("Kennung und Raum kommen über super(…) in Device an")
    void kennungUndRaum() {
        Device fridge = neu("K7", "Küche");
        assertEquals("K7", fridge.getId(), "getId() muss die Kennung aus dem Konstruktor liefern. Gibst du id mit super(id, room, 90) an Device weiter?");
        assertEquals("Küche", fridge.getRoom(), "getRoom() muss den Raum aus dem Konstruktor liefern. Gibst du room mit super(id, room, 90) an Device weiter?");
    }

    @Test
    @DisplayName("Gleich nach dem Erzeugen ist der Kühlschrank an")
    void istAn() {
        Device fridge = neu("K7", "Küche");
        assertTrue(fridge.isOn(), "Ein neuer Kühlschrank muss an sein. Ruf im Konstruktor nach super(…) die geerbte Methode switchOn() auf.");
    }

    @Test
    @DisplayName("switchOff wirft eine IllegalStateException, der Kühlschrank bleibt an")
    void bleibtAn() {
        Device fridge = neu("K7", "Küche");
        IllegalStateException e = assertThrows(IllegalStateException.class, fridge::switchOff,
                "switchOff() muss bei einem Kühlschrank eine IllegalStateException werfen. Überschreibst du switchOff() in Fridge mit @Override?");
        assertEquals("Ein Kühlschrank bleibt an", e.getMessage(), "Der Text der Exception stimmt noch nicht. Schreib ihn genau so wie in der Aufgabe.");
        assertTrue(fridge.isOn(), "Nach switchOff() muss der Kühlschrank immer noch an sein. Wirf die Exception, ohne vorher etwas zu ändern.");
    }

    @Test
    @DisplayName("Verbrauch: ein Drittel der vollen Leistung von 90 Watt")
    void verbrauch() {
        Device fridge = neu("K7", "Küche");
        assertEquals(5, fridge.wattHours(10), "In 10 Minuten: Device rechnet 90 * 10 / 60 = 15 Wattstunden, ein Drittel davon sind 5. "
                + "Teilst du erst das Ergebnis von super.wattHours(minutes) durch 3, nicht schon die Minuten?");
        assertEquals(30, fridge.wattHours(60), "In 60 Minuten: Device rechnet 90 * 60 / 60 = 90 Wattstunden, ein Drittel davon sind 30. "
                + "Ist der Kühlschrank an, und gibt dein wattHours super.wattHours(minutes) / 3 zurück?");
        assertEquals(60, fridge.wattHours(120), "In 120 Minuten: 90 * 120 / 60 = 180, ein Drittel davon sind 60 Wattstunden.");
        assertEquals(15, fridge.wattHours(30), "In 30 Minuten: 90 * 30 / 60 = 45, ein Drittel davon sind 15 Wattstunden.");
        assertEquals(0, fridge.wattHours(0), "In 0 Minuten verbraucht der Kühlschrank nichts.");
    }

    @Test
    @DisplayName("wattHours in Fridge ruft super.wattHours(…) auf")
    void benutztSuper() throws IOException {
        klasse();
        String text = Files.readString(DATEI, StandardCharsets.UTF_8).replaceAll("(?s)/\\*.*?\\*/", "").replaceAll("//[^\\n]*", "");
        assertTrue(text.matches("(?s).*\\bsuper\\s*\\.\\s*wattHours\\s*\\(.*"),
                "Rechne in Fridge nicht selbst nach. Ruf die geerbte Fassung auf und teile ihr Ergebnis durch 3: return super.wattHours(minutes) / 3;");
    }
}
