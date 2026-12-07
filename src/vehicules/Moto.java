package vehicules;
import interfaces.Maintenable;

public class Moto extends Vehicule implements Maintenable{
    private int cylindree;
    private int kmProchainEntretien = Maintenable.KM_ENTRE_ENTRETIENS;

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

    public int getCylyndree() {return cylindree;}

    public int getKmProchainEntretien() {return kmProchainEntretien;}

    public void setCylindree(int cylindree) {this.cylindree = cylindree;}

    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    public double calculerTarifLocation(int nbJours) {
        return nbJours * tarifJournalier;
    }


    public String getCategorie() {
        return "Moto";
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
        return super.toString() + String.format(" - %s", necessitePermisA2OuA() ? "Permis A ou A2 nécessaire" : "Permis A ou A2 non nécessaire");
    }
}
