
package test;

import clients.Client;
import clients.Particulier;
import clients.Entreprise;
import location.AgenceLocation;
import location.ContratLocation;
import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;

public class TestAgence {

    public static void main(String[] args) {

        System.out.println("=== TEST AGENCE ===");

        // Création de l'agence
        AgenceLocation agence = new AgenceLocation(5, 3, 10);

        // Création des véhicules
        Vehicule v1 = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false);
        Vehicule v2 = new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689);
        Vehicule v3 = new Voiture("AA-333-BB", "Renault", "Clio", 35.0, 5, "Diesel", true);

        // Création des clients
        Client c1 = new Particulier("Martin", "Alice", "P-001", "0600000001", 1995, true);
        Client c2 = new Entreprise("Durand", "Paul", "P-002", "0600000002", 1980, "Durand SA", "12345678900011");

        System.out.println("=== AJOUT ===");

        // Ajout des véhicules
        agence.ajouterVehicule(v1);
        agence.ajouterVehicule(v2);
        agence.ajouterVehicule(v3);

        // Ajout des clients
        agence.ajouterClient(c1);
        agence.ajouterClient(c2);

        agence.afficherFlotte();

        System.out.println("=== LOCATION ===");

        // Location d'un véhicule
        ContratLocation contrat = agence.louerVehicule(c1, v1, 10, 3);

        System.out.println("Contrat créé : " + (contrat != null));
        System.out.println("Véhicule loué : " + v1.getEtat());

        // Affichage des véhicules disponibles
        agence.afficherVehiculesDisponibles();

        System.out.println("=== STATISTIQUES ===");

        // Affichage des statistiques
        agence.afficherStatistiques();

        System.out.println("=== CLOTURE ===");

        // Retour du véhicule
        agence.retournerVehicule("AA-111-BB");

        System.out.println("Véhicule après retour : " + v1.getEtat());

        // Affichage des statistiques finales
        agence.afficherStatistiques();

        System.out.println("=== FIN DU TEST ===");
    }
}