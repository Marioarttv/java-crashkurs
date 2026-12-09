package de.phl.crashkurs.k16;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Kapitel 16, Aufgaben 1 und 2: ChoreList")
class ChoreListTest {

    private static ChoreList plan(String... chores) {
        ChoreList plan = new ChoreList();
        for (String c : chores) {
            plan.add(c);
        }
        return plan;
    }

    @Nested
    @DisplayName("Aufgabe 1: addUrgent")
    class AddUrgent {

        @Test
        @DisplayName("Eine neue Aufgabe kommt an den Anfang")
        void vorn() {
            ChoreList plan = plan("Bad putzen", "Flur saugen");
            plan.addUrgent("Müll rausbringen");
            assertEquals(Arrays.asList("Müll rausbringen", "Bad putzen", "Flur saugen"), plan.getChores(),
                    "Die dringende Aufgabe muss an Platz 0 stehen, die anderen rücken nach. Benutzt du add(0, chore)?");
        }

        @Test
        @DisplayName("Eine Aufgabe, die schon im Plan steht, kommt nicht doppelt hinein")
        void keineDoppelten() {
            ChoreList plan = plan("Bad putzen", "Flur saugen");
            plan.addUrgent("Abwasch");
            plan.addUrgent("Flur saugen");
            plan.addUrgent("Abwasch");
            assertEquals(Arrays.asList("Abwasch", "Bad putzen", "Flur saugen"), plan.getChores(),
                    "\"Flur saugen\" stand schon im Plan, \"Abwasch\" nach dem ersten Aufruf auch. Dann darf nichts passieren. Prüfst du vorher mit contains?");
        }

        @Test
        @DisplayName("In einen leeren Plan")
        void leer() {
            ChoreList plan = plan();
            plan.addUrgent("Fenster putzen");
            assertEquals(Arrays.asList("Fenster putzen"), plan.getChores(), "In einen leeren Plan kommt die Aufgabe als einzige.");
        }
    }

    @Nested
    @DisplayName("Aufgabe 1: forPerson")
    class ForPerson {

        private List<String> teil(ChoreList plan, int first) {
            List<String> mine = null;
            try {
                mine = plan.forPerson(first);
            } catch (IndexOutOfBoundsException e) {
                fail("forPerson(" + first + ") fragt nach einem Platz, den es nicht gibt: " + e.getMessage() + ". Die Bedingung der Schleife muss i < chores.size() sein, nicht <=.");
            }
            assertNotNull(mine, "forPerson muss eine Liste zurückgeben, nicht null. Leg mit new ArrayList<>() eine neue Liste an.");
            return mine;
        }

        @Test
        @DisplayName("Ungerade Länge: Platz 0, 2, 4 und Platz 1, 3")
        void ungerade() {
            ChoreList plan = plan("Abwasch", "Bad putzen", "Flur saugen", "Küche wischen", "Müll rausbringen");
            assertEquals(Arrays.asList("Abwasch", "Flur saugen", "Müll rausbringen"), teil(plan, 0),
                    "forPerson(0) liefert die Plätze 0, 2 und 4. Zählt deine Schleife in Zweierschritten (i = i + 2)?");
            assertEquals(Arrays.asList("Bad putzen", "Küche wischen"), teil(plan, 1),
                    "forPerson(1) liefert die Plätze 1 und 3. Beginnt deine Schleife bei first?");
        }

        @Test
        @DisplayName("Gerade Länge: Platz 0, 2 und Platz 1, 3")
        void gerade() {
            ChoreList plan = plan("Abwasch", "Bad putzen", "Flur saugen", "Küche wischen");
            assertEquals(Arrays.asList("Abwasch", "Flur saugen"), teil(plan, 0), "forPerson(0) liefert die Plätze 0 und 2.");
            assertEquals(Arrays.asList("Bad putzen", "Küche wischen"), teil(plan, 1), "forPerson(1) liefert die Plätze 1 und 3.");
        }

        @Test
        @DisplayName("Leerer Plan und ein einziger Eintrag")
        void kurz() {
            assertEquals(Arrays.asList(), teil(plan(), 0), "Ein leerer Plan ergibt eine leere Liste.");
            assertEquals(Arrays.asList(), teil(plan(), 1), "Ein leerer Plan ergibt eine leere Liste.");
            assertEquals(Arrays.asList("Abwasch"), teil(plan("Abwasch"), 0), "Bei einem einzigen Eintrag bekommt Person 0 ihn.");
            assertEquals(Arrays.asList(), teil(plan("Abwasch"), 1), "Bei einem einzigen Eintrag bekommt Person 1 nichts.");
        }

        @Test
        @DisplayName("Der Plan selbst bleibt unverändert")
        void planBleibt() {
            ChoreList plan = plan("Abwasch", "Bad putzen", "Flur saugen");
            List<String> mine = teil(plan, 0);
            assertEquals(Arrays.asList("Abwasch", "Bad putzen", "Flur saugen"), plan.getChores(), "forPerson darf den Plan nicht verändern.");
            mine.add("Extra");
            assertEquals(3, plan.getChores().size(), "forPerson muss eine neue Liste zurückgeben, nicht den Plan selbst. Leg mit new ArrayList<>() eine neue an.");
        }
    }

    @Nested
    @DisplayName("Aufgabe 2: removeDone")
    class RemoveDone {

        private void streiche(ChoreList plan, List<String> done) {
            try {
                plan.removeDone(done);
            } catch (ConcurrentModificationException e) {
                fail("removeDone bricht mit einer ConcurrentModificationException ab. Löschst du in einer for-each-Schleife mit chores.remove? Nimm einen Iterator und it.remove().");
            }
        }

        @Test
        @DisplayName("Zwei erledigte direkt hintereinander")
        void hintereinander() {
            ChoreList plan = plan("Abwasch", "Bad putzen", "Flur saugen", "Küche wischen", "Müll rausbringen");
            streiche(plan, new ArrayList<>(Arrays.asList("Bad putzen", "Flur saugen")));
            assertEquals(Arrays.asList("Abwasch", "Küche wischen", "Müll rausbringen"), plan.getChores(),
                    "\"Bad putzen\" und \"Flur saugen\" stehen direkt hintereinander. Bleibt eins stehen? Eine Schleife mit Index überspringt nach remove(i) das nächste Element. Nimm einen Iterator.");
        }

        @Test
        @DisplayName("Erledigte am Anfang und am Ende")
        void raender() {
            ChoreList plan = plan("Abwasch", "Bad putzen", "Flur saugen", "Müll rausbringen");
            streiche(plan, new ArrayList<>(Arrays.asList("Müll rausbringen", "Abwasch")));
            assertEquals(Arrays.asList("Bad putzen", "Flur saugen"), plan.getChores(), "Die erste und die letzte Aufgabe sind erledigt und müssen weg.");
        }

        @Test
        @DisplayName("Eine Aufgabe, die mehrmals im Plan steht, fällt ganz weg")
        void mehrmals() {
            ChoreList plan = plan("Bad putzen", "Abwasch", "Flur saugen", "Abwasch");
            streiche(plan, new ArrayList<>(Arrays.asList("Abwasch")));
            assertEquals(Arrays.asList("Bad putzen", "Flur saugen"), plan.getChores(),
                    "\"Abwasch\" steht zweimal im Plan, beide Einträge müssen weg. chores.remove(\"Abwasch\") entfernt nur den ersten. Geh mit einem Iterator durch den Plan.");
        }

        @Test
        @DisplayName("Erledigtes, das nicht im Plan steht, ändert nichts am Rest")
        void nichtImPlan() {
            ChoreList plan = plan("Abwasch", "Bad putzen", "Flur saugen");
            streiche(plan, new ArrayList<>(Arrays.asList("Fenster putzen", "Bad putzen")));
            assertEquals(Arrays.asList("Abwasch", "Flur saugen"), plan.getChores(), "Nur \"Bad putzen\" steht im Plan und fällt weg. \"Fenster putzen\" stört nicht.");
        }
    }
}
