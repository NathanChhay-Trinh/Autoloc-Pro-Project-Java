package vehicules;
import java.util.Scanner;
public abstract class Vehicule {
    private String  immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected boolean disponible;
    private static int compteurVehicules;
    public static final String DEVISE = "EUR";

    public Vehicule() {
        System.out.println("Constructeur par défaut appelé\n");
        immatriculation = "N/A";
        marque = "N/A";
        modele = "N/A";
        disponible = true;
        kilometrage = 0;
        tarifJournalier = 0.0;
        compteurVehicules ++;
        afficherInfos();
    }
    public Vehicule(String immat, String marque, String modele, double tarif) {
        System.out.println("Constructeur d'initialisation appelé\n");
        immatriculation = immat;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarif;
        compteurVehicules ++;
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
        compteurVehicules ++;
        afficherInfos();
    }

    public String getImmatriculation() {return immatriculation;}

    public String getMarque() {return marque;}

    public String getModele () {return modele;}

    public int getKilometrage() {return kilometrage;}

    public double getTarifJournalier() {return tarifJournalier;}

    public boolean getDisponible(){return disponible;}

    public static int getCompteurVehicules() {return compteurVehicules;}

    public void setMarque(String mar) { marque = mar;}

    public void setModele(String mo) {modele = mo;}

    public void setKilometrage(int km) {
        if(km > 0) {
            System.out.println("Kilometrage negatif!");
        }
        else {
            kilometrage = km;
        }
    }

    public void setTarifJournalier(double tar) {
        if(tar<0) {
            System.out.println("Le tarif est négatif!");
        }
        else {
            tarifJournalier = tar;
        }

    }

    public void setDisponible(boolean dis) {disponible = dis;}

    public void rouler(int km) {
        kilometrage += km;
        System.out.println("Après " + km + "km : " + "Vehicule{... km=" + kilometrage + " ...}\n" );
    }
    public void afficherInfos() {
        System.out.println("Vehicule{immatriculation='" + immatriculation + "', marque='" + marque + "', modele='" + modele + "', km=" + kilometrage + ", tarif=" + tarifJournalier + ", disponible=" + disponible + "}\n");
    }

    public abstract double calculerTarifLocation(int nbJours);

    public abstract String getCategorie();

    protected void journaliser(String action) {
        System.out.println("[LOG] " + immatriculation + " : " + action);
    };

    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE,
                disponible ? "DISPONIBLE" : "INDISPONIBLE");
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
