package test;

import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;

public class TestVehicules {

    public static void main(String[] args) {

        System.out.println("=== TEST ETAPE 1 : VEHICULES ===");
        Vehicule v1 = new Vehicule();
        Vehicule v2 = new Vehicule("AB-123-CD","Renault", "Clio",  35.0);

    }
}
