package de.phl.crashkurs.k31;

/** Absichtlich fehlerhaft, nur für den Prüftest: Jeder Hinweis kommt eine Minute zu spät (falsch genau bei 10, 25, 40 und 55). */
class BrokenBorderTimer implements HintTimer {

    @Override
    public int hintsAvailable(int minutes) {
        if (minutes < 0 || minutes > 60) {
            throw new IllegalArgumentException("Ein Spiel dauert 0 bis 60 Minuten, nicht " + minutes);
        }
        if (minutes <= 10) {
            return 0;
        }
        return 1 + (minutes - 11) / 15;
    }
}
