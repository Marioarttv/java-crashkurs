package de.phl.crashkurs.k28;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Prüft Aufgabe 2: die Klasse Repertoire nach dem Klassendiagramm „Theater und Repertoire“.
 */
@DisplayName("Kapitel 28, Aufgabe 2: Repertoire aus dem Diagramm")
class RepertoireTest {

    @Test
    @DisplayName("Attribut plays aus der Aggregation: private, eine Menge wegen {unique}")
    void attribut() {
        Field f;
        try {
            f = Repertoire.class.getDeclaredField("plays");
        } catch (NoSuchFieldException e) {
            fail("Repertoire braucht das Attribut plays aus dem Diagramm (Rolle - plays an der Linie zu Play). In Java: private Set<Play> plays = new HashSet<>();");
            return;
        }
        assertTrue(Set.class.isAssignableFrom(f.getType()),
                "An der Linie zu Play steht {unique}: jedes Stück höchstens einmal, also eine Menge (Set<Play>). Jetzt hat plays den Typ " + f.getType().getSimpleName() + ".");
        assertTrue(Modifier.isPrivate(f.getModifiers()), "Die Rolle heißt - plays: Das Minus heißt private.");
        assertFalse(Modifier.isStatic(f.getModifiers()), "plays ist kein static: Jedes Repertoire hat seine eigenen Stücke.");
    }

    @Test
    @DisplayName("add liefert true für ein neues Stück und zählt es mit")
    void neuesStueck() {
        Repertoire r = new Repertoire();
        assertTrue(r.add(new Play("Woyzeck", 90)), "Das erste Stück ist neu: add muss true liefern, wie add bei einer Menge.");
        assertTrue(r.add(new Play("Faust", 175)), "Ein Stück mit anderem Titel ist auch neu: true.");
        assertEquals(265, r.totalMinutes(), "Woyzeck (90) und Faust (175) dauern zusammen 265 Minuten.");
    }

    @Test
    @DisplayName("Dasselbe Stück zweimal: false, es zählt nur einmal")
    void dasselbeObjekt() {
        Repertoire r = new Repertoire();
        Play faust = new Play("Faust", 175);
        r.add(faust);
        assertFalse(r.add(faust), "Dasselbe Stück noch einmal: add muss false liefern. {unique} heißt jedes höchstens einmal.");
        assertEquals(175, r.totalMinutes(), "Faust steht nur einmal im Repertoire: 175 Minuten, nicht 350.");
    }

    @Test
    @DisplayName("Ein zweites Objekt mit gleichem Titel gilt als dasselbe Stück")
    void gleicherTitel() {
        Repertoire r = new Repertoire();
        r.add(new Play("Nathan der Weise", 165));
        assertFalse(r.add(new Play("Nathan " + "der Weise", 165)),
                "Ein zweites Play-Objekt mit gleichem Titel ist dasselbe Stück (equals in Play vergleicht den Titel). add muss false liefern. Nimmst du eine Menge (Set)?");
        assertEquals(165, r.totalMinutes(), "Nathan der Weise zählt nur einmal: 165 Minuten.");
    }

    @Test
    @DisplayName("totalMinutes: Summe aller Stücke, leeres Repertoire 0")
    void summe() {
        Repertoire r = new Repertoire();
        r.add(new Play("Woyzeck", 90));
        r.add(new Play("Die Physiker", 110));
        r.add(new Play("Faust", 175));
        assertEquals(375, r.totalMinutes(), "90 + 110 + 175 = 375 Minuten. Addierst du getMinutes() jedes Stücks?");
        assertEquals(0, new Repertoire().totalMinutes(), "Ein leeres Repertoire dauert 0 Minuten.");
    }

    @Test
    @DisplayName("Aggregation: dasselbe Stück steht in zwei Repertoires")
    void zweiRepertoires() {
        Play woyzeck = new Play("Woyzeck", 90);
        Repertoire city = new Repertoire();
        Repertoire tour = new Repertoire();
        assertTrue(city.add(woyzeck), "Woyzeck ist neu im ersten Repertoire: true.");
        assertTrue(tour.add(woyzeck), "Dasselbe Stück darf auch in einem zweiten Repertoire stehen (leere Raute: Die Teile kommen von außen): true. "
                + "Ist plays vielleicht static, sodass alle Repertoires eine Menge teilen?");
        assertEquals(90, city.totalMinutes(), "Das erste Repertoire hat nur Woyzeck: 90 Minuten.");
        assertEquals(90, tour.totalMinutes(), "Das zweite Repertoire hat auch Woyzeck: 90 Minuten.");
    }
}
