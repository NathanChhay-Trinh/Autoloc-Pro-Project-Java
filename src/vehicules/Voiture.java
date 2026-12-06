package vehicules;
import interfaces.Maintenable;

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

    public double calculerTarifLocation(int nbJours) {
        if (nbJours > 7) {
            return 0.9 * tarifJournalier * nbJours;
        }
        return tarifJournalier * nbJours;
    }

    public String getCategorie() {
        return "Voiture";
    }

    @Override public String toString() {
        return super.toString() + String.format(" - %d place(s) - %s - %s",nombrePlaces,typeCarburant,boiteAutomatique ? "Automatique" : "Manuelle") ;
    }
}
