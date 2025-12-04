package td6.affichage;

public class Personne2 implements Affichable {

    private String nom;
    private String prenom;
    private int age;

    public Personne(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }

    @Override
    public void afficher() {
        System.out.println("Personne : " + prenom + " " + nom + ", " + age + " ans");
    }
}
