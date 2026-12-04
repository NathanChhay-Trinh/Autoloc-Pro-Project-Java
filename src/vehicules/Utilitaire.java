
package vehicules;

import interfaces.Maintenable;

public class Utilitaire extends Vehicule implements Maintenable {

    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    public Utilitaire(String immat, String marque,
                      String modele, double tarif,
                      double volume, double capacite) {

        super(immat, marque, modele, tarif);
        volumeChargement = volume;
        capaciteCharge = capacite;
    }

    public boolean peutTransporter(double poidsKg) {
        return poidsKg >= 0 && poidsKg <= capaciteCharge;
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours <= 0) {
            return 0.0;
        }

        return tarifJournalier * nbJours + 20;
    }

    @Override
    public String getCategorie() {
        return "Utilitaire";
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
        kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
        setEtat(EtatVehicule.DISPONIBLE);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " - %s m3 - %s kg",
                volumeChargement, capaciteCharge
        );
    }
}
