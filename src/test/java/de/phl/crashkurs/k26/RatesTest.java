package de.phl.crashkurs.k26;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("Kapitel 26, Aufgabe 1: Rates.toFrancs und Rates.withFee")
class RatesTest {

    private static Converter regel(Converter c, String methode) {
        assertNotNull(c, methode + " gibt noch null zurück. Ersetz return null; durch return und ein Lambda, zum Beispiel return a -> …;");
        return c;
    }

    @Test
    @DisplayName("toFrancs: 100 Euro sind 94 Franken, 50 Euro 47")
    void franken() {
        Converter c = regel(Rates.toFrancs(), "toFrancs()");
        assertEquals(94.0, c.convert(100), 0.0001, "100 Euro mal 0.94 sind 94 Franken. Gibt dein Lambda a * FRANCS_PER_EURO zurück?");
        assertEquals(47.0, c.convert(50), 0.0001, "50 Euro mal 0.94 sind 47 Franken.");
        assertEquals(0.0, c.convert(0), 0.0001, "0 Euro sind 0 Franken.");
    }

    @Test
    @DisplayName("toFrancs: jeder Aufruf liefert eine Regel, die gleich rechnet")
    void frankenZweimal() {
        Converter a = regel(Rates.toFrancs(), "toFrancs()");
        Converter b = regel(Rates.toFrancs(), "toFrancs()");
        assertEquals(a.convert(12.5), b.convert(12.5), 0.0001, "Zwei Regeln aus toFrancs() müssen gleich rechnen.");
        assertEquals(11.75, a.convert(12.5), 0.0001, "12.5 Euro mal 0.94 sind 11.75 Franken.");
    }

    @Test
    @DisplayName("withFee(2): aus 100 werden 102, aus 50 werden 51")
    void zweiProzent() {
        Converter c = regel(Rates.withFee(2), "withFee(2)");
        assertEquals(102.0, c.convert(100), 0.0001, "2 Prozent Gebühr auf 100 Euro: 100 * (1 + 2 / 100) = 102. Rechnet dein Lambda a * (1 + percent / 100)?");
        assertEquals(51.0, c.convert(50), 0.0001, "2 Prozent Gebühr auf 50 Euro: 51.");
    }

    @Test
    @DisplayName("withFee(1.5): aus 200 werden 203")
    void kommaProzent() {
        Converter c = regel(Rates.withFee(1.5), "withFee(1.5)");
        assertEquals(203.0, c.convert(200), 0.0001, "1.5 Prozent Gebühr auf 200 Euro: 200 * (1 + 1.5 / 100) = 203.");
        assertEquals(10.15, c.convert(10), 0.0001, "1.5 Prozent Gebühr auf 10 Euro: 10.15.");
    }

    @Test
    @DisplayName("withFee(0): Der Betrag bleibt; zwei Regeln merken sich ihre eigene Gebühr")
    void jedeRegelMerktSich() {
        Converter ohne = regel(Rates.withFee(0), "withFee(0)");
        Converter zehn = regel(Rates.withFee(10), "withFee(10)");
        assertEquals(80.0, ohne.convert(80), 0.0001, "0 Prozent Gebühr: Der Betrag bleibt 80.");
        assertEquals(88.0, zehn.convert(80), 0.0001, "10 Prozent Gebühr auf 80 Euro: 88. Jede Regel merkt sich ihr eigenes percent.");
        assertEquals(80.0, ohne.convert(80), 0.0001, "Die Regel aus withFee(0) muss bei 0 Prozent bleiben, auch nachdem withFee(10) eine zweite Regel gebaut hat.");
    }
}
