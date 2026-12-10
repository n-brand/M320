public class Heizung {

    // private: nur ueber getter und setter erreichbar
    private int temperatur;

    public Heizung(int temperatur) {
        this.temperatur = temperatur;
    }

    public int getTemperatur() {
        return temperatur;
    }

    public void setTemperatur(int temperatur) {
        this.temperatur = temperatur;
    }
}
