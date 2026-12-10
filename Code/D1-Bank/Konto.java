/**
 * Ein Bankkonto mit Kontonummer, Inhaber und Saldo.
 * Die Attribute sind private (Datenkapselung): von aussen kann der Saldo
 * nur ueber einzahlen() und abheben() veraendert werden.
 */
public class Konto {

    // Referenztyp (String) und primitiver Typ (double)
    private final String kontonummer;
    private final String inhaber;
    private double saldo;

    public Konto(String kontonummer, String inhaber, double startSaldo) {
        this.kontonummer = kontonummer;
        this.inhaber = inhaber;
        this.saldo = startSaldo;
    }

    public String getKontonummer() {
        return kontonummer;
    }

    public String getInhaber() {
        return inhaber;
    }

    public double getSaldo() {
        return saldo;
    }

    /** Zahlt einen Betrag ein. Gibt false zurueck, wenn der Betrag nicht gueltig ist. */
    public boolean einzahlen(double betrag) {
        if (betrag <= 0) {
            return false;
        }
        saldo = saldo + betrag;
        return true;
    }

    /** Hebt einen Betrag ab. Gibt false zurueck, wenn der Betrag ungueltig oder zu hoch ist. */
    public boolean abheben(double betrag) {
        if (betrag <= 0 || betrag > saldo) {
            return false;
        }
        saldo = saldo - betrag;
        return true;
    }

    @Override
    public String toString() {
        return kontonummer + " (" + inhaber + "): " + String.format("%.2f", saldo) + " CHF";
    }
}
