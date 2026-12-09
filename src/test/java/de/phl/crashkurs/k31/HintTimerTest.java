package de.phl.crashkurs.k31;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Kapitel 31, Aufgabe 5: Hier schreibst du deine eigenen Tests für {@link HintTimer}.
 * Die Beschreibung steht in HintTimer.java. Hol dir den Takt immer mit GameMaster.hintTimer(), nie mit new.
 */
class HintTimerTest {

    private HintTimer timer;

    @BeforeEach
    void setUp() {
        timer = GameMaster.hintTimer();
    }

    // TODO: Schreib hier deine Tests. Jeder Test ist eine Methode mit @Test darüber.
    //       Der Name beschreibt den Fall mit Unterstrichen, zum Beispiel seventeen_minutes_give_one_hint.
}
