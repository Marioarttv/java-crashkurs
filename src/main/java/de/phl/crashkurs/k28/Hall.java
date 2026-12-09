package de.phl.crashkurs.k28;

import java.util.ArrayList;
import java.util.List;

/**
 * Kapitel 28: ein Saal mit seinen Reihen. Der Saal ist das Ganze, die Reihen sind seine Teile (Komposition):
 * Der Konstruktor baut sie selbst, eine Reihe je Zahl im Array seatsPerRow, nummeriert ab 1.
 * Diese Datei ist fertig und bleibt unverändert. Sie zeigt dir, wie ein Ganzes seine Teile baut (Aufgabe 1).
 */
public class Hall {

    private String name;
    private List<Row> rows = new ArrayList<>();

    public Hall(String name, int[] seatsPerRow) {
        this.name = name;
        int number = 1;
        for (int count : seatsPerRow) {
            rows.add(new Row(number, count));
            number++;
        }
    }

    public String getName() {
        return name;
    }

    public int getRowCount() {
        return rows.size();
    }
}
