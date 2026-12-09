package de.phl.crashkurs.k31;

/** Die richtige Fassung des Takts. Deine Tests müssen mit ihr grün sein. Diese Datei bleibt unverändert. */
class StandardHintTimer implements HintTimer {

    @Override
    public int hintsAvailable(int minutes) {
        if (minutes < 0 || minutes > 60) {
            throw new IllegalArgumentException("Ein Spiel dauert 0 bis 60 Minuten, nicht " + minutes);
        }
        if (minutes < 10) {
            return 0;
        }
        return 1 + (minutes - 10) / 15;
    }
}
