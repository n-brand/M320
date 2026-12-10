/** Ein Raum im Haus. Jeder Raum hat genau eine eigene Heizung. */
public class Raum {

    private final String name;
    private final Heizung heizung;

    public Raum(String name, int startTemperatur) {
        this.name = name;
        this.heizung = new Heizung(startTemperatur);
    }

    public String getName() {
        return name;
    }

    public int getTemperatur() {
        return heizung.getTemperatur();
    }

    /** Der Raum leitet die Aenderung an seine Heizung weiter. */
    public void setTemperatur(int temperatur) {
        heizung.setTemperatur(temperatur);
    }
}
