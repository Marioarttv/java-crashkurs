package de.phl.crashkurs.k31;

import java.util.function.Supplier;

/**
 * Kapitel 31, Aufgabe 5: die Spielleitung. Sie liefert den Takt für die Hinweise.
 * Diese Datei ist fertig und bleibt unverändert. Hol dir den Takt in deinen Tests immer hier, nie mit new.
 */
public final class GameMaster {

    // Der Prüftest des Kurses setzt hier für einen Durchlauf eine absichtlich fehlerhafte Fassung ein.
    static Supplier<HintTimer> timerFactory = () -> new StandardHintTimer();

    private GameMaster() {
    }

    /** @return der Takt für die Hinweise */
    public static HintTimer hintTimer() {
        return timerFactory.get();
    }
}
