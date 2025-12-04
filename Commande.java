package td6.paiement;

public class Commande {

    private MoyenPaiement moyenPaiement;

    public Commande(MoyenPaiement moyenPaiement) {
        this.moyenPaiement = moyenPaiement;
    }

    public void valider(double montant) {
        System.out.println("Validation de la commande...");
        moyenPaiement.payer(montant);
    }
}
