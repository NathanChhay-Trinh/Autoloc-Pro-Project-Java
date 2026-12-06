package clients;

public class Client {
    protected String nom;
    protected String prenom;
    protected String numeroPermis;
    protected String telephone;
    protected int anneeNaissance;
    private static int compteurClients = 0;

    public Client(){
        nom = "N/A";
        prenom = "N/A";
        numeroPermis = "N/A";
        telephone = "N/A";
        anneeNaissance = 2000;
        System.out.println("\nConstructeur par défaut Client appelé");
    }
    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance){
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
        System.out.println("\nConstructeur d'initialisation Client appelé");
    }
    public Client(Client c){
        nom = c.nom;
        prenom = c.prenom;
        numeroPermis = c.numeroPermis;
        telephone = c.telephone;
        anneeNaissance = c.anneeNaissance;
        System.out.println("\nConstructeur de copie Client appelé");
    }
    public int calculerAge(int anneeCourante){
        return anneeCourante - anneeNaissance;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNumeroPermis() {
        return numeroPermis;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public int getAnneeNaissance() {
        return anneeNaissance;
    }

    public void setAnneeNaissance(int anneeNaissance) {
        this.anneeNaissance = anneeNaissance;
    }
    public static int getCompteurClients() {
        return compteurClients;
    }

    public double calculerRemise() {
        return 0.0;
    }

    @Override
    public String toString() {
        return "Client : nom=" + nom + ", prenom=" + prenom
                + ", numeroPermis=" + numeroPermis
                + ", telephone=" + telephone
                + ", anneeNaissance=" + anneeNaissance;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Client autre = (Client) obj;
        return this.numeroPermis.equals(autre.numeroPermis);
    }

    @Override
    public int hashCode() {
        return numeroPermis.hashCode();
    }

}
