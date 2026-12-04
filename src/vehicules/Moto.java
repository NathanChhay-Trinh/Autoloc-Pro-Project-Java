package vehicules;
import interfaces.Maintenable;

public class Moto extends Vehicule {
    private int cylindree;
    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
    }
    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    public double calculerTarifLocation(int nbJours) {
        return nbJours * tarifJournalier;
    }


    public String getCategorie() {
        return "Moto";
    }


    @Override public String toString() {
        return super.toString() + String.format(" - %s", necessitePermisA2OuA() ? "Permis A ou A2 nécessaire" : "Permis A ou A2 non nécessaire");
    }
}
