package clients;

/**
 * Représente un client professionnel.
 * Une entreprise est identifiée par sa raison sociale
 * et son numéro SIRET.
 *
 *
 */
// Classe représentant une entreprise
public class Entreprise extends Client {

    // Informations de l'entreprise
    private String raisonSociale;
    private String siret;

    // Constructeur par défaut
    public Entreprise() {
        nom = "N/A";
        prenom = "N/A";
        numeroPermis = "N/A";
        telephone = "N/A";
        anneeNaissance = 2000;
        raisonSociale = "N/A";
        siret = "N/A";
        System.out.println("\nConstructeur par défaut Client appelé");
    }

    // Constructeur avec paramètres
    public Entreprise(String nom, String prenom, String numeroPermis, String telephone,
                      int anneeNaissance, String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }

    // Retourne la raison sociale
    public String getRaisonSociale() {
        return raisonSociale;
    }

    // Retourne le SIRET
    public String getSiret() {
        return siret;
    }

    // Modifie la raison sociale
    public void setRaisonSociale(String valeur) {
        this.raisonSociale = valeur;
    }

    // Modifie le SIRET
    public void setSiret(String valeur) {
        this.siret = valeur;
    }

    // Applique une remise
    @Override
    public double calculerRemise() {
        return 0.10;
    }

    // Affiche les informations
    @Override
    public String toString() {
        return super.toString() + ", Entreprise : raisonSociale='" + raisonSociale + "', siret='" + siret + "'";
    }
}