package de.phl.crashkurs.k30;

/** Absichtlich fehlerhaft, nur für den Prüftest: centsForLoads schreibt die Preise in umgekehrter Reihenfolge ins Ergebnis. */
class BrokenOrderPrice extends StandardWashPrice {

    @Override
    public int[] centsForLoads(int[] kilos) {
        int[] prices = new int[kilos.length];
        for (int i = 0; i < kilos.length; i++) {
            prices[kilos.length - 1 - i] = cents(kilos[i]);
        }
        return prices;
    }
}
