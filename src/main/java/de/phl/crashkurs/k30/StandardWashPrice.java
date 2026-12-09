package de.phl.crashkurs.k30;

/** Die richtige Fassung der Preise. Deine Tests müssen mit ihr grün sein. Diese Datei bleibt unverändert. */
class StandardWashPrice implements WashPrice {

    @Override
    public int cents(int kilos) {
        if (kilos <= 0) {
            throw new IllegalArgumentException("Eine Ladung wiegt mindestens 1 Kilo, nicht " + kilos);
        }
        if (kilos <= 6) {
            return 400;
        }
        if (kilos <= 10) {
            return 600;
        }
        return 900;
    }

    @Override
    public boolean needsLargeMachine(int kilos) {
        return kilos >= 11;
    }

    @Override
    public int[] centsForLoads(int[] kilos) {
        int[] prices = new int[kilos.length];
        for (int i = 0; i < kilos.length; i++) {
            prices[i] = cents(kilos[i]);
        }
        return prices;
    }
}
