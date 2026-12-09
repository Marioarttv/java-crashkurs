package de.phl.crashkurs.k31;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 31, Aufgabe 1: CodeLock.digitsOf und CodeLock.opens")
class CodeLockTest {

    private static final String HINWEIS = "Uhr 7, Tür 3, Kiste 0 und Bild 5";

    @Test
    @DisplayName("digitsOf holt die Ziffern in ihrer Reihenfolge")
    void ziffern() {
        String hinweis = "Ziffern vergleichst du als Zeichen: c >= '0' && c <= '9' (mit einfachen Anführungszeichen). "
                + "Jede Ziffer hängst du hinten an einen Text an, der leer beginnt.";
        assertEquals("7305", CodeLock.digitsOf(HINWEIS), "Aus \"" + HINWEIS + "\" kommen die Ziffern 7, 3, 0 und 5. " + hinweis);
        assertEquals("12", CodeLock.digitsOf("Zimmer 12"), "Aus \"Zimmer 12\" kommt \"12\": Zwei Ziffern hintereinander bleiben beide. " + hinweis);
        assertEquals("09", CodeLock.digitsOf("0 Fenster, 9 Bücher"), "Aus \"0 Fenster, 9 Bücher\" kommt \"09\". Auch die 0 und die 9 sind Ziffern: "
                + "Benutzt du <= '9' und >= '0', nicht < und >?");
    }

    @Test
    @DisplayName("digitsOf ohne Ziffer liefert einen leeren Text")
    void ohneZiffer() {
        assertEquals("", CodeLock.digitsOf("Schau unter den Teppich"),
                "Im Hinweis steht keine Ziffer. Dann ist das Ergebnis \"\" (ein leerer Text), nicht null. Fang mit String digits = \"\"; an.");
    }

    @Test
    @DisplayName("Der richtige Hinweis öffnet das Schloss")
    void oeffnet() {
        CodeLock lock = new CodeLock("7305");
        assertTrue(lock.opens(HINWEIS), "Die Ziffern aus \"" + HINWEIS + "\" sind 7305, der Code ist 7305. "
                + "Vergleichst du die beiden Texte mit equals? Mit == vergleicht Java bei Texten nur, ob es dasselbe Objekt ist (Kapitel 14).");
        assertTrue(new CodeLock("12").opens("Zimmer 12"), "Der Hinweis \"Zimmer 12\" öffnet ein Schloss mit dem Code 12.");
    }

    @Test
    @DisplayName("Andere Ziffern oder eine andere Reihenfolge öffnen nicht")
    void falscheZiffern() {
        CodeLock lock = new CodeLock("7305");
        assertTrue(lock.opens(HINWEIS), "Zuerst muss der richtige Hinweis öffnen, siehe den Test „Der richtige Hinweis öffnet das Schloss“.");
        assertFalse(lock.opens("Bild 5, Uhr 7, Tür 3, Kiste 0"), "Die Ziffern 5730 sind nicht der Code 7305. Die Reihenfolge zählt.");
        assertFalse(lock.opens("Uhr 7, Tür 3"), "Die Ziffern 73 sind nur der Anfang des Codes 7305. Das reicht nicht.");
        assertFalse(lock.opens("Uhr 7, Tür 3, Kiste 0, Bild 5 und Vase 8"), "Die Ziffern 73058 sind mehr als der Code 7305. Das öffnet nicht.");
    }

    @Test
    @DisplayName("Ohne Hinweis (null) oder mit leerem Text bleibt das Schloss zu")
    void nullUndLeer() {
        CodeLock lock = new CodeLock("7305");
        assertTrue(lock.opens(HINWEIS), "Zuerst muss der richtige Hinweis öffnen, siehe den Test „Der richtige Hinweis öffnet das Schloss“.");
        try {
            assertFalse(lock.opens(null), "Ohne Hinweis (null) bleibt das Schloss zu.");
            assertFalse(lock.opens(""), "Ein leerer Hinweis öffnet nie.");
        } catch (NullPointerException e) {
            fail("opens(null) bricht mit einer NullPointerException ab. Prüf ganz am Anfang von opens, ob clue null ist, "
                    + "und erst danach, ob er leer ist (Kapitel 15). Dann gibst du sofort false zurück.");
        }
    }
}
