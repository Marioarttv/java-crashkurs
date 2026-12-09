package de.phl.crashkurs.k28;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Prüft Aufgabe 3: die Klassen Performance, Premiere und Matinee, die du nach dem Klassendiagramm „Vorstellungen“ anlegst.
 * Der Test sucht alle drei über ihren Namen, damit das Projekt auch ohne sie kompiliert.
 * Die Preise ruft er über Performance auf, an Premiere- und Matinee-Objekten.
 */
@DisplayName("Kapitel 28, Aufgabe 3: Performance, Premiere und Matinee aus dem Diagramm")
class PerformanceTest {

    private static final String ORDNER = "src/main/java/de/phl/crashkurs/k28/";

    private static Class<?> laden(String name) {
        try {
            return Class.forName("de.phl.crashkurs.k28." + name);
        } catch (ClassNotFoundException e) {
            if (Files.exists(Path.of(ORDNER + name + ".java"))) {
                return fail("Die Datei " + name + ".java gibt es, aber ihre package-Zeile fehlt oder ist falsch. Die erste Zeile muss lauten: package de.phl.crashkurs.k28;");
            }
            return fail("Die Klasse " + name + " gibt es noch nicht. Leg im Ordner " + ORDNER + " die Datei " + name + ".java an: "
                    + "Rechtsklick auf den Ordner k28, New Java File, Class..., Name " + name + ".");
        }
    }

    private static Field attribut(Class<?> c, String name, Class<?> typ, String zeile) {
        Field f;
        try {
            f = c.getDeclaredField(name);
        } catch (NoSuchFieldException e) {
            return fail("Performance braucht das Attribut " + name + " aus dem Diagramm. In Java: " + zeile);
        }
        assertEquals(typ, f.getType(), "Das Attribut " + name + " hat im Diagramm den Typ " + typ.getSimpleName() + ". In Java: " + zeile);
        assertTrue(Modifier.isProtected(f.getModifiers()), "Vor " + name + " steht im Diagramm ein # : protected. In Java: " + zeile);
        assertFalse(Modifier.isStatic(f.getModifiers()), name + " ist nicht unterstrichen, also kein static.");
        return f;
    }

    /** Hall mit so vielen Reihen zu je 10 Plätzen. */
    private static Hall saal(int reihen) {
        int[] plaetze = new int[reihen];
        for (int i = 0; i < reihen; i++) {
            plaetze[i] = 10;
        }
        return new Hall("Testsaal", plaetze);
    }

    /** Ein Objekt der Klasse name über den Konstruktor (String title, int basePriceCents, Hall hall). */
    private static Object vorstellung(String name, String title, int basePriceCents, Hall hall) {
        Class<?> c = laden(name);
        if (c.getSuperclass() != laden("Performance")) {
            fail(name + " muss von Performance erben. Der Klassenkopf heißt: public class " + name + " extends Performance {");
        }
        Constructor<?> k;
        try {
            k = c.getConstructor(String.class, int.class, Hall.class);
        } catch (NoSuchMethodException e) {
            return fail(name + " braucht einen öffentlichen Konstruktor public " + name + "(String title, int basePriceCents, Hall hall), der alles mit super(…) an Performance gibt.");
        }
        try {
            return k.newInstance(title, basePriceCents, hall);
        } catch (InvocationTargetException e) {
            return fail("Der Konstruktor von " + name + " bricht mit einer Exception ab: " + e.getCause());
        } catch (ReflectiveOperationException e) {
            return fail(name + " lässt sich nicht bauen: " + e);
        }
    }

    /** Ruft priceCents(rowNumber) über die Methode von Performance auf. Welche Fassung läuft, entscheidet das Objekt. */
    private static int preis(Object vorstellung, int reihe) {
        try {
            Method m = laden("Performance").getMethod("priceCents", int.class);
            return (Integer) m.invoke(vorstellung, reihe);
        } catch (NoSuchMethodException e) {
            return fail("Performance hat keine öffentliche Methode priceCents(int rowNumber). Prüf zuerst den Test zu Performance.");
        } catch (InvocationTargetException e) {
            return fail("priceCents(" + reihe + ") bricht mit einer Exception ab: " + e.getCause());
        } catch (ReflectiveOperationException e) {
            return fail("priceCents lässt sich nicht aufrufen: " + e);
        }
    }

    @Test
    @DisplayName("Performance: abstrakt, drei #-Attribute, Konstruktor, abstrakte Methode priceCents")
    void performance() {
        Class<?> c = laden("Performance");
        assertTrue(Modifier.isAbstract(c.getModifiers()), "Performance ist im Diagramm abstrakt («abstract», Name kursiv). Der Klassenkopf heißt: public abstract class Performance {");
        assertEquals(Object.class, c.getSuperclass(), "Performance erbt von keiner anderen Klasse. Der Klassenkopf heißt: public abstract class Performance {");
        attribut(c, "title", String.class, "protected String title;");
        attribut(c, "basePriceCents", int.class, "protected int basePriceCents;");
        attribut(c, "hall", Hall.class, "protected Hall hall;  (aus der Linie zu Hall mit der Rolle # hall und der Multiplizität 1)");
        try {
            Constructor<?> k = c.getDeclaredConstructor(String.class, int.class, Hall.class);
            assertFalse(Modifier.isPrivate(k.getModifiers()), "Der Konstruktor von Performance darf nicht private sein, sonst können Premiere und Matinee ihn nicht mit super(…) aufrufen.");
        } catch (NoSuchMethodException e) {
            fail("Performance braucht den Konstruktor public Performance(String title, int basePriceCents, Hall hall), der die drei Attribute setzt.");
        }
        Method m;
        try {
            m = c.getDeclaredMethod("priceCents", int.class);
        } catch (NoSuchMethodException e) {
            fail("Performance braucht die Methode aus dem Diagramm: public abstract int priceCents(int rowNumber);");
            return;
        }
        assertEquals(int.class, m.getReturnType(), "priceCents liefert im Diagramm einen int: public abstract int priceCents(int rowNumber);");
        assertTrue(Modifier.isPublic(m.getModifiers()), "Vor priceCents steht im Diagramm ein + : public.");
        assertTrue(Modifier.isAbstract(m.getModifiers()), "priceCents ist im Diagramm kursiv, also abstrakt: public abstract int priceCents(int rowNumber); Kein Rumpf, nur ein Semikolon.");
    }

    @Test
    @DisplayName("Premiere und Matinee erben von Performance und sind nicht abstrakt")
    void unterklassen() {
        for (String name : new String[] { "Premiere", "Matinee" }) {
            Class<?> c = laden(name);
            assertEquals(laden("Performance"), c.getSuperclass(), name + " muss von Performance erben (Linie mit leerem Dreieck). Der Klassenkopf heißt: public class " + name + " extends Performance {");
            assertFalse(Modifier.isAbstract(c.getModifiers()), name + " darf nicht abstrakt sein, sonst gibt es keine Vorstellungen dieser Art.");
            for (Field f : c.getDeclaredFields()) {
                fail(name + " hat ein eigenes Attribut " + f.getName() + ". Im Diagramm hat " + name + " keine Attribute: Sie erbt title, basePriceCents und hall von Performance.");
            }
        }
    }

    @Test
    @DisplayName("Der Konstruktor gibt Titel, Grundpreis und Saal mit super(…) an Performance")
    void konstruktor() throws IllegalAccessException {
        Hall hall = saal(4);
        Object p = vorstellung("Premiere", "Faust", 3000, hall);
        Class<?> c = laden("Performance");
        String[] namen = { "title", "basePriceCents", "hall" };
        Object[] werte = { "Faust", 3000, hall };
        for (int i = 0; i < namen.length; i++) {
            Field f;
            try {
                f = c.getDeclaredField(namen[i]);
            } catch (NoSuchFieldException e) {
                fail("Performance braucht das Attribut " + namen[i] + ". Prüf zuerst den Test zu Performance.");
                return;
            }
            f.setAccessible(true);
            if (namen[i].equals("hall")) {
                assertSame(hall, f.get(p), "new Premiere(\"Faust\", 3000, hall): Das Attribut hall muss auf genau diesen Saal zeigen. Setzt der Konstruktor von Performance this.hall = hall?");
            } else {
                assertEquals(werte[i], f.get(p), "new Premiere(\"Faust\", 3000, hall): Das Attribut " + namen[i] + " muss " + werte[i] + " sein. Gibst du alle drei Werte mit super(…) weiter?");
            }
        }
    }

    @Test
    @DisplayName("Premiere: vordere Saalhälfte doppelter Grundpreis, sonst Grundpreis plus 500")
    void premiere() {
        Object fuenf = vorstellung("Premiere", "Faust", 3000, saal(5));
        assertEquals(6000, preis(fuenf, 1), "Premiere, Grundpreis 3000, Saal mit 5 Reihen, Reihe 1: vordere Hälfte, also 2 * 3000 = 6000.");
        assertEquals(6000, preis(fuenf, 2), "Premiere, Saal mit 5 Reihen, Reihe 2: 5 / 2 ist 2 (ganze Zahlen), Reihe 2 gehört zur vorderen Hälfte: 6000. Heißt es bei dir < statt <=?");
        assertEquals(3500, preis(fuenf, 3), "Premiere, Saal mit 5 Reihen, Reihe 3: hintere Hälfte, also 3000 + 500 = 3500. "
                + "Die vordere Hälfte geht bis rowNumber <= hall.getRowCount() / 2, mit Ganzzahldivision (5 / 2 = 2).");
        assertEquals(3500, preis(fuenf, 5), "Premiere, Saal mit 5 Reihen, Reihe 5: 3500.");
        Object vier = vorstellung("Premiere", "Woyzeck", 2450, saal(4));
        assertEquals(4900, preis(vier, 2), "Premiere, Grundpreis 2450, Saal mit 4 Reihen, Reihe 2: vordere Hälfte, 4900. Fragst du den Saal mit hall.getRowCount()?");
        assertEquals(2950, preis(vier, 3), "Premiere, Grundpreis 2450, Saal mit 4 Reihen, Reihe 3: hintere Hälfte, 2450 + 500 = 2950.");
        Object eins = vorstellung("Premiere", "Woyzeck", 2450, saal(1));
        assertEquals(2950, preis(eins, 1), "Premiere in einem Saal mit nur 1 Reihe: 1 / 2 ist 0, es gibt keine vordere Hälfte. Reihe 1 kostet 2450 + 500 = 2950.");
    }

    @Test
    @DisplayName("Matinee: 70 Prozent vom Grundpreis, abgerundet, ab Reihe 10 noch 200 weniger")
    void matinee() {
        Hall hall = saal(12);
        Object m = vorstellung("Matinee", "Die Physiker", 2000, hall);
        assertEquals(1400, preis(m, 1), "Matinee, Grundpreis 2000, Reihe 1: 2000 * 70 / 100 = 1400.");
        assertEquals(1400, preis(m, 9), "Matinee, Grundpreis 2000, Reihe 9: noch kein Abzug, 1400.");
        assertEquals(1200, preis(m, 10), "Matinee, Grundpreis 2000, Reihe 10: ab Reihe 10 zieht die Matinee 200 ab: 1400 - 200 = 1200. Heißt es bei dir > statt >=?");
        assertEquals(1200, preis(m, 12), "Matinee, Grundpreis 2000, Reihe 12: 1200.");
        Object krumm = vorstellung("Matinee", "Faust", 1999, hall);
        assertEquals(1399, preis(krumm, 3), "Matinee, Grundpreis 1999, Reihe 3: 1999 * 70 / 100 = 1399 (Ganzzahldivision schneidet ab). "
                + "Erst malnehmen, dann teilen: 1999 / 100 * 70 wäre 1330.");
        Object rund = vorstellung("Matinee", "Faust", 1998, hall);
        assertEquals(1398, preis(rund, 3), "Matinee, Grundpreis 1998, Reihe 3: 1998 * 70 / 100 = 1398,6, abgerundet 1398. Nicht kaufmännisch runden.");
        assertEquals(1198, preis(rund, 11), "Matinee, Grundpreis 1998, Reihe 11: 1398 - 200 = 1198.");
        Object glatt = vorstellung("Matinee", "Woyzeck", 2900, hall);
        assertEquals(2030, preis(glatt, 1), "Matinee, Grundpreis 2900, Reihe 1: 2900 * 70 / 100 = 2030. "
                + "Rechnest du mit 0.7? Kommazahlen sind nicht ganz genau: 2900 * 0.7 ist 2029,9999…, und (int) macht daraus 2029. Rechne mit ganzen Zahlen.");
    }
}
