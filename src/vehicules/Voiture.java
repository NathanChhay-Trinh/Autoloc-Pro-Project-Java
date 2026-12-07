package vehicules;
import interfaces.Maintenable;
/**
 * Représente une voiture de location.
 * Une voiture possède un nombre de places, un type de carburant
 * et peut être équipée d'une boîte automatique.
 *
 *
 */
public class Voiture extends Vehicule implements Maintenable{
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien = Maintenable.KM_ENTRE_ENTRETIENS;
    // Constructeur
    public Voiture() {}

    public Voiture(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto) {
        super(immat, marque, modele, tarif);
        nombrePlaces = places;
        typeCarburant = carburant;
        boiteAutomatique= auto;
    }

    protected Voiture(Voiture v) {
        super(v);
        this.nombrePlaces = v.nombrePlaces;
        this.typeCarburant = v.typeCarburant;
        this.boiteAutomatique = v.boiteAutomatique;
        this.kmProchainEntretien = v.kmProchainEntretien;
    }

    //Getters
    public int getNombrePlaces() {return nombrePlaces;}

    public String getTypeCarburant() {return typeCarburant;}

    public boolean getBoiteAutomatique() {return boiteAutomatique;}

    public int getKmProchainEntretien() {return kmProchainEntretien;}

    //Setters
    public void setNombrePlaces(int nombrePlaces) {this.nombrePlaces = nombrePlaces;}

    public void setTypeCarburant(String carburant) {typeCarburant = carburant;}

    public void setBoiteAutomatique(boolean boiteAutomatique) {this.boiteAutomatique = boiteAutomatique;}
    // Calculer la tarification
    public double calculerTarifLocation(int nbJours) {
        if (nbJours > 7) {
            return 0.9 * tarifJournalier * nbJours;
        }
        return tarifJournalier * nbJours;
    }
    // Avoir la catégorie du véhicule
    public String getCategorie() {
        return "Voiture";
    }
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        if (kmProchainEntretien > 0) {
            this.kmProchainEntretien = kmProchainEntretien;
        }
    }

    // Vérifier si le véhicule a besoin d'un entretien
    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    // Effectuer l'entretien
    @Override
    public void effectuerEntretien() {

        setEtat(EtatVehicule.EN_MAINTENANCE);

        journaliser("Entretien effectue");

        kmProchainEntretien =
                kilometrage + KM_ENTRE_ENTRETIENS;

        setEtat(EtatVehicule.DISPONIBLE);
    }

    @Override public String toString() {
        return super.toString() + String.format(" - %d place(s) - %s - %s",nombrePlaces,typeCarburant,boiteAutomatique ? "Automatique" : "Manuelle") ;
    }
}
