package de.phl.crashkurs.k28;

import java.util.ArrayList;
import java.util.List;

/**
 * Kapitel 28: ein Theater. Es kennt seine Säle (Assoziation, die Säle kommen mit addHall von außen)
 * und hat ein Repertoire, das es selbst anlegt (Komposition).
 * Diese Datei ist fertig und bleibt unverändert.
 */
public class Theater {

    private String name;
    private List<Hall> halls = new ArrayList<>();
    private Repertoire repertoire = new Repertoire();

    public Theater(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addHall(Hall hall) {
        halls.add(hall);
    }

    public int countRows() {
        int sum = 0;
        for (Hall hall : halls) {
            sum = sum + hall.getRowCount();
        }
        return sum;
    }

    public Repertoire getRepertoire() {
        return repertoire;
    }
}
