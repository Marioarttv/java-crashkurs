package de.phl.crashkurs.k24;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Prüft das Interface Plannable, das du selbst anlegst, und die Klasse Commute, die es implementiert.
 * Der Test sucht Plannable über den Namen, damit das Projekt auch ohne die Datei kompiliert.
 * minutes() ruft er über das Interface auf, an Commute-Objekten.
 */
@DisplayName("Kapitel 24, Aufgabe 1: eigenes Interface Plannable")
class PlannableTest {

    private static final String NAME = "de.phl.crashkurs.k24.Plannable";
    private static final Path DATEI = Path.of("src/main/java/de/phl/crashkurs/k24/Plannable.java");

    private static Class<?> plannable() {
        try {
            return Class.forName(NAME);
        } catch (ClassNotFoundException e) {
            if (Files.exists(DATEI)) {
                return fail("Die Datei Plannable.java gibt es, aber ihre package-Zeile fehlt oder ist falsch. Die erste Zeile muss lauten: package de.phl.crashkurs.k24;");
            }
            return fail("Das Interface Plannable gibt es noch nicht. Leg im Ordner src/main/java/de/phl/crashkurs/k24 die Datei Plannable.java an: "
                    + "Rechtsklick auf den Ordner k24, New Java File, Interface..., Name Plannable.");
        }
    }

    private static Method minutes() {
        Class<?> p = plannable();
        try {
            return p.getDeclaredMethod("minutes");
        } catch (NoSuchMethodException e) {
            return fail("Plannable braucht den Methodenkopf int minutes(); (ohne Parameter).");
        }
    }

    private static int minuten(int km, int kmh) {
        Method m = minutes();
        Commute c = new Commute(km, kmh);
        if (!plannable().isInstance(c)) {
            fail("Commute implementiert Plannable noch nicht. Ergänze den Klassenkopf: public class Commute implements Plannable {");
        }
        try {
            return (Integer) m.invoke(c);
        } catch (InvocationTargetException e) {
            return fail("minutes() in Commute bricht mit einer Exception ab: " + e.getCause());
        } catch (ReflectiveOperationException e) {
            return fail("minutes() lässt sich nicht aufrufen: " + e);
        }
    }

    @Test
    @DisplayName("Plannable ist ein Interface mit dem Methodenkopf int minutes()")
    void istInterface() {
        Class<?> p = plannable();
        assertTrue(p.isInterface(), "Plannable muss ein Interface sein, keine Klasse. Die Datei beginnt nach der package-Zeile mit: public interface Plannable {");
        Method m = minutes();
        assertEquals(int.class, m.getReturnType(), "Der Rückgabetyp von minutes() muss int sein: int minutes();");
        assertTrue(Modifier.isAbstract(m.getModifiers()), "minutes() ist im Interface nur ein Kopf mit Semikolon, ohne Rumpf und ohne default: int minutes();");
    }

    @Test
    @DisplayName("Commute implementiert Plannable")
    void commuteImplementiert() {
        assertTrue(plannable().isAssignableFrom(Commute.class),
                "Commute implementiert Plannable noch nicht. Ergänze den Klassenkopf: public class Commute implements Plannable {");
    }

    @Test
    @DisplayName("minutes() ist Fahrzeit plus 10 Minuten Puffer")
    void werte() {
        assertEquals(40, minuten(12, 24), "12 km mit 24 km/h: 30 Minuten Fahrt plus 10 Puffer sind 40. Benutzt du travelMinutes() und BUFFER?");
        assertEquals(34, minuten(10, 25), "10 km mit 25 km/h: 24 Minuten Fahrt plus 10 Puffer sind 34.");
        assertEquals(14, minuten(3, 40), "3 km mit 40 km/h: travelMinutes() liefert 4 (abgeschnitten), plus 10 Puffer sind 14. Rechne mit travelMinutes(), nicht selbst.");
    }
}
