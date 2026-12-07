
package vehicules;

import java.lang.reflect.Array;
import java.util.Arrays;
/**
 * Représente un véhicule de luxe.
 * Un véhicule de luxe peut inclure un chauffeur et des options
 * supplémentaires telles que GPS, sièges cuir ou toit ouvrant.
 *
 *
 */
public class VehiculeLuxe extends Voiture {

    private boolean chauffeurInclus;
    private String[] options;
    // Constructeur
    public VehiculeLuxe() {}

    public VehiculeLuxe(String immat, String marque,
                        String modele, double tarif,
                        int places, String carburant,
                        boolean auto, boolean chauffeur,
                        String[] options) {

        super(immat, marque, modele, tarif,
                places, carburant, auto);

        this.chauffeurInclus = chauffeur;
        this.options = options;
    }

    protected VehiculeLuxe(VehiculeLuxe v){
        super(v);
        this.chauffeurInclus = v.chauffeurInclus;
        this.options = v.options;
    }

    // Getters
    public boolean getChaufferInclus() {return chauffeurInclus;}

    public String getOptions() {return Arrays.toString(options);};

    // Setters
    public void setChauffeurInclus(boolean chauffeurInclus) {this.chauffeurInclus = chauffeurInclus;}

    public void setOptions(String[] options) {this.options = options;}

    // Calcul du tarif de location
    @Override
    public double calculerTarifLocation(int nbJours) {

        if (nbJours <= 0) {
            return 0.0;
        }

        double montant = super.calculerTarifLocation(nbJours);

        // Supplement de 50 % pour un vehicule de luxe
        montant = montant * 1.5;

        // Supplement chauffeur : 80 euros par jour
        if (chauffeurInclus) {
            montant += 80 * nbJours;
        }

        return montant;
    }

    // Categorie du vehicule
    @Override
    public String getCategorie() {
        return "VehiculeLuxe";
    }

    // Affichage des informations
    @Override
    public String toString() {
        return super.toString() + String.format(
                " - %s - options : %s",
                chauffeurInclus
                        ? "Chauffeur inclus"
                        : "Chauffeur non inclus",
                Arrays.toString(options)
        );
    }
}
