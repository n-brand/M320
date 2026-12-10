public class Konto {

    private String inhaber;
    private double saldo;

    public Konto(String inhaber, double saldo) {
        this.inhaber = inhaber;
        this.saldo = saldo;
    }

    public String getInhaber() {
        return inhaber;
    }

    public double getSaldo() {
        return saldo;
    }

    public void einzahlen(double betrag) {
        saldo = saldo + betrag;
    }

    public void abheben(double betrag) {
        saldo = saldo - betrag;
    }
}
