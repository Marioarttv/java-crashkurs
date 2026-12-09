package de.phl.crashkurs.k16;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ConcurrentModificationException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 16, Aufgabe 3: ChoreTimer.removeLongerThan")
class ChoreTimerTest {

    private static ChoreTimer timer(int... minutes) {
        ChoreTimer timer = new ChoreTimer();
        for (int m : minutes) {
            timer.add(m);
        }
        return timer;
    }

    private static int aussortieren(ChoreTimer timer, int limit) {
        try {
            return timer.removeLongerThan(limit);
        } catch (ConcurrentModificationException e) {
            fail("removeLongerThan bricht mit einer ConcurrentModificationException ab. Löschst du in einer for-each-Schleife? Nimm einen Iterator und it.remove().");
        } catch (IndexOutOfBoundsException e) {
            fail("removeLongerThan bricht ab: " + e + ". Rufst du minutes.remove(duration) mit einem int auf? Dann löscht Java das Fach mit dieser Nummer, nicht die Zahl. Nimm it.remove().");
        }
        return 0;
    }

    @Test
    @DisplayName("Zwei lange Aufgaben direkt hintereinander")
    void hintereinander() {
        ChoreTimer timer = timer(10, 45, 60, 5, 30);
        int sum = aussortieren(timer, 25);
        assertEquals(Arrays.asList(10, 5), timer.getMinutes(), "Alle Aufgaben über 25 Minuten müssen weg: 45, 60 und 30. 45 und 60 stehen hintereinander. Bleibt eine stehen, überspringt deine Schleife ein Element.");
        assertEquals(135, sum, "Entfernt sind 45 + 60 + 30 = 135 Minuten. Gibst du die Summe der entfernten Minuten zurück?");
    }

    @Test
    @DisplayName("Genau limit Minuten bleibt")
    void grenze() {
        ChoreTimer timer = timer(25, 26, 24);
        int sum = aussortieren(timer, 25);
        assertEquals(Arrays.asList(25, 24), timer.getMinutes(), "Nur Aufgaben, die länger als 25 Minuten dauern, fallen weg. Genau 25 bleibt: Nimm >, nicht >=.");
        assertEquals(26, sum, "Entfernt ist nur die 26.");
    }

    @Test
    @DisplayName("Kleine Zahlen: remove(int) löscht ein Fach, nicht die Zahl")
    void kleineZahlen() {
        ChoreTimer timer = timer(3, 1, 2, 0);
        int sum = aussortieren(timer, 1);
        assertEquals(Arrays.asList(1, 0), timer.getMinutes(), "Über 1 Minute dauern nur die 3 und die 2. "
                + "Stehen falsche Zahlen in der Liste? minutes.remove(3) löscht das Fach mit der Nummer 3, nicht die Zahl 3. Nimm it.remove().");
        assertEquals(5, sum, "Entfernt sind 3 + 2 = 5 Minuten.");
    }

    @Test
    @DisplayName("Nichts zu lang: Liste bleibt, Summe 0")
    void nichts() {
        ChoreTimer timer = timer(10, 20);
        int sum = aussortieren(timer, 60);
        assertEquals(Arrays.asList(10, 20), timer.getMinutes(), "Keine Aufgabe dauert länger als 60 Minuten. Die Liste bleibt, wie sie war.");
        assertEquals(0, sum, "Nichts entfernt, also ist die Summe 0.");
    }

    @Test
    @DisplayName("Alles zu lang: Liste leer")
    void alles() {
        ChoreTimer timer = timer(40, 50);
        int sum = aussortieren(timer, 30);
        assertEquals(Arrays.asList(), timer.getMinutes(), "Beide Aufgaben dauern länger als 30 Minuten. Die Liste ist danach leer.");
        assertEquals(90, sum, "Entfernt sind 40 + 50 = 90 Minuten.");
    }
}
