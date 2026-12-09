package de.phl.crashkurs.k20;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 20, Aufgabe 3: Garden.adopt und Gardener.harvestDays")
class GardenTest {

    @Test
    @DisplayName("adopt: Das Beet kennt danach seine Patin")
    void beetSeite() {
        Garden garden = new Garden();
        Bed bed = new Bed("Kräuter");
        Gardener mia = new Gardener("Mia");
        garden.adopt(bed, mia);
        assertSame(mia, bed.getGardener(), "Nach garden.adopt(bed, mia) muss bed.getGardener() Mia liefern. Rufst du bed.setGardener(g) auf?");
    }

    @Test
    @DisplayName("adopt: Die Patin hat das Beet danach in ihrer Liste")
    void patinSeite() {
        Garden garden = new Garden();
        Bed bed = new Bed("Kräuter");
        Gardener mia = new Gardener("Mia");
        garden.adopt(bed, mia);
        assertEquals(1, mia.getBeds().size(), "Nach garden.adopt(bed, mia) muss Mia genau ein Beet haben. Änderst du auch die zweite Seite mit g.addBed(bed)?");
        assertSame(bed, mia.getBeds().get(0), "In Mias Liste muss genau das Beet stehen, das adopt bekommen hat.");
    }

    @Test
    @DisplayName("Zwei Beete für dieselbe Patin: beide Seiten stimmen")
    void zweiBeete() {
        Garden garden = new Garden();
        Bed herbs = new Bed("Kräuter");
        Bed veg = new Bed("Gemüse");
        Gardener ole = new Gardener("Ole");
        garden.adopt(herbs, ole);
        garden.adopt(veg, ole);
        assertEquals(List.of(herbs, veg), ole.getBeds(), "Ole muss beide Beete haben, in der Reihenfolge der Aufrufe von adopt.");
        assertSame(ole, herbs.getGardener(), "Das erste Beet muss Ole kennen.");
        assertSame(ole, veg.getGardener(), "Das zweite Beet muss Ole kennen.");
    }

    @Test
    @DisplayName("Beet hat schon jemanden: IllegalStateException, nichts ändert sich")
    void schonVergeben() {
        Garden garden = new Garden();
        Bed bed = new Bed("Kräuter");
        Gardener mia = new Gardener("Mia");
        Gardener ole = new Gardener("Ole");
        garden.adopt(bed, mia);
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> garden.adopt(bed, ole),
                "Das Beet hat schon Mia. garden.adopt(bed, ole) muss eine IllegalStateException werfen. Prüfst du am Anfang, ob bed.getGardener() schon jemanden liefert?");
        assertEquals("Das Beet hat schon eine Patenschaft", e.getMessage(), "Der Text der Exception stimmt noch nicht. Schreib ihn genau so wie in der Aufgabe.");
        assertSame(mia, bed.getGardener(), "Nach der Exception muss das Beet weiter Mia kennen. Prüf zuerst und ändere erst danach etwas.");
        assertEquals(0, ole.getBeds().size(), "Nach der Exception darf Ole kein Beet haben. Prüf zuerst und ändere erst danach etwas.");
        assertEquals(1, mia.getBeds().size(), "Nach der Exception muss Mia weiter genau ein Beet haben.");
    }

    @Test
    @DisplayName("Dieselbe Patin zweimal für dasselbe Beet: Exception, kein Beet doppelt")
    void zweimalDieselbe() {
        Garden garden = new Garden();
        Bed bed = new Bed("Kräuter");
        Gardener mia = new Gardener("Mia");
        garden.adopt(bed, mia);
        assertThrows(IllegalStateException.class, () -> garden.adopt(bed, mia),
                "Auch wenn dieselbe Patin das Beet ein zweites Mal bekommen soll, hat das Beet schon jemanden: adopt muss eine IllegalStateException werfen.");
        assertEquals(1, mia.getBeds().size(), "Mia darf das Beet nicht zweimal in ihrer Liste haben.");
    }

    /** harvestDays braucht getDays aus Aufgabe 1 und die Konstruktoren und plant aus Aufgabe 2. */
    private static void voraussetzungen() {
        if (Plant.TOMATO.getDays() != 80 || Plant.BASIL.getDays() != 30 || Plant.MINT.getDays() != 60) {
            fail("Dieser Test braucht Aufgabe 1: Plant.getDays() muss die Zahl in Klammern liefern (TOMATO 80, BASIL 30, MINT 60). Löse zuerst Aufgabe 1.");
        }
        Bed probe = new Bed("Probe", Plant.TOMATO);
        probe.plant(Plant.BASIL);
        if (probe.count() != 2) {
            fail("Dieser Test braucht Aufgabe 2: new Bed(name, first) und plant(p) müssen Pflanzen in die Liste setzen. Löse zuerst Aufgabe 2.");
        }
    }

    @Test
    @DisplayName("harvestDays ohne Beete: 0")
    void ohneBeete() {
        assertEquals(0, new Gardener("Ole").harvestDays(), "Ole hat kein Beet. harvestDays() muss 0 liefern. Fängst du mit int total = 0; an?");
    }

    @Test
    @DisplayName("harvestDays mit einem Beet: so viel wie das Beet")
    void einBeet() {
        voraussetzungen();
        Gardener mia = new Gardener("Mia");
        Bed herbs = new Bed("Kräuter", Plant.BASIL);
        herbs.plant(Plant.MINT);
        mia.addBed(herbs);
        assertEquals(90, mia.harvestDays(), "Mia hat ein Beet mit BASIL (30) und MINT (60). harvestDays() muss 90 liefern: das, was herbs.harvestDays() liefert.");
    }

    @Test
    @DisplayName("harvestDays mit drei Beeten: Summe über alle Beete")
    void dreiBeete() {
        voraussetzungen();
        Gardener mia = new Gardener("Mia");
        Bed herbs = new Bed("Kräuter", Plant.BASIL);
        herbs.plant(Plant.MINT);
        Bed veg = new Bed("Gemüse", Plant.TOMATO);
        veg.plant(Plant.CARROT);
        veg.plant(Plant.RADISH);
        Bed empty = new Bed("Brache");
        mia.addBed(herbs);
        mia.addBed(veg);
        mia.addBed(empty);
        assertEquals(270, mia.harvestDays(), "Mia hat drei Beete: Kräuter 30 + 60 = 90, Gemüse 80 + 75 + 25 = 180, Brache ohne Pflanzen 0. "
                + "harvestDays() muss 90 + 180 + 0 = 270 liefern. Zählst du in der Schleife über alle Beete bed.harvestDays() zu total dazu?");
    }

    @Test
    @DisplayName("harvestDays nach adopt: Beete, die über den Garten dazukamen, zählen mit")
    void nachAdopt() {
        voraussetzungen();
        Garden garden = new Garden();
        Gardener ole = new Gardener("Ole");
        Bed pumpkins = new Bed("Kürbis", Plant.PUMPKIN);
        Bed salad = new Bed("Salat", Plant.LETTUCE);
        garden.adopt(pumpkins, ole);
        garden.adopt(salad, ole);
        assertTrue(ole.getBeds().size() == 2, "Ole muss nach zwei adopt-Aufrufen zwei Beete haben (siehe die Tests zu adopt oben).");
        assertEquals(155, ole.harvestDays(), "Ole hat Kürbis (110) und Salat (45). harvestDays() muss 155 liefern.");
    }
}
