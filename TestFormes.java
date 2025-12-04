package td5.formes;

public class TestFormes {

    public static void main(String[] args) {

        Forme[] formes = {
            new Cercle(5),
            new Rectangle(4, 6),
            new Carre(3),
            new Cercle(2.5)
        };

        for (Forme f : formes) {
            System.out.println("Aire : " + f.aire());
            System.out.println("Périmètre : " + f.perimetre());
            System.out.println("-----------------------------");
        }
    }
}

