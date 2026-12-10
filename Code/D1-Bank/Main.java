public class Main {

    public static void main(String[] args) {
        Bank bank = new Bank("UBS");
        Konto marlenKonto = new Konto("Marlen", 500.0);
        Konto nicolasKonto = new Konto("Nicolas", 120.0);

        System.out.println(bank.getName());
        System.out.println("Marlen: " + marlenKonto.getSaldo());
        System.out.println("Nicolas: " + nicolasKonto.getSaldo());

        marlenKonto.einzahlen(100.0);
        System.out.println("Marlen nach Einzahlung: " + marlenKonto.getSaldo());

        bank.ueberweisen(marlenKonto, nicolasKonto, 200.0);
        System.out.println("Marlen nach Ueberweisung: " + marlenKonto.getSaldo());
        System.out.println("Nicolas nach Ueberweisung: " + nicolasKonto.getSaldo());

        double betrag = 50.0;
        String name = marlenKonto.getInhaber();
        System.out.println(name + " zahlt " + betrag + " ein");
        marlenKonto.einzahlen(betrag);
    }
}
