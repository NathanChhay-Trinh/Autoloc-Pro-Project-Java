package clients;

public class Client {
    private String nom;
    private String prenom;
    private String numeroPermis;
    private String telephone;
    private int anneeNaissance;

    public Client(){
        nom = "N/A";
        prenom = "N/A";
        numeroPermis = "N/A";
        telephone = "N/A";
        anneeNaissance = 2000;
    }
    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance){
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
    }
    public Client(Client c){
        nom = c.nom;
        prenom = c.prenom;
        numeroPermis = c.numeroPermis;
        telephone = c.telephone;
        anneeNaissance = c.anneeNaissance;
    }
    public int calculerAge(int anneeCourante){
        return anneeCourante - anneeNaissance;
    }
}
