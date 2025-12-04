import java.util.*;

public class TestPersonnes {
    public static void main(String[] args) {

        List<Personne> personnes = new ArrayList<>();

        personnes.add(new Personne("Dupont", "Jean", 40));
        personnes.add(new Etudiant("El Amrani", "Sara", 20, "Informatique"));
        personnes.add(new Enseignant("Bennani", "Karim", 50, "Mathématiques"));

        for (Personne p : personnes) {
            p.sePresenter();
        }
    }
}
