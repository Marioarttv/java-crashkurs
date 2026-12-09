package de.phl.crashkurs.k26;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Kapitel 26, Aufgabe 2: Wallet.convertAll")
class WalletConvertTest {

    private static final Path DATEI = Path.of("src/main/java/de/phl/crashkurs/k26/Wallet.java");

    /** Rumpf einer Methode aus Wallet.java, ohne Kommentare. */
    private static String rumpf(String kopf) throws IOException {
        String text = Files.readString(DATEI, StandardCharsets.UTF_8).replaceAll("(?s)/\\*.*?\\*/", "").replaceAll("//[^\\n]*", "");
        int start = text.indexOf(kopf);
        assertTrue(start >= 0, "In Wallet.java fehlt die Zeile " + kopf + ". Methodenköpfe bleiben unverändert.");
        int ende = text.indexOf("\n    public ", start + kopf.length());
        return ende < 0 ? text.substring(start) : text.substring(start, ende);
    }

    /** Rundet auf Cent, damit Kommazahlen wie 20.599999 als 20.6 gelten. */
    private static List<Double> runde(List<Double> werte) {
        List<Double> r = new ArrayList<>();
        for (double x : werte) {
            r.add(Math.round(x * 100) / 100.0);
        }
        return r;
    }

    @Test
    @DisplayName("convertAll mit einem Faktor: jede Ausgabe umgerechnet, Reihenfolge bleibt")
    void umrechnen() {
        Wallet w = new Wallet(List.of(10.0, 40.0, 2.5), 30);
        List<Double> neu = w.convertAll(a -> a * 11);
        assertEquals(List.of(110.0, 440.0, 27.5), runde(neu), "convertAll(a -> a * 11) muss jede Ausgabe mal 11 nehmen, in derselben Reihenfolge. "
                + "Fügst du für jede Ausgabe c.convert(e) in die neue Liste ein?");
    }

    @Test
    @DisplayName("convertAll mit zwei weiteren Regeln: aufschlagen und abziehen")
    void andereRegeln() {
        Wallet w = new Wallet(List.of(100.0, 20.0), 50);
        assertEquals(List.of(103.0, 20.6), runde(w.convertAll(a -> a * 1.03)), "convertAll(a -> a * 1.03): aus 100 wird 103, aus 20 wird 20.6.");
        assertEquals(List.of(95.0, 15.0), runde(w.convertAll(a -> a - 5)), "convertAll(a -> a - 5): aus 100 wird 95, aus 20 wird 15.");
    }

    @Test
    @DisplayName("convertAll ändert die Ausgaben selbst nicht")
    void alteBleiben() {
        Wallet w = new Wallet(List.of(10.0, 40.0), 30);
        List<Double> neu = w.convertAll(a -> a * 2);
        assertEquals(List.of(20.0, 80.0), runde(neu), "convertAll(a -> a * 2) muss [20.0, 80.0] liefern.");
        assertEquals(List.of(10.0, 40.0), w.getExpenses(), "Nach convertAll müssen die Ausgaben der Kasse unverändert 10.0 und 40.0 sein. Schreib die Ergebnisse in eine neue Liste.");
    }

    @Test
    @DisplayName("convertAll mit leerer Kasse: leere Liste")
    void leer() {
        Wallet w = new Wallet(List.of(), 30);
        List<Double> neu = w.convertAll(a -> a * 2);
        assertEquals(List.of(), neu, "Eine leere Kasse ergibt eine leere Liste.");
        Wallet voll = new Wallet(List.of(1.0), 30);
        assertEquals(1, voll.convertAll(a -> a * 2).size(), "Eine Kasse mit einer Ausgabe ergibt eine Liste mit einem Betrag.");
    }

    @Test
    @DisplayName("convertAll benutzt forEach mit einem Lambda")
    void benutztForEach() throws IOException {
        String r = rumpf("public List<Double> convertAll(Converter c)");
        assertTrue(r.matches("(?s).*\\.\\s*forEach\\s*\\(.*->.*"), "Lass die Ausgaben mit forEach und einem Lambda durchlaufen, zum Beispiel expenses.forEach(e -> …);");
    }
}
