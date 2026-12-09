package de.phl.crashkurs.k17;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 17, Aufgabe 3: PrintQueue.printAll")
class PrintAllTest {

    private static final String ENDLOS = "printAll wird nicht fertig: Deine Schleife endet nie. Nimmst du in jedem Durchgang einen Auftrag mit poll() aus der Schlange, "
            + "auch einen Entwurf? peek() schaut nur und nimmt nichts weg.";

    /** Baut eine Schlange mit diesen Aufträgen. Dafür muss submit aus Aufgabe 1 stimmen. */
    private static PrintQueue schlange(String... files) {
        PrintQueue queue = new PrintQueue();
        for (String f : files) {
            queue.submit(f);
        }
        if (queue.waiting() != files.length) {
            fail("Löse zuerst Aufgabe 1: Nach " + files.length + " Aufrufen von submit warten " + queue.waiting() + " Aufträge. printAll braucht ein submit, das funktioniert.");
        }
        return queue;
    }

    /** Ruft printAll auf, bricht nach zwei Sekunden ab und meldet Exceptions auf Deutsch. */
    private static List<String> alles(PrintQueue queue) {
        AtomicReference<List<String>> ergebnis = new AtomicReference<>();
        AtomicBoolean zuVoll = new AtomicBoolean();
        try {
            assertTimeoutPreemptively(Duration.ofSeconds(2), () -> {
                try {
                    ergebnis.set(queue.printAll());
                } catch (OutOfMemoryError e) {
                    zuVoll.set(true);
                }
            }, ENDLOS);
        } catch (RuntimeException e) {
            return fail("printAll bricht mit einer Exception ab: " + e + ". Läuft eine for-each-Schleife über die Schlange, während du sie mit poll() leerst? "
                    + "Nimm eine while-Schleife mit !jobs.isEmpty().");
        }
        if (zuVoll.get()) {
            return fail(ENDLOS + " Dabei wächst deine Liste, bis der Speicher voll ist.");
        }
        return ergebnis.get();
    }

    @Test
    @DisplayName("Alle Aufträge in der Reihenfolge, in der sie kamen; danach ist die Schlange leer")
    void reihenfolge() {
        PrintQueue queue = schlange("hausarbeit.pdf", "flyer.pdf", "plakat.pdf");
        List<String> printed = alles(queue);
        assertEquals(List.of("hausarbeit.pdf", "flyer.pdf", "plakat.pdf"), printed,
                "printAll muss alle drei Aufträge zurückgeben, in der Reihenfolge, in der sie kamen.");
        assertEquals(0, queue.waiting(), "Nach printAll darf kein Auftrag mehr warten. Nimm jeden Auftrag mit poll() aus der Schlange.");
    }

    @Test
    @DisplayName("Fünf Aufträge: Alle werden gedruckt, keiner bleibt übrig")
    void fuenf() {
        PrintQueue queue = schlange("a.pdf", "b.pdf", "c.pdf", "d.pdf", "e.pdf");
        List<String> printed = alles(queue);
        assertEquals(List.of("a.pdf", "b.pdf", "c.pdf", "d.pdf", "e.pdf"), printed,
                "Bei fünf Aufträgen müssen alle fünf gedruckt werden. Fehlen welche? Eine for-Schleife mit i < jobs.size() hört zu früh auf, "
                        + "denn die Schlange wird bei jedem poll() kürzer. Frag stattdessen in einer while-Schleife, ob sie leer ist.");
        assertEquals(0, queue.waiting(), "Nach printAll darf kein Auftrag mehr warten.");
    }

    @Test
    @DisplayName("Entwürfe werden nicht gedruckt, verlassen aber die Schlange")
    void entwuerfe() {
        PrintQueue queue = schlange("entwurf-flyer.pdf", "flyer.pdf", "plakat.pdf", "entwurf2.pdf");
        List<String> printed = alles(queue);
        assertEquals(List.of("flyer.pdf", "plakat.pdf"), printed,
                "Aufträge, deren Name mit \"entwurf\" beginnt, kommen nicht in die Liste. Frag mit startsWith(\"entwurf\").");
        assertEquals(0, queue.waiting(), "Auch Entwürfe müssen die Schlange verlassen. Nach printAll darf kein Auftrag mehr warten.");
    }

    @Test
    @DisplayName("Zwei Entwürfe direkt hintereinander")
    void zweiEntwuerfe() {
        PrintQueue queue = schlange("flyer.pdf", "entwurf-a.pdf", "entwurf-b.pdf", "plakat.pdf");
        assertEquals(List.of("flyer.pdf", "plakat.pdf"), alles(queue),
                "Zwei Entwürfe stehen direkt hintereinander. Beide dürfen nicht in die Liste, und plakat.pdf danach muss gedruckt werden.");
        assertEquals(0, queue.waiting(), "Nach printAll darf kein Auftrag mehr warten.");
    }

    @Test
    @DisplayName("Nur der Anfang zählt: flyer-entwurf.pdf wird gedruckt")
    void nurDerAnfang() {
        PrintQueue queue = schlange("flyer-entwurf.pdf", "entwurf.pdf", "plakat.pdf");
        assertEquals(List.of("flyer-entwurf.pdf", "plakat.pdf"), alles(queue),
                "flyer-entwurf.pdf beginnt nicht mit \"entwurf\", das Wort steht nur weiter hinten. Dieser Auftrag wird gedruckt. "
                        + "Nimmst du contains statt startsWith?");
    }

    @Test
    @DisplayName("Ein zweiter Aufruf findet nichts mehr und liefert eine leere Liste")
    void zweiterAufruf() {
        PrintQueue queue = schlange("flyer.pdf");
        assertEquals(List.of("flyer.pdf"), alles(queue), "Der erste Aufruf muss flyer.pdf drucken.");
        assertEquals(List.of(), alles(queue), "Beim zweiten Aufruf wartet nichts mehr. printAll muss eine leere Liste zurückgeben.");
    }
}
