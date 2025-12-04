package td5.banque;

public class TestBanque {

    public static void main(String[] args) {

        Compte[] comptes = {
            new CompteCourant("CC001", 1000, 500),
            new CompteEpargne("CE001", 2000, 0.03)
        };

        // Opérations
        comptes[0].afficherSolde();
        comptes[0].retirer(1200);
        comptes[0].afficherSolde();
        comptes[0].retirer(500);
        comptes[0].afficherSolde();
        comptes[0].deposer(300);
        comptes[0].afficherSolde();

        System.out.println("--------------------------");

        comptes[1].afficherSolde();
        comptes[1].retirer(500);
        comptes[1].afficherSolde();
        comptes[1].retirer(2000); // refusé
        comptes[1].afficherSolde();
        comptes[1].deposer(700);
        comptes[1].afficherSolde();
    }
}
