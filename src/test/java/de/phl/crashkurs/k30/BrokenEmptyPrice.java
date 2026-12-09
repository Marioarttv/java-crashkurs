package de.phl.crashkurs.k30;

/** Absichtlich fehlerhaft, nur für den Prüftest: centsForLoads stürzt bei einem leeren Array ab (liest zuerst kilos[0]). */
class BrokenEmptyPrice extends StandardWashPrice {

    @Override
    public int[] centsForLoads(int[] kilos) {
        int[] prices = new int[kilos.length];
        prices[0] = cents(kilos[0]);
        for (int i = 1; i < kilos.length; i++) {
            prices[i] = cents(kilos[i]);
        }
        return prices;
    }
}
