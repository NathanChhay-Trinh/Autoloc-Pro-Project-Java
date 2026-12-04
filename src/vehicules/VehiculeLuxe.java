
package vehicules;

import java.util.Arrays;

public class VehiculeLuxe extends Voiture {

    private boolean chauffeurInclus;
    private String[] options;

    public VehiculeLuxe(String immat, String marque,
                        String modele, double tarif,
                        int places, String carburant,
                        boolean auto, boolean chauffeur,
                        String[] options) {

        super(immat, marque, modele, tarif, places, carburant, auto);
        chauffeurInclus = chauffeur;
        this.options = options;
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours <= 0) {
            return 0.0;
        }

        double montant = super.calculerTarifLocation(nbJours);
        montant = montant * 1.5;

        if (chauffeurInclus) {
            montant = montant + 80 * nbJours;
        }

        return montant;
    }

    @Override
    public String getCategorie() {
        return "VehiculeLuxe";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " - %s - options : %s",
                chauffeurInclus ? "Chauffeur inclus" : "Chauffeur non inclus",
                Arrays.toString(options)
        );
    }
}
