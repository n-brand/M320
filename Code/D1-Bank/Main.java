public class Main {

    public static void main(String[] args) {
        // Objekte erzeugen
        Bank bank = new Bank("Beispielbank");
        Konto anna = new Konto("Anna", 500.0);
        Konto ben = new Konto("Ben", 120.0);

        System.out.println(bank.getName());
        System.out.println("Anna: " + anna.getSaldo());
        System.out.println("Ben: " + ben.getSaldo());

        // Der Zustand (saldo) aendert sich
        anna.einzahlen(100.0);
        System.out.println("Anna nach Einzahlung: " + anna.getSaldo());

        // Objekte kommunizieren: die Bank ruft beide Konten auf und gibt den Betrag mit
        bank.ueberweisen(anna, ben, 200.0);
        System.out.println("Anna nach Ueberweisung: " + anna.getSaldo());
        System.out.println("Ben nach Ueberweisung: " + ben.getSaldo());

        // anna.saldo = 1000000;  geht nicht, saldo ist private

        // double ist ein primitiver Datentyp, Konto und String sind komplexe Datentypen
        double betrag = 50.0;
        String name = anna.getInhaber();
        System.out.println(name + " zahlt " + betrag + " ein");
        anna.einzahlen(betrag);
    }
}
