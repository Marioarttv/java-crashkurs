package de.phl.crashkurs.k31;

/** Absichtlich fehlerhaft, nur für den Prüftest: In der Stufe von Minute 40 bis 54 kommen 2 statt 3 Hinweise. */
class BrokenMiddleTimer extends StandardHintTimer {

    @Override
    public int hintsAvailable(int minutes) {
        int hints = super.hintsAvailable(minutes);
        if (hints == 3) {
            return 2;
        }
        return hints;
    }
}
