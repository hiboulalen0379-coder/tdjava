package td6.tri;

import java.util.Comparator;

public class TriParNom implements Comparator<Etudiant> {
    @Override
    public int compare(Etudiant e1, Etudiant e2) {
        return e1.getNom().compareToIgnoreCase(e2.getNom());
    }
}
