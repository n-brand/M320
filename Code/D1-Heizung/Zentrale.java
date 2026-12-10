import java.util.ArrayList;

/** Die Zentrale regelt die Heizungen aller Raeume von einer Stelle aus. */
public class Zentrale {

    private final ArrayList<Raum> raeume = new ArrayList<>();

    public void raumHinzufuegen(Raum raum) {
        raeume.add(raum);
    }

    /** Sucht einen Raum anhand des Namens. Gibt null zurueck, wenn es keinen gibt. */
    public Raum findeRaum(String name) {
        for (Raum raum : raeume) {
            if (raum.getName().equals(name)) {
                return raum;
            }
        }
        return null;
    }

    public boolean setTemperatur(String raumName, int temperatur) {
        Raum raum = findeRaum(raumName);
        if (raum == null) {
            return false;
        }
        raum.setTemperatur(temperatur);
        return true;
    }

    public void alleSetzen(int temperatur) {
        for (Raum raum : raeume) {
            raum.setTemperatur(temperatur);
        }
    }

    public void alleAusgeben() {
        for (Raum raum : raeume) {
            System.out.println("  " + raum.getName() + ": " + raum.getTemperatur() + " Grad");
        }
    }
}
