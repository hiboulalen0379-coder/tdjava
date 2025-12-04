package td6.tri;

import java.util.*;

public class TestTri {

    public static void main(String[] args) {

        List<Etudiant> etudiants = new ArrayList<>();

        etudiants.add(new Etudiant("Sara", 15.5, 20));
        etudiants.add(new Etudiant("Karim", 13.2, 22));
        etudiants.add(new Etudiant("Amine", 17.8, 19));
        etudiants.add(new Etudiant("Yassine", 12.0, 21));

        System.out.println("Liste originale :");
        etudiants.forEach(System.out::println);
        System.out.println("----------------------------");

        // Tri par nom
        Collections.sort(etudiants, new TriParNom());
        System.out.println("Tri par nom :");
        etudiants.forEach(System.out::println);
        System.out.println("----------------------------");

        // Tri par moyenne (décroissante)
        Collections.sort(etudiants, new TriParMoyenne());
        System.out.println("Tri par moyenne (décroissante) :");
        etudiants.forEach(System.out::println);
        System.out.println("----------------------------");

        // Tri par âge (croissant)
        Collections.sort(etudiants, new TriParAge());
        System.out.println("Tri par age (croissant) :");
        etudiants.forEach(System.out::println);
    }
}
