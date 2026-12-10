public class Starter {

    public static void main(String[] args) {
        // Objekte erzeugen
        Raum wohnzimmer = new Raum("Wohnzimmer", 21);
        Raum bad = new Raum("Bad", 23);

        System.out.println(wohnzimmer.getName() + ": " + wohnzimmer.getTemperatur());
        System.out.println(bad.getName() + ": " + bad.getTemperatur());

        // Objekte kommunizieren: Raum ruft Heizung auf, der Zustand aendert sich
        wohnzimmer.setTemperatur(24);
        System.out.println(wohnzimmer.getName() + " nach Aenderung: " + wohnzimmer.getTemperatur());

        // int ist ein primitiver Datentyp, Raum und String sind komplexe Datentypen
        int neu = 19;
        String raumName = bad.getName();
        bad.setTemperatur(neu);
        System.out.println(raumName + " nach Aenderung: " + bad.getTemperatur());
    }
}
