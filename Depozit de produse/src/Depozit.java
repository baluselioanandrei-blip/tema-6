import java.util.*;

public class Depozit {

    private List<Produs> produse;

    public Depozit() {
        this.produse = new ArrayList<>();
    }

    public void adauga(Produs produsNou) {
        for (Produs p : produse) {

            if (p.getCod().equals(produsNou.getCod()))// folosind metoda equals(), noi ne dam seama daca produsele cu
                                                      // acelasi cod se afla in depozit

            {
                p.setCantitate(p.getCantitate() + produsNou.getCantitate());
                return;// daca apare un produs nou cu acelasi cod, atunci nu mai adaugam un produs nou,
                       // ci doar marim cantitatea
            }
        }
        produse.add(produsNou);
    }

    public void tiparesteInvetar() {
        for (Produs p : produse) {
            System.out.println("cod: " + p.getCod() + " nume: " + p.getNume() + " pret: " + p.getPret() + " cantitate: "
                    + p.getCantitate());
        }
    }
}
