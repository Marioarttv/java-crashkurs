package de.phl.crashkurs.k30;

/** Die richtige Fassung des Trockners. Deine Tests müssen mit ihr grün sein. Diese Datei bleibt unverändert. */
class StandardDryer implements Dryer {

    @Override
    public double euros(int minutes) {
        if (minutes <= 0) {
            throw new IllegalArgumentException("Der Trockner läuft mindestens 1 Minute, nicht " + minutes);
        }
        return minutes / 12.0;
    }
}
