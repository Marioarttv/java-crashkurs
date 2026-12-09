package de.phl.crashkurs.k20;

/**
 * Kapitel 20: die Pflanzen im Gemeinschaftsgarten.
 * Jede Pflanze braucht eine feste Zahl von Tagen bis zur Ernte. Die Zahl steht schon in Klammern hinter jedem Wert.
 * Aufgabe 1: Schreib das Attribut, den Rumpf des Konstruktors und den Rumpf von getDays.
 * Die Werte und die Methodenköpfe bleiben unverändert.
 */
public enum Plant {
    RADISH(25),
    BASIL(30),
    LETTUCE(45),
    MINT(60),
    CARROT(75),
    TOMATO(80),
    PUMPKIN(110);

    // TODO: Aufgabe 1: Schreib hier das Attribut days (Tage bis zur Ernte, ganze Zahl, private).

    private Plant(int days) {
        // TODO: Aufgabe 1: Speichere den Parameter days im Attribut days. Die Zeile darüber bleibt unverändert.
    }

    /**
     * Kapitel 20, Aufgabe 1: Tage von der Aussaat bis zur Ernte.
     *
     * @return die Zahl in Klammern hinter dem Wert, zum Beispiel 80 bei TOMATO
     */
    public int getDays() {
        // TODO: Aufgabe 1: Gib das Attribut days zurück. Die Zeile darüber bleibt unverändert.
        return 0;
    }
}
