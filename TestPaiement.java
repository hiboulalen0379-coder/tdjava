package td6.paiement;

public class TestPaiement {

    public static void main(String[] args) {

        Commande c1 = new Commande(new PaiementCarteBancaire());
        Commande c2 = new Commande(new PaiementPaypal());
        Commande c3 = new Commande(new PaiementCompteInterne());

        c1.valider(450.0);
        System.out.println("-----------------------");

        c2.valider(1299.99);
        System.out.println("-----------------------");

        c3.valider(75.50);
    }
}
