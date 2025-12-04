package td5.banque;

public class CompteCourant extends Compte {

    private double decouvertAutorise;

    public CompteCourant(String numero, double solde, double decouvertAutorise) {
        super(numero, solde);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public boolean retirer(double montant) {
        if (solde - montant >= -decouvertAutorise) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " DH autorisé.");
            return true;
        } else {
            System.out.println("Retrait refusé (dépasse le découvert autorisé).");
            return false;
        }
    }
}
