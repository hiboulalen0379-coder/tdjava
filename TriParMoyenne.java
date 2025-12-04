package td6.tri;

import java.util.Comparator;

public class TriParMoyenne implements Comparator<Etudiant> {
    @Override
    public int compare(Etudiant e1, Etudiant e2) {
        return Double.compare(e2.getMoyenne(), e1.getMoyenne()); // décroissant
    }
}
