package de.phl.crashkurs.k26;

/**
 * Kapitel 26: eine Regel, die einen Betrag in eine andere Währung umrechnet.
 * Ein funktionales Interface: genau eine abstrakte Methode. Diese Datei ist fertig und bleibt unverändert.
 */
@FunctionalInterface
public interface Converter {

    /**
     * Rechnet einen Betrag um.
     *
     * @param amount der Betrag in Euro
     * @return der Betrag in der anderen Währung
     */
    double convert(double amount);
}
