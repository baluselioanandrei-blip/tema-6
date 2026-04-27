public class ProduseCompensate extends Produs {

    private double coeficient;

    public ProduseCompensate(String cod, String nume, double pretBaza, int cantitate, double coeficient) {
        super(cod, nume, pretBaza, cantitate);
        if (coeficient > 0 && coeficient < 1)
            this.coeficient = coeficient;
        else {
            throw new IllegalArgumentException("Coeficientul trebuie să fie subunitar (0,1)");
        }
    }

    public double getPret() {

        return getPretBaza() * coeficient;

    }

}
