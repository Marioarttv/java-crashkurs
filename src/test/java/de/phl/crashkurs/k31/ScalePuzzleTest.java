package de.phl.crashkurs.k31;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Prüft die Klasse ScalePuzzle, die du selbst anlegst. Der Test sucht die Klasse über ihren Namen,
 * damit das Projekt auch ohne sie kompiliert. Danach ruft er ihre Methoden über die Typen Puzzle und Solvable auf.
 */
@DisplayName("Kapitel 31, Aufgabe 3: neue Klasse ScalePuzzle")
class ScalePuzzleTest {

    private static final String NAME = "de.phl.crashkurs.k31.ScalePuzzle";
    private static final Path DATEI = Path.of("src/main/java/de/phl/crashkurs/k31/ScalePuzzle.java");

    private static Class<?> klasse() {
        try {
            return Class.forName(NAME);
        } catch (ClassNotFoundException e) {
            if (Files.exists(DATEI)) {
                return fail("Die Datei ScalePuzzle.java gibt es, aber ihre package-Zeile fehlt oder ist falsch. Die erste Zeile muss lauten: package de.phl.crashkurs.k31;");
            }
            return fail("Die Klasse ScalePuzzle gibt es noch nicht. Leg im Ordner src/main/java/de/phl/crashkurs/k31 die Datei ScalePuzzle.java an: "
                    + "Rechtsklick auf den Ordner k31, New Java File, Class..., Name ScalePuzzle.");
        }
    }

    private static Puzzle waage(int target) {
        Class<?> c = klasse();
        if (c.getSuperclass() != Puzzle.class) {
            fail("ScalePuzzle muss von Puzzle erben. Der Klassenkopf heißt: public class ScalePuzzle extends Puzzle {");
        }
        Constructor<?> k;
        try {
            k = c.getConstructor(int.class);
        } catch (NoSuchMethodException e) {
            return fail("ScalePuzzle braucht einen öffentlichen Konstruktor mit genau einem Parameter vom Typ int: public ScalePuzzle(int target)");
        }
        try {
            return (Puzzle) k.newInstance(target);
        } catch (InvocationTargetException e) {
            return fail("Der Konstruktor von ScalePuzzle bricht mit einer Exception ab: " + e.getCause());
        } catch (ReflectiveOperationException e) {
            return fail("ScalePuzzle lässt sich nicht bauen: " + e);
        }
    }

    /** Ruft check auf und macht aus einer Exception eine verständliche Meldung. */
    private static boolean pruefe(Puzzle p, String answer) {
        try {
            return p.check(answer);
        } catch (NumberFormatException e) {
            return fail("check(\"" + answer + "\") bricht mit einer NumberFormatException ab: " + e.getMessage() + ". "
                    + "Ein Teil der Antwort ist keine ganze Zahl. Fang die Exception mit try und catch ab und gib dann false zurück (Kapitel 11 und 15).");
        }
    }

    @Test
    @DisplayName("ScalePuzzle gibt es, sie erbt von Puzzle und ist keine abstrakte Klasse")
    void erbt() {
        Class<?> c = klasse();
        assertEquals(Puzzle.class, c.getSuperclass(), "ScalePuzzle muss von Puzzle erben. Der Klassenkopf heißt: public class ScalePuzzle extends Puzzle {");
        assertFalse(Modifier.isAbstract(c.getModifiers()), "ScalePuzzle darf nicht abstract sein, sonst gibt es keine Objekte von ihr.");
        waage(15);
    }

    @Test
    @DisplayName("Der Konstruktor gibt die Zahl auf der Truhe mit super(…) an Puzzle weiter")
    void loesungszahl() {
        assertEquals(15, waage(15).getSolution(), "new ScalePuzzle(15): getSolution() muss 15 liefern. "
                + "Gib target mit super(target) an den Konstruktor von Puzzle weiter, als erste Zeile im Konstruktor.");
        assertEquals(12, waage(12).getSolution(), "new ScalePuzzle(12): getSolution() muss 12 liefern.");
    }

    @Test
    @DisplayName("Richtige Antworten: Die Gewichte ergeben zusammen die Zahl")
    void richtig() {
        String h = " Zerleg die Antwort mit split(\",\"), mach aus jedem Teil mit Integer.parseInt eine Zahl und zähl alle zusammen. "
                + "Vergleich die Summe mit getSolution().";
        Puzzle p = waage(15);
        assertTrue(pruefe(p, "7,8"), "Truhe 15, Antwort \"7,8\": 7 + 8 = 15, also true." + h);
        assertTrue(pruefe(p, "4,5,6"), "Truhe 15, Antwort \"4,5,6\": 4 + 5 + 6 = 15, also true. Es dürfen beliebig viele Gewichte sein." + h);
        assertTrue(pruefe(p, "15"), "Truhe 15, Antwort \"15\": ein einziges Gewicht von 15, also true." + h);
        assertTrue(pruefe(waage(12), "2,10"), "Truhe 12, Antwort \"2,10\": 2 + 10 = 12, also true. Vergleichst du mit getSolution() und nicht mit einer festen Zahl?");
    }

    @Test
    @DisplayName("Falsche Antworten: Die Summe stimmt nicht")
    void falsch() {
        Puzzle p = waage(15);
        assertTrue(pruefe(p, "7,8"), "Zuerst muss eine richtige Antwort true liefern, siehe den Test „Richtige Antworten“.");
        assertFalse(pruefe(p, "7,9"), "Truhe 15, Antwort \"7,9\": 7 + 9 = 16, also false.");
        assertFalse(pruefe(p, "1,2,3"), "Truhe 15, Antwort \"1,2,3\": 1 + 2 + 3 = 6, also false. Zählst du alle Teile zusammen, nicht nur den ersten oder letzten?");
        assertFalse(pruefe(waage(20), "7,8"), "Truhe 20, Antwort \"7,8\": 7 + 8 = 15, nicht 20, also false.");
    }

    @Test
    @DisplayName("Antworten, die keine Zahlen sind, sind falsch und lassen das Programm nicht abbrechen")
    void keineZahl() {
        Puzzle p = waage(15);
        assertTrue(pruefe(p, "7,8"), "Zuerst muss eine richtige Antwort true liefern, siehe den Test „Richtige Antworten“.");
        assertFalse(pruefe(p, "7,acht"), "\"acht\" ist keine Zahl. Dann ist die Antwort falsch: false.");
        assertFalse(pruefe(p, ""), "Eine leere Antwort ist falsch: false.");
    }

    @Test
    @DisplayName("Über das Interface Solvable: tryAnswer prüft mit deinem check und zählt mit")
    void ueberInterface() {
        Solvable s = waage(12);
        assertTrue(s.tryAnswer("5,7"), "Truhe 12: tryAnswer(\"5,7\") muss true liefern. tryAnswer steht fertig in Puzzle und ruft dein check auf.");
        assertFalse(s.tryAnswer("5,8"), "Truhe 12: tryAnswer(\"5,8\") muss false liefern.");
        assertEquals(2, s.attempts(), "Nach zwei Versuchen zählt attempts() 2. Hast du in ScalePuzzle etwa tryAnswer überschrieben? Das ist nicht nötig.");
    }
}
