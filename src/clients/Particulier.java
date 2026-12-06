package clients;

public class Particulier extends Client{
    private boolean estAssurePlusUnAn;

    public Particulier(){
        nom = "N/A";
        prenom = "N/A";
        numeroPermis = "N/A";
        telephone = "N/A";
        anneeNaissance = 2000;
        estAssurePlusUnAn = false;
    }
    public Particulier(String nom, String prenom, String numeroPermis, String telephone,
                       int anneeNaissance, boolean estAssurePlusUnAn){
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }
    public boolean getEstAssurePlusUnAn() {return estAssurePlusUnAn;}
    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn){this.estAssurePlusUnAn = estAssurePlusUnAn;}

    @Override
    public double calculerRemise() { return 0.05; }

    @Override
    public String toString() {
        return super.toString() + ", Particulier estAssurePlusUnAn=" + estAssurePlusUnAn;
    }
}
