package td6.paiement;

public class PaiementCarteBancaire implements MoyenPaiement {

    @Override
    public void payer(double montant) {
        System.out.println("Paiement de " + montant + " DH par Carte Bancaire effectué.");
    }
}
