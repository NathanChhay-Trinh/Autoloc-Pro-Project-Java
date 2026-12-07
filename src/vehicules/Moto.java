package vehicules;
import interfaces.Maintenable;
/**
 * Représente une moto de location.
 * Une moto est caractérisée par sa cylindrée.
 *
 *
 */
public class Moto extends Vehicule implements Maintenable{
    private int cylindree;
    private int kmProchainEntretien = Maintenable.KM_ENTRE_ENTRETIENS;
    // Constructeurs
    public Moto() {}

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
    }

    protected Moto(Moto m) {
        super(m);
        this.cylindree = m.cylindree;
        kmProchainEntretien = m.kmProchainEntretien;
    }
    // Getters
    public int getCylyndree() {return cylindree;}

    public int getKmProchainEntretien() {return kmProchainEntretien;}

    // Setters
    public void setCylindree(int cylindree) {this.cylindree = cylindree;}

    //Vérifier si le permis A2 ou A est nécessaire
    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    // Calculer la tarification
    public double calculerTarifLocation(int nbJours) {
        return nbJours * tarifJournalier;
    }

    // Avoir la catégorie du véhicule
    public String getCategorie() {
        return "Moto";
    }

    // Planifier un entretien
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
        return super.toString() + String.format(" - %s", necessitePermisA2OuA() ? "Permis A ou A2 nécessaire" : "Permis A ou A2 non nécessaire");
    }
}
