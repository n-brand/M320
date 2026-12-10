public class Bank {

    private String name;

    public Bank(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Die Bank ruft die Konten auf und gibt den Betrag mit
    public void ueberweisen(Konto von, Konto nach, double betrag) {
        von.abheben(betrag);
        nach.einzahlen(betrag);
    }
}
