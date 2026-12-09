package de.phl.crashkurs.k28;

/**
 * Kapitel 28: ein Theaterstück mit Titel und Dauer in Minuten.
 * Zwei Stücke mit demselben Titel gelten als gleich (equals und hashCode wie in Kapitel 22).
 * Diese Datei ist fertig und bleibt unverändert.
 */
public class Play {

    private String title;
    private int minutes;

    public Play(String title, int minutes) {
        this.title = title;
        this.minutes = minutes;
    }

    public String getTitle() {
        return title;
    }

    public int getMinutes() {
        return minutes;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Play)) {
            return false;
        }
        Play other = (Play) o;
        return title.equals(other.title);
    }

    @Override
    public int hashCode() {
        return title.hashCode();
    }
}
