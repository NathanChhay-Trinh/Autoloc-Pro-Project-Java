package vehicules;
import java.util.Scanner;
public class Vehicule {
    public String  immatriculation;
    public String marque;
    public String modele;
    public int kilometrage;
    public double tarifJournalier;
    public boolean disponible;

    public Vehicule() {
        System.out.println("Constructeur par défaut appelé\n");
        immatriculation = "N/A";
        marque = "N/A";
        modele = "N/A";
        disponible = true;
        kilometrage = 0;
        tarifJournalier = 0.0;
        afficherInfos();
    }
    public Vehicule(String immat, String marque, String modele, double tarif) {
        System.out.println("Constructeur d'instanciation appelé\n");
        immatriculation = immat;

        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la marque : ");
        this.marque = sc.nextLine();
        
        System.out.print("Entrez le modele : ");
        this.modele = sc.nextLine();

        this.tarifJournalier = tarif;
        afficherInfos();
    }
    public Vehicule(Vehicule v) {
        System.out.println("Constructeur de copie appelé\n");
        this.immatriculation = v.immatriculation;
        this.marque = v.marque;
        this.modele = v.modele;
        this.kilometrage = v.kilometrage;
        this.tarifJournalier = v.tarifJournalier;
        this.disponible = v.disponible;
        afficherInfos();
    }
    public void rouler(int km) {
        kilometrage += km;
        System.out.println("Après " + km + " : " + "Vehicule{... km=" + kilometrage + " ...}\n" );
    }
    public void afficherInfos() {
        System.out.println("Vehicule{immatriculation='" + immatriculation + "i, marque='" + marque + "', modele='" + modele + "', km=" + kilometrage + ", tarif=" + tarifJournalier + ", disponible=" + disponible + "}\n");
    }
}
