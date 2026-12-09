package de.phl.crashkurs.k30;

/** Absichtlich fehlerhaft, nur für den Prüftest: needsLargeMachine liefert nur bei genau 11 Kilo true, mitten in der großen Stufe false. */
class BrokenLargeFlag extends StandardWashPrice {

    @Override
    public boolean needsLargeMachine(int kilos) {
        return kilos == 11;
    }
}
