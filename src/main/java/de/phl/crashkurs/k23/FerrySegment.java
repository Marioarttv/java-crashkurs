package de.phl.crashkurs.k23;

/**
 * Kapitel 23: eine Fährüberfahrt. Die Gruppe wartet auf die Fähre und fährt dann hinüber.
 * Diese Datei ist fertig und bleibt unverändert.
 */
public class FerrySegment extends Segment {

    private int waitMinutes;
    private int crossingMinutes;

    public FerrySegment(int waitMinutes, int crossingMinutes) {
        this.waitMinutes = waitMinutes;
        this.crossingMinutes = crossingMinutes;
    }

    public int getWaitMinutes() {
        return waitMinutes;
    }

    @Override
    public int minutes() {
        return waitMinutes + crossingMinutes;
    }
}
