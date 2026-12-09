package de.phl.crashkurs.k23;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Prüft die Klassen Pause (Schritt 1) und RefillPause (Schritt 2), die du selbst anlegst.
 * Der Test sucht beide über ihren Namen, damit das Projekt auch ohne sie kompiliert.
 * Die Methoden ruft er über Pause auf, an einem RefillPause-Objekt.
 */
@DisplayName("Kapitel 23, Aufgabe 2: eigene abstrakte Klasse Pause und Unterklasse RefillPause")
class PauseTest {

    private static final String ORDNER = "src/main/java/de/phl/crashkurs/k23/";

    private static Class<?> laden(String name) {
        try {
            return Class.forName("de.phl.crashkurs.k23." + name);
        } catch (ClassNotFoundException e) {
            if (Files.exists(Path.of(ORDNER + name + ".java"))) {
                return fail("Die Datei " + name + ".java gibt es, aber ihre package-Zeile fehlt oder ist falsch. Die erste Zeile muss lauten: package de.phl.crashkurs.k23;");
            }
            return fail("Die Klasse " + name + " gibt es noch nicht. Leg im Ordner " + ORDNER + " die Datei " + name + ".java an: "
                    + "Rechtsklick auf den Ordner k23, New Java File, Class..., Name " + name + ".");
        }
    }

    private static Method methode(Class<?> c, String name, Class<?> rueckgabe, String kopf, Class<?>... parameter) {
        Method m;
        try {
            m = c.getDeclaredMethod(name, parameter);
        } catch (NoSuchMethodException e) {
            return fail(c.getSimpleName() + " braucht die Methode " + kopf + " (Name, Rückgabetyp und Parameter genau so).");
        }
        assertEquals(rueckgabe, m.getReturnType(), "Der Rückgabetyp von " + name + " in " + c.getSimpleName() + " stimmt nicht. Der Kopf heißt: " + kopf);
        assertTrue(Modifier.isPublic(m.getModifiers()), name + " in " + c.getSimpleName() + " muss public sein, wie minutes() in Segment. Der Kopf heißt: " + kopf);
        return m;
    }

    /** Ein RefillPause-Objekt über den Konstruktor RefillPause(int hikers, int taps). */
    private static Object refill(int hikers, int taps) {
        Class<?> c = laden("RefillPause");
        if (c.getSuperclass() != laden("Pause")) {
            fail("RefillPause muss von Pause erben. Der Klassenkopf heißt: public class RefillPause extends Pause {");
        }
        Constructor<?> k;
        try {
            k = c.getConstructor(int.class, int.class);
        } catch (NoSuchMethodException e) {
            return fail("RefillPause braucht einen öffentlichen Konstruktor mit zwei Parametern vom Typ int: public RefillPause(int hikers, int taps)");
        }
        try {
            return k.newInstance(hikers, taps);
        } catch (InvocationTargetException e) {
            return fail("Der Konstruktor von RefillPause bricht mit einer Exception ab: " + e.getCause());
        } catch (ReflectiveOperationException e) {
            return fail("RefillPause lässt sich nicht bauen: " + e);
        }
    }

    /** Ruft eine Methode von Pause an einem Objekt auf. Welche Fassung läuft, entscheidet das Objekt. */
    private static Object rufe(Object pause, String name, Class<?>[] typen, Object... werte) {
        try {
            Method m = laden("Pause").getMethod(name, typen);
            return m.invoke(pause, werte);
        } catch (NoSuchMethodException e) {
            return fail("Pause hat keine öffentliche Methode " + name + ". Prüf zuerst den Test zu Schritt 1.");
        } catch (InvocationTargetException e) {
            return fail(name + " bricht mit einer Exception ab: " + e.getCause());
        } catch (ReflectiveOperationException e) {
            return fail(name + " lässt sich nicht aufrufen: " + e);
        }
    }

    private static int dauer(int hikers, int taps) {
        return (Integer) rufe(refill(hikers, taps), "duration", new Class<?>[0]);
    }

    @Test
    @DisplayName("Schritt 1: Pause ist abstrakt, mit Konstruktor, getHikers, duration und fitsInto")
    void pauseIstAbstrakt() {
        Class<?> c = laden("Pause");
        assertTrue(Modifier.isAbstract(c.getModifiers()), "Pause muss abstrakt sein. Der Klassenkopf heißt: public abstract class Pause {");
        assertEquals(Object.class, c.getSuperclass(), "Pause erbt von keiner anderen Klasse. Der Klassenkopf heißt: public abstract class Pause {");
        try {
            Constructor<?> k = c.getDeclaredConstructor(int.class);
            assertFalse(Modifier.isPrivate(k.getModifiers()), "Der Konstruktor von Pause darf nicht private sein, sonst kann RefillPause ihn nicht mit super(…) aufrufen.");
        } catch (NoSuchMethodException e) {
            fail("Pause braucht einen Konstruktor mit genau einem Parameter vom Typ int: public Pause(int hikers)");
        }
        Method duration = methode(c, "duration", int.class, "public abstract int duration();");
        assertTrue(Modifier.isAbstract(duration.getModifiers()), "duration() muss in Pause abstrakt sein: public abstract int duration(); "
                + "Kein Rumpf, nur ein Semikolon. Rechnen tut erst die Unterklasse.");
        Method getHikers = methode(c, "getHikers", int.class, "public int getHikers()");
        assertFalse(Modifier.isAbstract(getHikers.getModifiers()), "getHikers() ist eine fertige Methode mit Rumpf: Sie gibt die Größe der Gruppe zurück.");
        Method fitsInto = methode(c, "fitsInto", boolean.class, "public boolean fitsInto(int minutes)", int.class);
        assertFalse(Modifier.isAbstract(fitsInto.getModifiers()), "fitsInto(int minutes) schreibst du in Pause selbst, mit Rumpf. Sie ist nicht abstrakt.");
    }

    @Test
    @DisplayName("Schritt 2: RefillPause erbt von Pause und schreibt nur Konstruktor und duration()")
    void refillPauseErbt() {
        Class<?> c = laden("RefillPause");
        assertEquals(laden("Pause"), c.getSuperclass(), "RefillPause muss von Pause erben. Der Klassenkopf heißt: public class RefillPause extends Pause {");
        assertFalse(Modifier.isAbstract(c.getModifiers()), "RefillPause darf nicht abstrakt sein, sonst gibt es keine Objekte von ihr.");
        for (Method m : c.getDeclaredMethods()) {
            assertFalse(m.getName().equals("getHikers") || m.getName().equals("fitsInto"),
                    "RefillPause schreibt " + m.getName() + " nicht noch einmal. Sie erbt die Methode von Pause und überschreibt nur duration().");
        }
        refill(4, 2);
    }

    @Test
    @DisplayName("Schritt 2: getHikers() liefert die Gruppengröße, die super(hikers) an Pause gibt")
    void gruppengroesse() {
        assertEquals(7, rufe(refill(7, 2), "getHikers", new Class<?>[0]),
                "new RefillPause(7, 2).getHikers() muss 7 liefern. Gibst du hikers in der ersten Zeile des Konstruktors mit super(hikers) an Pause weiter?");
        assertEquals(12, rufe(refill(12, 5), "getHikers", new Class<?>[0]), "new RefillPause(12, 5).getHikers() muss 12 liefern.");
    }

    @Test
    @DisplayName("Schritt 2: duration() rechnet Runden an den Hähnen mal 3 Minuten")
    void dauer() {
        assertEquals(12, dauer(8, 2), "8 Leute, 2 Hähne: 4 Runden zu je 3 Minuten, also 12 Minuten.");
        assertEquals(15, dauer(5, 1), "5 Leute, 1 Hahn: 5 Runden zu je 3 Minuten, also 15 Minuten.");
        String h = " Die letzte Runde zählt auch, wenn nicht alle Hähne besetzt sind: Teil als Kommazahl, zum Beispiel (double) getHikers() / taps, "
                + "und runde mit Math.ceil nach oben. Erst danach mal 3.";
        assertEquals(12, dauer(7, 2), "7 Leute, 2 Hähne: 3,5 Runden, aufgerundet 4, mal 3 sind 12 Minuten." + h);
        assertEquals(12, dauer(10, 3), "10 Leute, 3 Hähne: 3,33 Runden, aufgerundet 4, mal 3 sind 12 Minuten." + h);
        assertEquals(3, dauer(1, 3), "1 Person, 3 Hähne: eine Runde, also 3 Minuten." + h);
    }

    @Test
    @DisplayName("Schritt 1 und 2: fitsInto vergleicht die Dauer mit der freien Zeit")
    void passtHinein() {
        Object a = refill(7, 2);  // dauert 12 Minuten
        Class<?>[] intTyp = { int.class };
        assertEquals(true, rufe(a, "fitsInto", intTyp, 30), "Pause von 12 Minuten, 30 Minuten frei: passt, also true.");
        assertEquals(false, rufe(a, "fitsInto", intTyp, 11), "Pause von 12 Minuten, 11 Minuten frei: passt nicht, also false.");
        assertEquals(true, rufe(a, "fitsInto", intTyp, 12), "Pause von 12 Minuten, genau 12 Minuten frei: passt noch. Höchstens heißt <=.");
        Object b = refill(5, 1);  // dauert 15 Minuten
        assertEquals(false, rufe(b, "fitsInto", intTyp, 12), "Pause von 15 Minuten (5 Leute, 1 Hahn), 12 Minuten frei: passt nicht. "
                + "Ruft fitsInto die Methode duration() auf, statt mit einer festen Zahl zu rechnen?");
        assertEquals(true, rufe(b, "fitsInto", intTyp, 15), "Pause von 15 Minuten, genau 15 Minuten frei: passt noch.");
    }
}
