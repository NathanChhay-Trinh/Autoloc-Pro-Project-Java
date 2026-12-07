package clients;
/**
 * Représente un client particulier.
 * Un particulier peut bénéficier d'une remise selon son ancienneté
 * d'assurance.
 *
 *
 */
// Classe représentant un particulier
public class Particulier extends Client {

    // Indique l'ancienneté d'assurance
    private boolean estAssurePlusUnAn;

    // Constructeur par défaut
    public Particulier() {
        nom = "N/A";
        prenom = "N/A";
        numeroPermis = "N/A";
        telephone = "N/A";
        anneeNaissance = 2000;
        estAssurePlusUnAn = false;
    }

    // Constructeur avec paramètres
    public Particulier(String nom, String prenom, String numeroPermis, String telephone,
                       int anneeNaissance, boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    // Retourne l'ancienneté
    public boolean getEstAssurePlusUnAn() {
        return estAssurePlusUnAn;
    }

    // Modifie l'ancienneté
    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn) {
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    // Applique une remise
    @Override
    public double calculerRemise() {
        return 0.05;
    }

    // Affiche les informations
    @Override
    public String toString() {
        return super.toString() + ", Particulier estAssurePlusUnAn=" + estAssurePlusUnAn;
    }
}