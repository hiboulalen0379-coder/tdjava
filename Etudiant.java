public class Etudiant extends Personne {
    private String filiere;

    public Etudiant(String nom, String prenom, int age, String filiere) {
        super(nom, prenom, age);
        this.filiere = filiere;
    }

    @Override
    public void sePresenter() {
        System.out.println("Je m'appelle " + prenom + " " + nom + ", j'ai " 
                           + age + " ans, je suis étudiant en " + filiere + ".");
    }
}
