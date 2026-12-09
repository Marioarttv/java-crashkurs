package de.phl.crashkurs.k23;

/**
 * Kapitel 23: ein ebener Weg. Die Gruppe schafft 80 Meter in der Minute.
 * Diese Datei ist fertig und bleibt unverändert.
 */
public class FlatSegment extends Segment {

    private int meters;

    public FlatSegment(int meters) {
        this.meters = meters;
    }

    @Override
    public int minutes() {
        return meters / 80;
    }
}
