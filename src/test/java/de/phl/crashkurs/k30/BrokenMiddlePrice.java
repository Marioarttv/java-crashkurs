package de.phl.crashkurs.k30;

/** Absichtlich fehlerhaft, nur für den Prüftest: Preis in der mittleren Stufe falsch (650 statt 600 Cent). */
class BrokenMiddlePrice extends StandardWashPrice {

    @Override
    public int cents(int kilos) {
        int price = super.cents(kilos);
        if (price == 600) {
            return 650;
        }
        return price;
    }
}
