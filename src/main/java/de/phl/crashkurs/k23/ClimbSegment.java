package de.phl.crashkurs.k23;

/**
 * Kapitel 23: ein Anstieg. Zur Strecke (80 Meter in der Minute) kommt eine Minute je 5 Höhenmeter.
 * Diese Datei ist fertig und bleibt unverändert.
 */
public class ClimbSegment extends Segment {

    private int meters;
    private int ascent;

    public ClimbSegment(int meters, int ascent) {
        this.meters = meters;
        this.ascent = ascent;
    }

    @Override
    public int minutes() {
        return meters / 80 + ascent / 5;
    }
}
