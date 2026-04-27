
public class App {

    public static void main(String[] args) {

        Depozit depozit = new Depozit();
        Produs p1 = new ProduseCompensate("001", "paine", 10.0, 2, 0.5);
        Produs p2 = new ProduseNecompensate("002", "lapte", 5.0, 1);
        Produs p3 = new ProduseCompensate("003", "oua", 2.0, 5, 0.8);
        Produs p4 = new ProduseNecompensate("004", "telemea", 15.0, 10);
        Produs p5 = new ProduseNecompensate("002", "lapte", 5.0, 11);

        depozit.adauga(p1);
        depozit.adauga(p2);
        depozit.adauga(p3);
        depozit.adauga(p4);
        depozit.adauga(p5);

        depozit.tiparesteInvetar();

    }
}

// Polimorfismul ne-a ajutat în acest program să evităm folosirea operatorului
// instanceof
// și verificările manuale de tip. De asemenea, ne-a permis să folosim aceeași
// metodă
// getPret() atât pentru produsele compensate, cât și pentru cele necompensate,
// fără
// a fi nevoie de metode separate pentru fiecare tip.