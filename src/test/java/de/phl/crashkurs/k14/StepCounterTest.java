package de.phl.crashkurs.k14;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Kapitel 14, Aufgabe 1: StepCounter.add und total")
class StepCounterTest {

    @Test
    @DisplayName("Eine neue Uhr hat 0 Schritte")
    void neu() {
        StepCounter watch = new StepCounter();
        assertEquals(0L, watch.total(), "Eine neue Uhr hat noch keine Schritte gezählt. total() muss 0 liefern. Gibst du das Attribut zurück?");
    }

    @Test
    @DisplayName("Drei Tage zusammenzählen")
    void dreiTage() {
        StepCounter watch = new StepCounter();
        watch.add(8000);
        watch.add(12500);
        watch.add(4321);
        assertEquals(24821L, watch.total(), "8000 + 12500 + 4321 = 24821. Zählt add die Schritte zur Summe dazu, statt sie zu ersetzen?");
    }

    @Test
    @DisplayName("Über 2,2 Milliarden: die Summe bleibt richtig")
    void ueberMilliarden() {
        StepCounter watch = new StepCounter();
        watch.add(1500000000);
        watch.add(900000000);
        assertEquals(2400000000L, watch.total(), "1500000000 + 900000000 = 2400000000. Ist die Summe negativ oder zu klein? "
                + "Dann passt sie nicht in den Typ deines Attributs (Überlauf). Nimm long statt int.");
    }

    @Test
    @DisplayName("Zweimal Integer.MAX_VALUE")
    void zweimalMax() {
        StepCounter watch = new StepCounter();
        watch.add(Integer.MAX_VALUE);
        watch.add(Integer.MAX_VALUE);
        assertEquals(4294967294L, watch.total(), "2147483647 + 2147483647 = 4294967294. Mit einem int-Attribut kommt -2 heraus (Überlauf). Nimm long.");
    }

    @Test
    @DisplayName("Viele Tage über viele Jahre")
    void vieleJahre() {
        StepCounter watch = new StepCounter();
        for (int day = 0; day < 250; day++) {
            watch.add(10000000);
        }
        assertEquals(2500000000L, watch.total(), "250 mal 10000000 Schritte sind 2500000000. Ist die Summe falsch, passt sie nicht in den Typ deines Attributs.");
    }

    @Test
    @DisplayName("Zwei Uhren zählen getrennt")
    void zweiUhren() {
        StepCounter mine = new StepCounter();
        StepCounter yours = new StepCounter();
        mine.add(5000);
        yours.add(7000);
        assertEquals(5000L, mine.total(), "Jede Uhr hat ihre eigene Summe. Steht vor deinem Attribut static? Dann teilen sich alle Uhren eine Summe (Kapitel 6).");
        assertEquals(7000L, yours.total(), "Jede Uhr hat ihre eigene Summe. Steht vor deinem Attribut static? Dann teilen sich alle Uhren eine Summe (Kapitel 6).");
    }
}
