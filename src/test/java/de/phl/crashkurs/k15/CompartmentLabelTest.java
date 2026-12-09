package de.phl.crashkurs.k15;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Kapitel 15, Aufgabe 2: CompartmentLabel.text")
class CompartmentLabelTest {

    @Test
    @DisplayName("Fach 7, 850 g: 07|0850|Yilmaz")
    void beispiel() {
        assertEquals("07|0850|Yilmaz", CompartmentLabel.text("Yilmaz", 7, 850), "Fachnummer zweistellig, Gewicht vierstellig, jeweils mit führenden Nullen, dann der Name. "
                + "Mit %02d wird aus 7 die 07, mit %04d aus 850 die 0850.");
    }

    @Test
    @DisplayName("Zweistelliges Fach, Gewicht über 1000 g")
    void grossesPaket() {
        assertEquals("12|2300|Berg", CompartmentLabel.text("Berg", 12, 2300), "Hier sind beide Zahlen schon lang genug, es kommen keine Nullen davor.");
    }

    @Test
    @DisplayName("Sehr leichtes Paket: 45 g wird 0045")
    void leicht() {
        assertEquals("03|0045|Novak", CompartmentLabel.text("Novak", 3, 45), "45 Gramm werden vierstellig: 0045. Fach 3 wird 03.");
    }

    @Test
    @DisplayName("Reihenfolge der Felder: Fach, Gewicht, Name")
    void reihenfolge() {
        assertEquals("10|1000|Schmitt-Lange", CompartmentLabel.text("Schmitt-Lange", 10, 1000), "Die Reihenfolge ist immer: Fachnummer, Gewicht, Name. "
                + "Die Werte nach dem Formattext setzt Java der Reihe nach in die Formatangaben ein.");
        assertEquals("01|0000|Ay", CompartmentLabel.text("Ay", 1, 0), "Fach 1 wird 01, 0 Gramm werden 0000.");
    }
}
