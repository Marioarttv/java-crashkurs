package de.phl.crashkurs.k31;

/** Absichtlich fehlerhaft, nur für den Prüftest: keine Exception bei ungültigen Minuten. */
class BrokenNoExceptionTimer implements HintTimer {

    @Override
    public int hintsAvailable(int minutes) {
        if (minutes < 10) {
            return 0;
        }
        return Math.min(4, 1 + (minutes - 10) / 15);
    }
}
