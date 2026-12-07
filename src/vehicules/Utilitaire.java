
package vehicules;

import interfaces.Maintenable;

/**
 * Représente un véhicule utilitaire destiné au transport
 * de marchandises.
 * Il possède un volume de chargement et une capacité maximale.
 *
 *
 */
public class Utilitaire extends Vehicule implements Maintenable {

    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    // Constructeur par defaut
    public Utilitaire() {}

    // Constructeur d'initialisation
    public Utilitaire(String immat, String marque, String modele, double tarif, double volume, double capacite) {

        super(immat, marque, modele, tarif);
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;

    }

    // Constructeur de copie
    protected Utilitaire(Utilitaire u) {
        super(u);
        this.capaciteCharge = u.capaciteCharge;
        this.volumeChargement = u.volumeChargement;
        this.kmProchainEntretien = u.kmProchainEntretien;
        setKilometrage(u.getKilometrage());
    }

    // Getters
    public double getVolumeChargement() {
        return volumeChargement;
    }

    public double getCapaciteCharge() {
        return capaciteCharge;
    }

    // Setters
    public void setVolumeChargement(double volume) {
        if (volume >= 0) {
            this.volumeChargement = volume;
        }
    }

    public void setCapaciteCharge(double capacite) {
        if (capacite >= 0) {
            this.capaciteCharge = capacite;
        }
    }

    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }

    // Verification de la capacite
    public boolean peutTransporter(double poidsKg) {
        return poidsKg >= 0 && poidsKg <= capaciteCharge;
    }

    // Calcul du tarif de location
    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours <= 0) {
            return 0.0;
        }

        return tarifJournalier * nbJours + 20.0;
    }

    // Categorie du vehicule
    @Override
    public String getCategorie() {
        return "Utilitaire";
    }

    // Planification de l'entretien
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        if (kmProchainEntretien > 0) {
            this.kmProchainEntretien = kmProchainEntretien;
        }
    }

    // Verification de l'entretien
    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    // Realisation de l'entretien
    @Override
    public void effectuerEntretien() {

        setEtat(EtatVehicule.EN_MAINTENANCE);

        journaliser("Entretien effectue");

        kmProchainEntretien =
                kilometrage + KM_ENTRE_ENTRETIENS;

        setEtat(EtatVehicule.DISPONIBLE);
    }

    // Affichage des informations
    @Override
    public String toString() {
        return super.toString() + String.format(
                " - %.2f m3 - %.2f kg",
                volumeChargement, capaciteCharge
        );
    }
}
