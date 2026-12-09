package de.phl.crashkurs.k30;

import java.util.function.Supplier;

/**
 * Kapitel 30: liefert die Preise und den Trockner des Waschsalons. Diese Datei ist fertig und bleibt unverändert.
 * Hol dir die Objekte in deinen Tests immer hier, nie mit new.
 */
public final class Laundry {

    // Der Prüftest des Kurses setzt hier für einen Durchlauf eine absichtlich fehlerhafte Fassung ein.
    static Supplier<WashPrice> washFactory = () -> new StandardWashPrice();
    static Supplier<Dryer> dryerFactory = () -> new StandardDryer();

    private Laundry() {
    }

    /** @return die Preise des Waschsalons */
    public static WashPrice create() {
        return washFactory.get();
    }

    /** @return ein Trockner des Waschsalons */
    public static Dryer dryer() {
        return dryerFactory.get();
    }
}
