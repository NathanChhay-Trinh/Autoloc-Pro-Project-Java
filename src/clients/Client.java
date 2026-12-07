package clients;
/**
 * Représente un client de l'agence.
 * Cette classe regroupe les informations communes à tous les clients.
 *
 *
 */
// Classe représentant un client
public class Client {

    // Informations du client
    protected String nom;
    protected String prenom;
    protected String numeroPermis;
    protected String telephone;
    protected int anneeNaissance;

    // Compteur des clients
    private static int compteurClients = 0;

    // Constructeur par défaut
    public Client() {
        nom = "N/A";
        prenom = "N/A";
        numeroPermis = "N/A";
        telephone = "N/A";
        anneeNaissance = 2000;
        System.out.println("\nConstructeur par défaut Client appelé");
    }

    // Constructeur avec paramètres
    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
        System.out.println("\nConstructeur d'initialisation Client appelé");
    }

    // Constructeur de copie
    public Client(Client c) {
        nom = c.nom;
        prenom = c.prenom;
        numeroPermis = c.numeroPermis;
        telephone = c.telephone;
        anneeNaissance = c.anneeNaissance;
        System.out.println("\nConstructeur de copie Client appelé");
    }

    // Calcule l'âge
    public int calculerAge(int anneeCourante) {
        return anneeCourante - anneeNaissance;
    }

    // Retourne le nom
    public String getNom() {
        return nom;
    }

    // Modifie le nom
    public void setNom(String nom) {
        this.nom = nom;
    }

    // Retourne le prénom
    public String getPrenom() {
        return prenom;
    }

    // Modifie le prénom
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    // Retourne le permis
    public String getNumeroPermis() {
        return numeroPermis;
    }

    // Retourne le téléphone
    public String getTelephone() {
        return telephone;
    }

    // Modifie le téléphone
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    // Retourne l'année
    public int getAnneeNaissance() {
        return anneeNaissance;
    }

    // Modifie l'année
    public void setAnneeNaissance(int anneeNaissance) {
        this.anneeNaissance = anneeNaissance;
    }

    // Retourne le compteur
    public static int getCompteurClients() {
        return compteurClients;
    }

    // Calcule la remise
    public double calculerRemise() {
        return 0.0;
    }

    // Affiche les informations
    @Override
    public String toString() {
        return "Client : nom=" + nom + ", prenom=" + prenom
                + ", numeroPermis=" + numeroPermis
                + ", telephone=" + telephone
                + ", anneeNaissance=" + anneeNaissance;
    }

    // Compare deux clients
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Client autre = (Client) obj;
        return this.numeroPermis.equals(autre.numeroPermis);
    }

    // Génère un code
    @Override
    public int hashCode() {
        return numeroPermis.hashCode();
    }
}