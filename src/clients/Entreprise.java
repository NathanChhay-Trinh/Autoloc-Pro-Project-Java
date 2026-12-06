package clients;

public class Entreprise extends Client{
    private String raisonSociale;
    private String siret;

    public Entreprise(){
        nom = "N/A";
        prenom = "N/A";
        numeroPermis = "N/A";
        telephone = "N/A";
        anneeNaissance = 2000;
        raisonSociale = "N/A";
        siret = "N/A";
        System.out.println("\nConstructeur par défaut Client appelé");
    }
    public Entreprise(String nom, String prenom, String numeroPermis, String telephone,
                      int anneeNaissance, String raisonSociale, String siret){
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }
    public String getRaisonSociale() { return raisonSociale; }
    public String getSiret() { return siret; }
    public void setRaisonSociale(String valeur){this.raisonSociale = raisonSociale;}
    public void setSiret(String valeur){this.raisonSociale = raisonSociale;}

    @Override
    public double calculerRemise() { return 0.10; }

    @Override
    public String toString() {
        return super.toString() + ", Entreprise : raisonSociale='" + raisonSociale + "', siret='" + siret + "'";
    }
}
