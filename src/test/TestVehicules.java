package test;

import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;

public class TestVehicules {

    public static void main(String[] args) {

        System.out.println("=== TEST ETAPE 2 : VEHICULES ===");

        // Test des constructeurs
        Voiture v1 = new Voiture(
                "AA-111-BB", "Peugeot", "308",
                45.0, 5, "Essence", false
        );

        Voiture v2 = new Voiture(
                "AA-222-BB", "Renault", "Clio",
                35.0, 5, "Diesel", false
        );

        System.out.println(v1);
        System.out.println(v2);

        // Test des getters
        System.out.println("\n=== GETTERS ===");
        System.out.println("Immatriculation : "
                + v1.getImmatriculation());
        System.out.println("Marque : " + v1.getMarque());
        System.out.println("Modele : " + v1.getModele());
        System.out.println("Tarif : " + v1.getTarifJournalier());

        // Test des setters
        System.out.println("\n=== SETTERS ===");
        v1.setTarifJournalier(50.0);
        System.out.println(v1);

        // Test des validations
        System.out.println("\n=== VALIDATIONS ===");
        v1.setTarifJournalier(-20.0);
        v1.setKilometrage(-100);

        System.out.println("Tarif apres validation : "
                + v1.getTarifJournalier());
        System.out.println("Km apres validation : "
                + v1.getKilometrage());