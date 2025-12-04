package td5.devices;

import java.util.*;

public class TestAppareils {

    public static void main(String[] args) {

        List<Appareil> appareils = new ArrayList<>();

        appareils.add(new Imprimante("HP", 1200));
        appareils.add(new Scanner("Canon", 30));
        appareils.add(new Imprimante("Epson", 600));

        for (Appareil a : appareils) {
            a.allumer();
            a.afficherInfos();
            System.out.println("---------------------------");
        }
    }
}
