public class ProduseNecompensate extends Produs {

    public ProduseNecompensate(String cod, String nume, double pretBaza, int cantitate) {
        super(cod, nume, pretBaza, cantitate);
    }

    public double getPret() {
        return getPretBaza();
    }
}
