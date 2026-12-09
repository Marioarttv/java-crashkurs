package de.phl.crashkurs.k23;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Prüft die Klasse StairsSegment, die du selbst anlegst. Der Test sucht die Klasse über ihren Namen,
 * damit das Projekt auch ohne sie kompiliert. Danach ruft er minutes() an einer Variable vom Typ Segment auf.
 */
@DisplayName("Kapitel 23, Aufgabe 1: neue Klasse StairsSegment")
class StairsSegmentTest {

    private static final String NAME = "de.phl.crashkurs.k23.StairsSegment";
    private static final Path DATEI = Path.of("src/main/java/de/phl/crashkurs/k23/StairsSegment.java");

    private static Class<?> klasse() {
        try {
            return Class.forName(NAME);
        } catch (ClassNotFoundException e) {
            if (Files.exists(DATEI)) {
                return fail("Die Datei StairsSegment.java gibt es, aber ihre package-Zeile fehlt oder ist falsch. Die erste Zeile muss lauten: package de.phl.crashkurs.k23;");
            }
            return fail("Die Klasse StairsSegment gibt es noch nicht. Leg im Ordner src/main/java/de/phl/crashkurs/k23 die Datei StairsSegment.java an: "
                    + "Rechtsklick auf den Ordner k23, New Java File, Class..., Name StairsSegment.");
        }
    }

    private static Segment treppe(int steps) {
        Class<?> c = klasse();
        if (c.getSuperclass() != Segment.class) {
            fail("StairsSegment muss von Segment erben. Der Klassenkopf heißt: public class StairsSegment extends Segment {");
        }
        Constructor<?> k;
        try {
            k = c.getConstructor(int.class);
        } catch (NoSuchMethodException e) {
            return fail("StairsSegment braucht einen öffentlichen Konstruktor mit genau einem Parameter vom Typ int: public StairsSegment(int steps)");
        }
        try {
            return (Segment) k.newInstance(steps);
        } catch (InvocationTargetException e) {
            return fail("Der Konstruktor von StairsSegment bricht mit einer Exception ab: " + e.getCause());
        } catch (ReflectiveOperationException e) {
            return fail("StairsSegment lässt sich nicht bauen: " + e);
        }
    }

    private static void pruefe(int steps, int erwartet, String hinweis) {
        Segment s = treppe(steps);
        assertEquals(erwartet, s.minutes(), "Treppe mit " + steps + " Stufen: erwartet " + erwartet + " Minuten. " + hinweis);
    }

    @Test
    @DisplayName("StairsSegment gibt es, sie erbt von Segment und ist keine abstrakte Klasse")
    void erbt() {
        Class<?> c = klasse();
        assertEquals(Segment.class, c.getSuperclass(), "StairsSegment muss von Segment erben. Der Klassenkopf heißt: public class StairsSegment extends Segment {");
        assertFalse(Modifier.isAbstract(c.getModifiers()), "StairsSegment darf nicht abstract sein, sonst gibt es keine Objekte von ihr. "
                + "Schreib den Klassenkopf so: public class StairsSegment extends Segment {");
        treppe(40);
    }

    @Test
    @DisplayName("Stufenzahlen, die durch 40 aufgehen")
    void glatt() {
        String h = "Eine Minute je 40 Stufen.";
        pruefe(40, 1, h);
        pruefe(120, 3, h);
        pruefe(200, 5, h);
    }

    @Test
    @DisplayName("Angefangene 40 Stufen zählen als ganze Minute")
    void angefangen() {
        String h = "Angefangene 40 Stufen zählen als ganze Minute: Rechne mit Kommazahl (steps / 40.0) und runde mit Math.ceil nach oben. "
                + "steps / 40 mit zwei ganzen Zahlen schneidet die Nachkommastellen ab, bevor Math.ceil sie sieht.";
        pruefe(41, 2, h);
        pruefe(130, 4, h);
        pruefe(1, 1, h);
        pruefe(79, 2, h);
        pruefe(80, 2, "Genau 80 Stufen sind 2 Minuten, nicht 3. Zählst du immer eine Minute dazu, statt aufzurunden?");
    }
}
