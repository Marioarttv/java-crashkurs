package de.phl.crashkurs.k31;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 31, Aufgabe 2: Inventory.roomOf und Inventory.countIn")
class InventoryTest {

    /** Ein Inventar mit fünf Funden aus zwei Räumen. */
    private static Inventory inventar() {
        Inventory inv = new Inventory();
        inv.found("Lupe", "Labor");
        inv.found("Schlüssel", "Dachboden");
        inv.found("Kompass", "Labor");
        inv.found("Landkarte", "Dachboden");
        inv.found("Taschenlampe", "Labor");
        return inv;
    }

    /** Derselbe Text als neues Objekt, so wie er etwa aus einer Eingabe käme. */
    private static String neu(String text) {
        return new String(text);
    }

    @Test
    @DisplayName("roomOf findet den Raum eines Gegenstands")
    void gefunden() {
        Inventory inv = inventar();
        Optional<String> raum = inv.roomOf("Schlüssel");
        assertNotNull(raum, "roomOf gibt nie null zurück, sondern immer eine Hülle (Optional, Kapitel 21).");
        assertEquals(Optional.of("Dachboden"), raum, "Der Schlüssel lag auf dem Dachboden. Erwartet ist eine Hülle mit diesem Raum: Optional.of(...).");
        assertEquals(Optional.of("Labor"), inv.roomOf(neu("Kompass")), "Der Kompass lag im Labor.");
    }

    @Test
    @DisplayName("roomOf liefert eine leere Hülle für einen Gegenstand, der nicht im Inventar steht")
    void nichtGefunden() {
        Inventory inv = inventar();
        assertEquals(Optional.of("Labor"), inv.roomOf("Lupe"), "Zuerst muss roomOf einen vorhandenen Gegenstand finden: Die Lupe lag im Labor.");
        Optional<String> raum;
        try {
            raum = inv.roomOf("Seil");
        } catch (NullPointerException e) {
            fail("roomOf(\"Seil\") bricht mit einer NullPointerException ab. Das Seil steht nicht im Inventar, places.get liefert dann null, "
                    + "und Optional.of(null) ist verboten. Prüf zuerst mit containsKey, ob der Gegenstand drin ist, sonst gib Optional.empty() zurück.");
            return;
        }
        assertNotNull(raum, "Für einen Gegenstand, der fehlt, gibt roomOf eine leere Hülle zurück: Optional.empty(), nicht null.");
        assertEquals(Optional.empty(), raum, "Das Seil steht nicht im Inventar. Erwartet ist Optional.empty().");
    }

    @Test
    @DisplayName("countIn zählt die Funde eines Raums")
    void zaehlen() {
        Inventory inv = inventar();
        assertEquals(3, inv.countIn(neu("Labor")), "Im Labor lagen Lupe, Kompass und Taschenlampe. "
                + "Gehst du alle Schlüssel mit keySet() durch und vergleichst den Raum mit equals, nicht mit ==?");
        assertEquals(2, inv.countIn(neu("Dachboden")), "Auf dem Dachboden lagen Schlüssel und Landkarte.");
    }

    @Test
    @DisplayName("countIn liefert 0 für einen Raum ohne Fund")
    void leererRaum() {
        Inventory inv = inventar();
        assertEquals(0, inv.countIn("Keller"), "Im Keller wurde nichts gefunden. Der Zähler beginnt bei 0.");
        assertEquals(0, new Inventory().countIn("Labor"), "In einem leeren Inventar ist jeder Raum ohne Fund.");
    }
}
