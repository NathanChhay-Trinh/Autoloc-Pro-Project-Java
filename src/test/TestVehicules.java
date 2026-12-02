package test;

import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.VehiculeLuxe;
import vehicules.Utilitaire;

import java.util.Scanner;

public class TestVehicules {

    public static void main(String[] args) {

        System.out.println("=== TEST ETAPE 1 : VEHICULES ===");
        Vehicule v1 = new Vehicule();
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la marque : ");
        String marque = sc.nextLine();

        System.out.print("Entrez le modele : ");
        String modele = sc.nextLine();
        Vehicule v2 = new Vehicule("AB-123-CD",marque, modele,  35.0);
        Vehicule v3 = new Vehicule(v2);
        v2.rouler(250);

        System.out.println("=== TEST ETAPE 2 : VEHICULES ===");
        Vehicule v4 = new Vehicule("AB-123-CD",marque, modele,  35.0);
        System.out.println(v3 == v4);
        System.out.println(v3.equals(v4));
        System.out.println(Vehicule.getCompteurVehicules()+" véhicules ont été créés.");
        Vehicule[] Vehicules = {v1, v2, v3};
        for (Vehicule vehicule : Vehicules) {
            System.out.println(vehicule);
        }

        System.out.println("=== TEST ETAPE 3 : VEHICULES ===");
        Vehicule[] flotte = {
                new Voiture("AA-111-BB","Peugeot","308",45.0,5,"Essence",false),
                new Moto("AA-222-BB","Yamaha","MT-07",30.0,689),
                new Utilitaire("AA-333-BB","Renault","Master",60.0,12.0,1200),
                new VehiculeLuxe("AA-444-BB","Mercedes","Classe S",250.0,4,"Essence",true,true, new String[]{"WiFi","Bar"})
        };
        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Moto) {
                Moto m = (Moto) v;   // downcast explicite
                System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
        }

    }
}
