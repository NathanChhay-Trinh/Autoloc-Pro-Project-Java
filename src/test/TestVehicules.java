package test;

import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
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
    }
}
