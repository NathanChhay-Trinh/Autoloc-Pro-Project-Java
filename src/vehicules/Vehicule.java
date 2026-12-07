
package vehicules;
import interfaces.Assurable;
import interfaces.Reservable;
import clients.Client;
/**
 * Représente un véhicule louable par l'agence.
 * Cette classe contient les informations communes à tous
 * les véhicules ainsi que les fonctionnalités de réservation,
 * de location et d'entretien.
 *
 *
 */
public abstract class Vehicule implements Assurable, Reservable {

    private String immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected EtatVehicule etat;
    private static int compteurVehicules;
    public static final String DEVISE = "EUR";
    private double franchise;
    boolean estAssure;

    // Constructeur par defaut
    public Vehicule() {
        System.out.println("Constructeur par défaut appelé\n");
        immatriculation = "N/A";
        marque = "N/A";
        modele = "N/A";
        etat = EtatVehicule.DISPONIBLE;
        kilometrage = 0;
        tarifJournalier = 0.0;
        compteurVehicules++;
        afficherInfos();
    }

    // Constructeur d'initialisation
    public Vehicule(String immat, String marque, String modele, double tarif) {
        System.out.println("Constructeur d'initialisation appelé\n");
        this.immatriculation = immat;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarif;
        this.kilometrage = 0;
        this.etat = EtatVehicule.DISPONIBLE;
        compteurVehicules++;
    }

    // Constructeur de copie
    public Vehicule(Vehicule v) {
        System.out.println("Constructeur de copie appelé\n");
        this.immatriculation = v.immatriculation;
        this.marque = v.marque;
        this.modele = v.modele;
        this.kilometrage = v.kilometrage;
        this.tarifJournalier = v.tarifJournalier;
        this.etat = v.etat;
        compteurVehicules++;
        afficherInfos();

    }
    //Getters
    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public double getTarifJournalier() {
        return tarifJournalier;
    }

    public static int getCompteurVehicules() {
        return compteurVehicules;
    }

    public EtatVehicule getEtat(){return etat;};


    //Setters
    public void setMarque(String mar) {
        marque = mar;
    }

    public void setModele(String mo) {
        modele = mo;
    }

    public void setTarifJournalier(double tarif) {
        if (tarif < 0) {
            System.out.println("Tarif invalide, veuillez entrer une valeur non négative!");

        }this.tarifJournalier = tarif;
    }

    public void setKilometrage(int km) {
        if (km < 0) {
            System.out.println("Kilometrage negatif!");
        } else {
            kilometrage = km;
        }
    }

    public void setEtat(EtatVehicule etat) {
        if (etat != null) {
            this.etat = etat;
        }
    }

    //Augmenter le kilometrage
    public void rouler(int km) {
        kilometrage += km;
        System.out.println("Après " + km + "km : " + "Vehicule{... km=" + kilometrage + " ...}\n");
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
                "[LOG] " + getCategorie() + " : " + action
        );
    }

    // Afficher les infos du véhicule
    public void afficherInfos() {
        System.out.println("Vehicule{immatriculation='" + immatriculation + "', marque='" + marque + "', modele='" + modele + "', km=" + kilometrage + ", tarif=" + tarifJournalier + ", état=" + etat + "}\n");
    }

    // Calculer la prime d'assurance
    @Override
    public double calculerPrimeAssurance() {
        return Assurable.TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    // Souscrire à une assurance
    @Override
    public void  souscrireAssurance(double montantFranchise) {
        franchise = montantFranchise;
        estAssure = true;
    }

    //Vérifier que le véhicule est assuré
    @Override
     public boolean estAssure() {
        return estAssure;

    }

    //Vérifier que le véhicule est disponible pour la réservation
    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    // Réserver le véhicule
    @Override
    public  void reserver(Client client,int dureeJours) {
        if (etat == EtatVehicule.LOUE || etat == EtatVehicule.EN_MAINTENANCE) {

            System.out.println("Le véhicule ne peut pas être loué car il n'est pas disponible!");
        }
        else {
            setEtat(EtatVehicule.LOUE);

            System.out.println("Le véhicule a été loué à " + client.getNom() + " " + client.getPrenom() + " pendant " + dureeJours + " jours.");
        }
    }

    // Libérer la réservation
    @Override
    public void libererReservation() {
        setEtat(EtatVehicule.DISPONIBLE);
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


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;

        return this.immatriculation.equals(autre.immatriculation);
    }

    @Override
    public int hashCode() {
        return immatriculation.hashCode();
    }
}
