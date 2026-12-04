
package vehicules;

public abstract class Vehicule {

    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected double tarifJournalier;
    protected int kilometrage;
    protected EtatVehicule etat;

    // Constructeur par defaut
    public Vehicule() {
        this("N/A", "N/A", "N/A", 0.0);
    }

    // Constructeur d'initialisation
    public Vehicule(String immat, String marque,
                    String modele, double tarif) {

        this.immatriculation = immat;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarif;
        this.kilometrage = 0;
        this.etat = EtatVehicule.DISPONIBLE;
    }

    // Constructeur de copie
    public Vehicule(Vehicule v) {
        this.immatriculation = v.immatriculation;
        this.marque = v.marque;
        this.modele = v.modele;
        this.tarifJournalier = v.tarifJournalier;
        this.kilometrage = v.kilometrage;
        this.etat = v.etat;
    }

    // Getters
    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public double getTarifJournalier() {
        return tarifJournalier;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public EtatVehicule getEtat() {
        return etat;
    }

    // Setters
    public void setTarifJournalier(double tarif) {
        if (tarif >= 0) {
            this.tarifJournalier = tarif;
        }
    }

    public void setKilometrage(int kilometrage) {
        if (kilometrage >= 0) {
            this.kilometrage = kilometrage;
        }
    }

    public void setEtat(EtatVehicule etat) {
        if (etat != null) {
            this.etat = etat;
        }
    }

    // Verification de disponibilite
    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    // Methodes abstraites
    public abstract double calculerTarifLocation(int nbJours);

    public abstract String getCategorie();

    // Journalisation des actions
    protected void journaliser(String action) {
        System.out.println(
                "[Journal] " + immatriculation + " : " + action
        );
    }

    // Affichage des informations
    @Override
    public String toString() {
        return String.format(
                "%s - %s %s - %.2f EUR/jour - %d km - %s",
                immatriculation,
                marque,
                modele,
                tarifJournalier,
                kilometrage,
                etat
        );
    }
}
