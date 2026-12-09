package de.phl.crashkurs.k30;

/** Absichtlich fehlerhaft, nur für den Prüftest: < statt <= an der Grenze zwischen mittlerer und großer Stufe, 10 Kilo kosten 900 statt 600 Cent. */
class BrokenBoundaryPrice extends StandardWashPrice {

    @Override
    public int cents(int kilos) {
        if (kilos <= 0) {
            throw new IllegalArgumentException("Eine Ladung wiegt mindestens 1 Kilo, nicht " + kilos);
        }
        if (kilos <= 6) {
            return 400;
        }
        if (kilos < 10) {
            return 600;
        }
        return 900;
    }
}
