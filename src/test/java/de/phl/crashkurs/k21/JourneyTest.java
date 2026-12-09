package de.phl.crashkurs.k21;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Kapitel 21, Aufgabe 1: Journey unveränderlich")
class JourneyTest {

    private static List<String> halte(String... namen) {
        return new ArrayList<>(List.of(namen));
    }

    @Test
    @DisplayName("Alle Attribute sind private und final")
    void alleFinal() {
        int anzahl = 0;
        for (Field f : Journey.class.getDeclaredFields()) {
            if (Modifier.isStatic(f.getModifiers())) {
                continue;
            }
            anzahl++;
            assertTrue(Modifier.isPrivate(f.getModifiers()), "Das Attribut " + f.getName() + " muss private sein.");
            assertTrue(Modifier.isFinal(f.getModifiers()), "Das Attribut " + f.getName() + " muss final sein: private final … So kann es nach dem Konstruktor niemand mehr ändern.");
        }
        assertEquals(3, anzahl, "Journey soll genau die drei Attribute start, destination und stops haben.");
    }

    @Test
    @DisplayName("Liste des Aufrufers nach dem Konstruktor ändern: Journey bleibt gleich")
    void kopieImKonstruktor() {
        List<String> stops = halte("Fulda", "Erfurt");
        Journey trip = new Journey("Stuttgart", "Berlin", stops);
        stops.add("Halle");
        stops.set(0, "Kassel");
        assertEquals(2, trip.stopCount(), "Nach new Journey(…) hat der Aufrufer seine Liste geändert. Die Verbindung muss trotzdem 2 Halte behalten. "
                + "Speicherst du im Konstruktor eine Kopie: this.stops = new ArrayList<>(stops); ?");
        assertEquals(List.of("Fulda", "Erfurt"), trip.getStops(), "Die Halte der Verbindung müssen Fulda und Erfurt bleiben, auch wenn der Aufrufer seine Liste ändert.");
    }

    @Test
    @DisplayName("Zurückgegebene Liste ändern: Journey bleibt gleich")
    void kopieImGetter() {
        Journey trip = new Journey("Stuttgart", "Berlin", halte("Fulda", "Erfurt"));
        List<String> geholt = trip.getStops();
        try {
            geholt.add("Halle");
            geholt.remove("Fulda");
        } catch (UnsupportedOperationException e) {
            // eine Liste, die sich nicht ändern lässt, schützt die Verbindung auch
        }
        assertEquals(2, trip.stopCount(), "Jemand hat die Liste aus getStops() geändert. Die Verbindung muss trotzdem 2 Halte behalten. "
                + "Gibst du in getStops() eine Kopie zurück: return new ArrayList<>(stops); ?");
        assertEquals(List.of("Fulda", "Erfurt"), trip.getStops(), "Die Halte der Verbindung müssen Fulda und Erfurt bleiben, auch wenn jemand die zurückgegebene Liste ändert.");
    }

    @Test
    @DisplayName("Start, Ziel, Halte und erster Halt stimmen weiter")
    void werte() {
        List<String> stops = halte("Würzburg");
        Journey trip = new Journey("Frankfurt", "Nürnberg", stops);
        stops.clear();
        assertEquals("Frankfurt", trip.getStart(), "getStart() muss den Start aus dem Konstruktor liefern.");
        assertEquals("Nürnberg", trip.getDestination(), "getDestination() muss das Ziel aus dem Konstruktor liefern.");
        assertEquals(List.of("Würzburg"), trip.getStops(), "Der Aufrufer hat seine Liste geleert. Die Verbindung muss ihren Halt Würzburg behalten.");
        assertEquals("Würzburg", trip.firstStop().orElse("kein Halt"), "firstStop() muss Würzburg liefern, auch nachdem der Aufrufer seine Liste geleert hat.");
    }
}
