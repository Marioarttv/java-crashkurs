package de.phl.crashkurs.k30;

/** Absichtlich fehlerhaft, nur für den Prüftest: wirft bei 0 Minuten keine Exception, sondern liefert 0.0. */
class BrokenZeroDryer extends StandardDryer {

    @Override
    public double euros(int minutes) {
        if (minutes < 0) {
            throw new IllegalArgumentException("Der Trockner läuft mindestens 1 Minute, nicht " + minutes);
        }
        return minutes / 12.0;
    }
}
