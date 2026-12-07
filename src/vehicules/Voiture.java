package vehicules;
import interfaces.Maintenable;

public class Voiture extends Vehicule implements Maintenable{
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien = Maintenable.KM_ENTRE_ENTRETIENS;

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

    public double calculerTarifLocation(int nbJours) {
        if (nbJours > 7) {
            return 0.9 * tarifJournalier * nbJours;
        }
        return tarifJournalier * nbJours;
    }

    public String getCategorie() {
        return "Voiture";
    }
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        if (kmProchainEntretien > 0) {
            this.kmProchainEntretien = kmProchainEntretien;
        }
    }

    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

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
