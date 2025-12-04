package td6.tri;

import java.util.Comparator;

public class TriParAge implements Comparator<Etudiant> {
    @Override
    public int compare(Etudiant e1, Etudiant e2) {
        return Integer.compare(e1.getAge(), e2.getAge()); // croissant
    }
}
