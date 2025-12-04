package td5.banque;

public abstract class Compte {

    protected String numero;
    protected double solde;

    public Compte(String numero, double solde) {
        this.numero = numero;
        this.solde = solde;
    }

    public void deposer(double montant) {
        solde += montant;
        System.out.println("Dépôt de " + montant + " DH effectué.");
    }

    public abstract boolean retirer(double montant);

    public void afficherSolde() {
        System.out.println("Compte " + numero + " | Solde : " + solde + " DH");
    }
}
