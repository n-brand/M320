public class Raum {

    private String name;
    private Heizung heizung;

    public Raum(String name, int temperatur) {
        this.name = name;
        this.heizung = new Heizung(temperatur);
    }

    public String getName() {
        return name;
    }

    public int getTemperatur() {
        return heizung.getTemperatur();
    }

    // Der Raum ruft die Heizung auf und gibt die neue Temperatur mit
    public void setTemperatur(int temperatur) {
        heizung.setTemperatur(temperatur);
    }
}
