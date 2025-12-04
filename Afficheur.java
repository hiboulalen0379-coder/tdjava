package td6.affichage;

import java.util.*;

public class Afficheur {

    public static void main(String[] args) {

        List<Affichable> elements = new ArrayList<>();

        elements.add(new Personne("Bennani", "Karim", 45));
        elements.add(new Produit("Ordinateur Portable", 7500));
        elements.add(new Cours("Programmation Java", 40));
        elements.add(new Produit("Clé USB 32Go", 80));
        elements.add(new Personne("El Amrani", "Sara", 21));

        for (Affichable a : elements) {
            a.afficher();
        }
    }
}
