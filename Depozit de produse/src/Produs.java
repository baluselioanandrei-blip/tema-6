public class Produs {

    private String cod;
    private String nume;
    private double pretBaza;
    private int cantitate;

    public Produs(String cod, String nume, double pretBaza, int cantitate) {
        this.cod = cod;
        this.nume = nume;
        this.pretBaza = pretBaza;
        this.cantitate = cantitate;

    }

    public String getCod() {
        return cod;
    }

    public String getNume()

    {
        return nume;
    }

    public double getPret() {
        return pretBaza;
    }

    public double getPretBaza() {
        return pretBaza;
    }

    public int getCantitate() {
        return cantitate;
    }

    public void setCantitate(int cantitate) {
        this.cantitate = cantitate;
    }

}