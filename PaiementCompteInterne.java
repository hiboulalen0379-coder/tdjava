package td6.paiement;

public class PaiementCompteInterne implements MoyenPaiement {

    @Override
    public void payer(double montant) {
        System.out.println("Paiement de " + montant + " DH depuis le Compte Interne validé.");
    }
}
