package de.phl.crashkurs.k27;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/** Hilfen für die Tests von Kapitel 27. Diese Datei ist fertig und bleibt unverändert. */
final class K27Pruefung {

    private K27Pruefung() {
    }

    /** Eine Saison aus Spielen. Die Liste ist veränderlich, damit ein Test merkt, wenn eine Methode sie ändert. */
    static Season saison(Match... matches) {
        return new Season(new ArrayList<>(Arrays.asList(matches)));
    }

    /** Die Spiele als Text, um nach einem Aufruf zu prüfen, dass die Saison unverändert ist. */
    static List<String> alsText(Season season) {
        List<String> texte = new ArrayList<>();
        for (Match m : season.getMatches()) {
            texte.add(m.toString());
        }
        return texte;
    }

    /** Prüft, dass der Rumpf der Methode in Season.java einen Stream benutzt (matches.stream()). Texte in Anführungszeichen und Kommentare zählen nicht. */
    static void benutztStream(String methode) {
        String text;
        try {
            text = Files.readString(Path.of("src/main/java/de/phl/crashkurs/k27/Season.java"), StandardCharsets.UTF_8);
        } catch (IOException e) {
            fail("Season.java lässt sich nicht lesen: " + e.getMessage());
            return;
        }
        text = text.replaceAll("\"(?:[^\"\\\\]|\\\\.)*\"", "\"\"").replaceAll("(?s)/\\*.*?\\*/", "").replaceAll("//[^\\n]*", "");
        int kopf = text.indexOf(" " + methode + "(");
        if (kopf < 0) {
            fail("In Season.java fehlt die Methode " + methode + ". Ihr Methodenkopf bleibt unverändert.");
        }
        int start = text.indexOf('{', kopf);
        int tiefe = 0;
        int ende = start;
        for (int i = start; i < text.length(); i++) {
            if (text.charAt(i) == '{') {
                tiefe++;
            } else if (text.charAt(i) == '}') {
                tiefe--;
                if (tiefe == 0) {
                    ende = i;
                    break;
                }
            }
        }
        String rumpf = text.substring(start, ende);
        assertTrue(rumpf.matches("(?s).*\\bmatches\\s*\\.\\s*stream\\s*\\(\\s*\\).*"),
                "Löse " + methode + " mit einem Stream: Fang mit matches.stream() an und häng die Stationen mit Punkt an. "
                        + "Eine Schleife rechnet zwar auch richtig, aber in diesem Kapitel übst du Streams.");
    }
}
