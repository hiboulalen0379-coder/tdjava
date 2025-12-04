package td5.devices;

public class Imprimante extends Appareil {

    private int resolution; // en DPI

    public Imprimante(String marque, int resolution) {
        super(marque);
        this.resolution = resolution;
    }

    @Override
    public void allumer() {
        System.out.println("Imprimante " + marque + " : démarrage en mode haute résolution (" 
                           + resolution + " DPI).");
    }
}
