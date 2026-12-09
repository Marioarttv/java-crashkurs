package de.phl.crashkurs.k30;

/** Absichtlich fehlerhaft, nur für den Prüftest: rechnet mit 8 Cent pro Minute statt 1/12 Euro, also um wenige Cent zu wenig. */
class BrokenCentsDryer extends StandardDryer {

    @Override
    public double euros(int minutes) {
        if (minutes <= 0) {
            throw new IllegalArgumentException("Der Trockner läuft mindestens 1 Minute, nicht " + minutes);
        }
        return minutes * 0.08;
    }
}
