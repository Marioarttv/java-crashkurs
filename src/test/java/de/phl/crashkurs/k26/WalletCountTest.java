package de.phl.crashkurs.k26;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Kapitel 26, Aufgabe 3: Wallet.countIf und countLarge")
class WalletCountTest {

    private static final Path DATEI = Path.of("src/main/java/de/phl/crashkurs/k26/Wallet.java");

    /** Rumpf einer Methode aus Wallet.java, ohne Kommentare. */
    private static String rumpf(String kopf) throws IOException {
        String text = Files.readString(DATEI, StandardCharsets.UTF_8).replaceAll("(?s)/\\*.*?\\*/", "").replaceAll("//[^\\n]*", "");
        int start = text.indexOf(kopf);
        assertTrue(start >= 0, "In Wallet.java fehlt die Zeile " + kopf + ". Methodenköpfe bleiben unverändert.");
        int ende = text.indexOf("\n    public ", start + kopf.length());
        return ende < 0 ? text.substring(start) : text.substring(start, ende);
    }

    @Test
    @DisplayName("countIf mit Lambdas: zählt genau die passenden Ausgaben")
    void zaehlen() {
        Wallet w = new Wallet(List.of(12.5, 40.0, 7.25, 60.0, 20.0), 30);
        assertEquals(2, w.countIf(a -> a > 30), "Von 12.5, 40.0, 7.25, 60.0, 20.0 sind zwei größer als 30. Rufst du für jede Ausgabe rule.test(…) auf und zählst bei true?");
        assertEquals(2, w.countIf(a -> a < 15), "Zwei Ausgaben sind kleiner als 15.");
        assertEquals(5, w.countIf(a -> a > 0), "Alle fünf Ausgaben sind größer als 0.");
        assertEquals(0, w.countIf(a -> a > 100), "Keine Ausgabe ist größer als 100.");
    }

    @Test
    @DisplayName("countIf mit der Methodenreferenz wallet::isLarge")
    void zaehlenMitReferenz() {
        Wallet w = new Wallet(List.of(12.5, 40.0, 7.25, 60.0), 20);
        assertEquals(2, w.countIf(w::isLarge), "Mit der Grenze 20 sind 40.0 und 60.0 groß: countIf(w::isLarge) muss 2 liefern.");
    }

    @Test
    @DisplayName("countLarge: zwei verschiedene Grenzen, die Grenze selbst zählt nicht")
    void gross() {
        List<Double> ausgaben = List.of(12.5, 40.0, 7.25, 60.0, 20.0);
        assertEquals(2, new Wallet(ausgaben, 30).countLarge(), "Grenze 30: 40.0 und 60.0 sind groß. countLarge() muss 2 liefern.");
        assertEquals(3, new Wallet(ausgaben, 15).countLarge(), "Grenze 15: 40.0, 60.0 und 20.0 sind groß. countLarge() muss 3 liefern.");
        assertEquals(1, new Wallet(ausgaben, 40).countLarge(), "Grenze 40: Nur 60.0 ist größer als 40. 40.0 selbst zählt nicht. countLarge() muss 1 liefern.");
    }

    @Test
    @DisplayName("countLarge ruft countIf(this::isLarge) auf")
    void benutztReferenz() throws IOException {
        String r = rumpf("public int countLarge()");
        assertTrue(r.matches("(?s).*countIf\\s*\\(\\s*this\\s*::\\s*isLarge\\s*\\).*"), "Schreib in countLarge keine eigene Schleife. Ruf countIf mit der Methodenreferenz auf: return countIf(this::isLarge);");
    }
}
