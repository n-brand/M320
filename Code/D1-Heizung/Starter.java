public class Starter {

    public static void main(String[] args) {
        Zentrale zentrale = new Zentrale();
        zentrale.raumHinzufuegen(new Raum("Wohnzimmer", 21));
        zentrale.raumHinzufuegen(new Raum("Schlafzimmer", 17));
        zentrale.raumHinzufuegen(new Raum("Bad", 23));

        System.out.println("--- Ausgangslage ---");
        zentrale.alleAusgeben();

        // Der Zustand des Wohnzimmers aendert sich ueber die Zentrale
        System.out.println("\n--- Wohnzimmer auf 24 Grad ---");
        zentrale.setTemperatur("Wohnzimmer", 24);
        zentrale.alleAusgeben();

        // Kapselung: ein zu hoher Wert wird begrenzt
        System.out.println("\n--- Schlafzimmer auf 99 Grad (wird auf MAX begrenzt) ---");
        zentrale.setTemperatur("Schlafzimmer", 99);
        zentrale.alleAusgeben();

        System.out.println("\n--- Alle Raeume auf 19 Grad ---");
        zentrale.alleSetzen(19);
        zentrale.alleAusgeben();

        System.out.println("\nUnbekannter Raum: " + zentrale.setTemperatur("Keller", 18));
    }
}
