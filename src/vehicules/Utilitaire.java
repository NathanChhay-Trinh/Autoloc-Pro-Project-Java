package vehicules;

public class Utilitaire extends Vehicule {
    private double volumeChargement;
    private double capaciteCharge;
    public Utilitaire(String immat, String marque, String modele, double tarif, double volume, double capacite) {
        super(immat, marque, modele, tarif);
        volumeChargement = volume;
        capaciteCharge = capacite;
    }
    @Override public String toString() {
        return super.toString() + String.format(" - %s m3 - %s kg", volumeChargement, capaciteCharge) ;
    }
}
