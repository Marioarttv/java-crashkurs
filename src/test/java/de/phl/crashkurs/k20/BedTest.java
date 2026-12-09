package de.phl.crashkurs.k20;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@DisplayName("Kapitel 20, Aufgabe 2: Bed (Konstruktoren, plant, toString)")
class BedTest {

    @Test
    @DisplayName("Bed(name): Name gesetzt, keine Pflanzen, noch niemand")
    void ersterKonstruktor() {
        Bed bed = new Bed("Kräuter");
        assertEquals("Kräuter", bed.getName(), "new Bed(\"Kräuter\") muss den Namen \"Kräuter\" haben. Speicherst du im ersten Konstruktor den Parameter mit this.name = name; im Attribut?");
        assertEquals(0, bed.count(), "Ein neues Beet mit dem ersten Konstruktor hat noch keine Pflanzen.");
        assertNull(bed.getGardener(), "Ein neues Beet hat noch niemanden: getGardener() muss null liefern.");
    }

    @Test
    @DisplayName("Bed(name, first): Name gesetzt, genau eine Pflanze")
    void zweiterKonstruktor() {
        Bed bed = new Bed("Gemüse", Plant.TOMATO);
        assertEquals("Gemüse", bed.getName(), "new Bed(\"Gemüse\", Plant.TOMATO) muss den Namen \"Gemüse\" haben. Setzt auch der zweite Konstruktor das Attribut name?");
        assertEquals(1, bed.count(), "new Bed(\"Gemüse\", Plant.TOMATO) muss genau eine Pflanze haben. Fügt der zweite Konstruktor first in die Liste plants ein?");
        assertNull(bed.getGardener(), "Auch mit dem zweiten Konstruktor hat ein neues Beet noch niemanden: getGardener() muss null liefern.");
    }

    @Test
    @DisplayName("plant setzt Pflanzen hinten in die Liste")
    void pflanzen() {
        Bed bed = new Bed("Kräuter");
        bed.plant(Plant.BASIL);
        assertEquals(1, bed.count(), "Nach einem plant(…) muss das Beet eine Pflanze haben. Fügst du p mit plants.add(p); in die Liste ein?");
        bed.plant(Plant.MINT);
        bed.plant(Plant.BASIL);
        assertEquals(3, bed.count(), "Nach drei plant(…) muss das Beet drei Pflanzen haben, auch wenn eine Pflanze zweimal dabei ist.");
    }

    @Test
    @DisplayName("toString ohne Pflanzen: \"Kräuter []\"")
    void textLeer() {
        assertEquals("Kräuter []", new Bed("Kräuter").toString(),
                "toString() eines leeren Beets: der Name, ein Leerzeichen, dann die leere Liste. Gib name + \" \" + plants zurück.");
    }

    @Test
    @DisplayName("toString mit zwei Pflanzen: \"Kräuter [BASIL, MINT]\"")
    void textZwei() {
        Bed bed = new Bed("Kräuter");
        bed.plant(Plant.BASIL);
        bed.plant(Plant.MINT);
        assertEquals("Kräuter [BASIL, MINT]", bed.toString(),
                "toString() muss den Namen, ein Leerzeichen und die Pflanzen so liefern, wie Java die Liste ausgibt. Vergleich Leerzeichen und Klammern genau.");
    }

    @Test
    @DisplayName("Zweiter Konstruktor und plant: \"Gemüse [TOMATO, CARROT]\"")
    void textZweiterKonstruktor() {
        Bed bed = new Bed("Gemüse", Plant.TOMATO);
        bed.plant(Plant.CARROT);
        assertEquals("Gemüse [TOMATO, CARROT]", bed.toString(),
                "Mit new Bed(\"Gemüse\", Plant.TOMATO) und danach plant(Plant.CARROT) muss toString() \"Gemüse [TOMATO, CARROT]\" liefern: zuerst die Pflanze aus dem Konstruktor, dann die neue.");
    }

    @Test
    @DisplayName("println und + rufen toString selbst auf")
    void textInPrintln() {
        Bed bed = new Bed("Salat", Plant.LETTUCE);
        assertEquals("Beet: Salat [LETTUCE]", "Beet: " + bed,
                "Bei \"Beet: \" + bed ruft Java selbst bed.toString() auf. Das Ergebnis muss \"Beet: Salat [LETTUCE]\" sein.");
    }
}
