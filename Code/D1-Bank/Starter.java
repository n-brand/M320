public class Starter {

    public static void main(String[] args) {
        // Objekte erzeugen (Instanzen der Klassen)
        Bank bank = new Bank("Beispielbank");
        bank.kontoHinzufuegen(new Konto("CH01", "Anna", 500.0));
        bank.kontoHinzufuegen(new Konto("CH02", "Ben", 120.0));

        System.out.println("--- Ausgangslage ---");
        bank.alleKontenAusgeben();

        // Objekte kommunizieren: Bank ruft abheben/einzahlen auf den Konten auf
        System.out.println("\n--- Transfer von 200 CHF: Anna -> Ben ---");
        boolean ok = bank.transfer("CH01", "CH02", 200.0);
        System.out.println("Erfolgreich: " + ok);
        bank.alleKontenAusgeben();

        // Der Zustand der Objekte hat sich veraendert (neuer Saldo)
        System.out.println("\n--- Transfer mit zu hohem Betrag ---");
        ok = bank.transfer("CH01", "CH02", 1000.0);
        System.out.println("Erfolgreich: " + ok);
        bank.alleKontenAusgeben();

        // Kapselung: konto.saldo = 1000000; waere ein Compilerfehler (private).
        Konto anna = bank.findeKonto("CH01");
        anna.einzahlen(50.0);
        System.out.println("\nSaldo von Anna nach Einzahlung: " + anna.getSaldo());

        // Primitiv oder Referenz:
        double betrag = 50.0;        // primitiver Datentyp, der Wert liegt direkt in der Variable
        Konto verweis = anna;        // Referenztyp, die Variable zeigt auf dasselbe Objekt
        verweis.einzahlen(betrag);
        System.out.println("Saldo ueber anna: " + anna.getSaldo()
                + " / ueber verweis: " + verweis.getSaldo() + " (gleiches Objekt)");
    }
}
