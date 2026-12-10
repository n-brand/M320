/**
 * Eine Heizung mit Soll-Temperatur.
 * Die Temperatur ist private und wird nur ueber setTemperatur() geaendert,
 * damit nur sinnvolle Werte gespeichert werden.
 */
public class Heizung {

    public static final int MIN = 5;
    public static final int MAX = 30;

    private int temperatur;

    public Heizung(int temperatur) {
        setTemperatur(temperatur);
    }

    public int getTemperatur() {
        return temperatur;
    }

    /** Setzt die Temperatur. Werte ausserhalb von MIN und MAX werden begrenzt. */
    public void setTemperatur(int neu) {
        if (neu < MIN) {
            temperatur = MIN;
        } else if (neu > MAX) {
            temperatur = MAX;
        } else {
            temperatur = neu;
        }
    }
}
