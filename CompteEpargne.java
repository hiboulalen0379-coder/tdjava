package td5.banque;

public class CompteEpargne extends Compte {

    private double tauxInteret;

    public CompteEpargne(String numero, double solde, double tauxInteret) {
        super(numero, solde);
        this.tauxInteret = tauxInteret;
    }

    @Override
    public boolean retirer(double montant) {
        if (solde - montant >= 0) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " DH autorisé.");
            return true;
        } else {
            System.out.println("Retrait refusé (solde insuffisant).");
            return false;
        }
    }
}
