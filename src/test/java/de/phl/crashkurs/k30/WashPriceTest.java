package de.phl.crashkurs.k30;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Kapitel 30, Aufgaben 1 und 2: Hier schreibst du deine eigenen Tests für {@link WashPrice}.
 * Die Beschreibung der Methoden steht in WashPrice.java. Hol dir die Preise immer mit Laundry.create(), nie mit new.
 */
class WashPriceTest {

    private WashPrice prices;

    @BeforeEach
    void setUp() {
        prices = Laundry.create();
    }

    // TODO: Schreib hier deine Tests. Jeder Test ist eine Methode mit @Test darüber.
    //       Der Name beschreibt den Fall mit Unterstrichen, zum Beispiel three_kilos_cost_400_cents.
}
