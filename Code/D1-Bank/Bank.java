import java.util.ArrayList;

/**
 * Die Bank verwaltet mehrere Konten und kann Geld zwischen ihnen ueberweisen.
 * Dabei rufen sich Objekte gegenseitig auf und geben Werte mit (Parameter).
 */
public class Bank {

    private final String name;
    private final ArrayList<Konto> konten = new ArrayList<>();

    public Bank(String name) {
        this.name = name;
    }

    public void kontoHinzufuegen(Konto konto) {
        konten.add(konto);
    }

    /** Sucht ein Konto anhand der Nummer. Gibt null zurueck, wenn es keines gibt. */
    public Konto findeKonto(String kontonummer) {
        for (Konto konto : konten) {
            if (konto.getKontonummer().equals(kontonummer)) {
                return konto;
            }
        }
        return null;
    }

    /**
     * Ueberweist einen Betrag von einem Konto auf ein anderes.
     * Die Bank fragt die Konten ab und ruft deren Methoden mit dem Betrag auf.
     */
    public boolean transfer(String vonNummer, String nachNummer, double betrag) {
        Konto von = findeKonto(vonNummer);
        Konto nach = findeKonto(nachNummer);
        if (von == null || nach == null) {
            return false;
        }
        if (!von.abheben(betrag)) {
            return false;
        }
        nach.einzahlen(betrag);
        return true;
    }

    public void alleKontenAusgeben() {
        System.out.println("Konten der " + name + ":");
        for (Konto konto : konten) {
            System.out.println("  " + konto);
        }
    }
}
