package de.phl.crashkurs.k19;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 19, Aufgabe 3: Elevator.travelSeconds mit Javadoc")
class TravelTest {

    private static final Path DATEI = Path.of("src/main/java/de/phl/crashkurs/k19/Elevator.java");

    @Test
    @DisplayName("4 Sekunden je Stockwerk, nach oben und nach unten")
    void werte() {
        Elevator lift = new Elevator(-2, 8);
        assertEquals(12, lift.travelSeconds(3), "Vom Erdgeschoss in Stockwerk 3 sind es 3 Stockwerke, also 3 * 4 = 12 Sekunden.");
        assertEquals(8, lift.travelSeconds(-2), "Vom Erdgeschoss in Stockwerk -2 sind es 2 Stockwerke, also 8 Sekunden. "
                + "Kommt etwas Negatives heraus? Der Abstand ist immer positiv: Math.abs(...).");
        lift.goTo(5);
        assertEquals(12, lift.travelSeconds(2), "Von Stockwerk 5 in Stockwerk 2 sind es 3 Stockwerke, also 12 Sekunden. Rechnest du vom aktuellen Stockwerk aus?");
        assertEquals(0, lift.travelSeconds(5), "Der Aufzug steht schon in Stockwerk 5. Die Fahrt dauert 0 Sekunden.");
    }

    @Test
    @DisplayName("Eine Abfrage ändert nichts")
    void aendertNichts() {
        Elevator lift = new Elevator(-2, 8);
        lift.goTo(1);
        assertEquals(28, lift.travelSeconds(8), "Von Stockwerk 1 in Stockwerk 8 sind es 7 Stockwerke, also 28 Sekunden.");
        assertEquals(1, lift.getFloor(), "travelSeconds ist eine Abfrage. Der Aufzug muss in Stockwerk 1 bleiben.");
        lift.openDoors();
        assertEquals(4, lift.travelSeconds(0), "Auch bei offener Tür rechnet travelSeconds: Von 1 nach 0 sind es 4 Sekunden.");
        assertTrue(lift.isOpen(), "travelSeconds darf die Tür nicht schließen. Eine Abfrage ändert nichts.");
    }

    @Test
    @DisplayName("Ein Ziel, das es nicht gibt: IllegalArgumentException")
    void ungueltig() {
        Elevator lift = new Elevator(-2, 8);
        assertEquals(20, lift.travelSeconds(5), "Vom Erdgeschoss in Stockwerk 5 sind es 20 Sekunden.");
        assertThrows(IllegalArgumentException.class, () -> lift.travelSeconds(9),
                "Stockwerk 9 gibt es nicht. travelSeconds muss eine IllegalArgumentException werfen, wie goTo.");
        assertThrows(IllegalArgumentException.class, () -> lift.travelSeconds(-3),
                "Stockwerk -3 gibt es nicht. travelSeconds muss eine IllegalArgumentException werfen.");
    }

    @Test
    @DisplayName("Direkt über travelSeconds steht ein Javadoc mit @param, @return und @throws")
    void javadoc() throws IOException {
        if (!Files.exists(DATEI)) {
            fail("Die Datei Elevator.java wurde nicht gefunden. Starte den Test im Projektordner.");
        }
        String code = Files.readString(DATEI, StandardCharsets.UTF_8);
        Matcher kopf = Pattern.compile("public\\s+int\\s+travelSeconds\\s*\\(").matcher(code);
        if (!kopf.find()) {
            fail("Der Methodenkopf public int travelSeconds(int target) fehlt. Er bleibt unverändert.");
        }
        String davor = code.substring(0, kopf.start()).stripTrailing();
        if (!davor.endsWith("*/")) {
            fail("Direkt über public int travelSeconds(int target) steht kein Kommentar, der mit */ endet. "
                    + "Schreib den Javadoc-Kommentar unmittelbar über den Methodenkopf, ohne Code dazwischen.");
        }
        int start = davor.lastIndexOf("/*");
        String kommentar = davor.substring(start);
        if (!kommentar.startsWith("/**")) {
            fail("Der Kommentar über travelSeconds beginnt mit /* statt mit /**. Nur /** … */ ist ein Javadoc-Kommentar.");
        }
        assertTrue(Pattern.compile("@param\\s+target\\b").matcher(kommentar).find(),
                "Im Javadoc über travelSeconds fehlt @param target. Hinter @param steht der Name des Parameters, dann seine Beschreibung.");
        assertTrue(kommentar.contains("@return"), "Im Javadoc über travelSeconds fehlt @return. Beschreib dort, was die Methode zurückgibt.");
        assertTrue(Pattern.compile("@throws\\s+IllegalArgumentException\\b").matcher(kommentar).find(),
                "Im Javadoc über travelSeconds fehlt @throws IllegalArgumentException. Beschreib dort, wann die Methode die Exception wirft.");
    }
}
