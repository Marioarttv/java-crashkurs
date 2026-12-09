package de.phl.crashkurs.k15;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 15, Aufgabe 3: PickupCode.create und masked")
class PickupCodeTest {

    @Test
    @DisplayName("2000 Codes: jeder hat genau sechs Ziffern und liegt von 100000 bis 999999")
    void sechsstellig() {
        for (int i = 0; i < 2000; i++) {
            String code = PickupCode.create();
            assertTrue(code != null && code.length() == 6, "Jeder Code muss genau sechs Zeichen lang sein. Bekommen: \"" + code + "\". "
                    + "Liegt deine Zahl immer von 100000 bis 999999? Die kleinste Zahl muss 100000 sein, nicht 0.");
            int number = 0;
            try {
                number = Integer.parseInt(code);
            } catch (NumberFormatException e) {
                fail("Der Code \"" + code + "\" besteht nicht nur aus Ziffern.");
            }
            assertTrue(number >= 100000 && number <= 999999, "Der Code " + code + " liegt nicht von 100000 bis 999999.");
        }
    }

    @Test
    @DisplayName("Die Codes sind verschieden")
    void zufaellig() {
        Set<String> verschieden = new HashSet<>();
        for (int i = 0; i < 200; i++) {
            verschieden.add(PickupCode.create());
        }
        assertTrue(verschieden.size() > 150, "Von 200 Codes waren nur " + verschieden.size() + " verschieden. Rufst du Math.random() bei jedem Aufruf neu auf? "
                + "Steht der Cast (int) vor Math.random() allein, ist das Ergebnis immer 0. Klammere (Math.random() * 900000).");
    }

    @Test
    @DisplayName("Kleinster und größter Code sind möglich")
    void grenzen() {
        int kleinste = 999999;
        int groesste = 0;
        for (int i = 0; i < 20000; i++) {
            int n = Integer.parseInt(PickupCode.create());
            kleinste = Math.min(kleinste, n);
            groesste = Math.max(groesste, n);
        }
        assertTrue(kleinste < 110000, "In 20000 Codes war keiner unter 110000. Beginnt dein Bereich bei 100000?");
        assertTrue(groesste > 990000, "In 20000 Codes war keiner über 990000. Reicht dein Bereich bis 999999? Für 900000 mögliche Zahlen nimmst du Math.random() * 900000.");
    }

    @Test
    @DisplayName("Sechs Zeichen: vier Sternchen, dann die letzten zwei")
    void maskeSechs() {
        assertEquals("****20", PickupCode.masked("483920"), "Bei sechs Zeichen sind es vier Sternchen und die letzten zwei Zeichen.");
    }

    @Test
    @DisplayName("Andere Längen: die Zahl der Sternchen hängt von der Länge ab")
    void maskeAndere() {
        assertEquals("**51", PickupCode.masked("7351"), "Bei vier Zeichen sind es zwei Sternchen. Rechnest du die Zahl der Sternchen aus code.length() aus?");
        assertEquals("*99", PickupCode.masked("599"), "Bei drei Zeichen ist es ein Sternchen.");
        assertEquals("42", PickupCode.masked("42"), "Bei zwei Zeichen gibt es kein Sternchen. Die beiden Zeichen bleiben sichtbar.");
        assertEquals("********AB", PickupCode.masked("XYZ12345AB"), "Bei zehn Zeichen sind es acht Sternchen, dann \"AB\".");
    }
}
