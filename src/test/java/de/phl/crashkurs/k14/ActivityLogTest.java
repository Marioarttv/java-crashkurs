package de.phl.crashkurs.k14;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@DisplayName("Kapitel 14, Aufgabe 3: ActivityLog.average und daysAtLeast")
class ActivityLogTest {

    private static final double TOLERANZ = 0.000001;

    private static ActivityLog log(int... steps) {
        ActivityLog log = new ActivityLog();
        for (int s : steps) {
            log.addDay(s);
        }
        return log;
    }

    @Test
    @DisplayName("Durchschnitt von drei Tagen mit Nachkommastellen")
    void durchschnittDreiTage() {
        assertEquals(7833.333333, log(7000, 8000, 8500).average(), 0.001, "(7000 + 8000 + 8500) / 3 = 7833.333… "
                + "Kommt 7833.0 heraus? Dann teilst du zwei ganze Zahlen. Mach eine der beiden Zahlen zu einem double, bevor du teilst.");
    }

    @Test
    @DisplayName("Durchschnitt mit .5")
    void durchschnittHalb() {
        assertEquals(9500.5, log(9000, 10001).average(), TOLERANZ, "(9000 + 10001) / 2 = 9500.5. Kommt 9500.0 heraus? "
                + "Dann wird ganzzahlig geteilt. Ein Cast wie (double) (sum / days.size()) kommt zu spät: Die Nachkommastellen sind dann schon weg.");
    }

    @Test
    @DisplayName("Ein einziger Tag")
    void einTag() {
        assertEquals(10000.0, log(10000).average(), TOLERANZ, "Bei einem einzigen Tag ist der Durchschnitt genau die Zahl dieses Tages.");
    }

    @Test
    @DisplayName("Ohne Tage ist der Durchschnitt 0.0, kein Absturz und kein NaN")
    void leer() {
        double average = log().average();
        assertFalse(Double.isNaN(average), "Bei leerer Liste kommt NaN heraus (0.0 geteilt durch 0). Prüf zuerst, ob die Liste leer ist (days.size() == 0), und gib dann 0.0 zurück.");
        assertEquals(0.0, average, TOLERANZ, "Bei leerer Liste muss average() 0.0 liefern.");
    }

    @Test
    @DisplayName("Tage mit mindestens 8000 Schritten, 8000 zählt mit")
    void zielGrenze() {
        assertEquals(2, log(7999, 8000, 12000, 3000).daysAtLeast(8000), "Zwei Tage haben mindestens 8000 Schritte: 8000 und 12000. "
                + "Kommt 1 heraus? Dann zählt genau 8000 bei dir nicht mit. „Mindestens“ heißt >=.");
    }

    @Test
    @DisplayName("Kein Tag, alle Tage, leere Liste")
    void zielAndere() {
        assertEquals(0, log(5000, 6000).daysAtLeast(10000), "Kein Tag hat 10000 Schritte erreicht.");
        assertEquals(3, log(5000, 6000, 0).daysAtLeast(0), "Mit dem Ziel 0 zählen alle drei Tage.");
        assertEquals(0, log().daysAtLeast(8000), "Ohne Tage gibt es auch keine Tage mit erreichtem Ziel: 0.");
    }
}
