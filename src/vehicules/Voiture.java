package vehicules;

public class Voiture extends Vehicule {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;

    public Voiture(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto) {
        super(immat, marque, modele, tarif);
        nombrePlaces = places;
        typeCarburant = carburant;
        boiteAutomatique= auto;
    }
    @Override public String toString() {
        return super.toString() + String.format(" - %d place(s) - %s - %s",nombrePlaces,typeCarburant,boiteAutomatique ? "Automatique" : "Manuelle") ;
    }
}
