package test;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import location.AgenceLocation;
import location.ContratLocation;
import vehicules.EtatVehicule;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

// Classe pour tester l'agence
public class TestAgence {

    // Compteurs des tests
    private static int reussis = 0;
    private static int echoues = 0;

    // Vérifie le résultat
    private static void verifier(String description, boolean condition) {
        if (condition) {
            reussis++;
            System.out.println("  [OK]    " + description);
        } else {
            echoues++;
            System.out.println("  [ECHEC] " + description);
        }
    }

    // Affiche un titre
    private static void titre(String texte) {
        System.out.println("\n=== " + texte + " ===");
    }

    // Programme principal
    public static void main(String[] args) {

        // Création de l'agence
        AgenceLocation agence = new AgenceLocation(5, 3, 10);

        // Création des véhicules
        Vehicule peugeot = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false);
        Vehicule yamaha = new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689);
        Vehicule master = new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200);
        Vehicule mercedes = new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence",
                true, true, new String[]{"WiFi", "Bar"});

        // Création des clients
        Client alice = new Particulier("Martin", "Alice", "P-001", "0600000001", 1995, true);
        Client societe = new Entreprise("Durand", "Paul", "P-002", "0600000002", 1980, "Durand SA", "12345678900011");

        // Test de l'ajout des véhicules
        titre("1. Ajout de véhicules");
        verifier("Ajout Peugeot 308", agence.ajouterVehicule(peugeot));
        verifier("Ajout Yamaha MT-07", agence.ajouterVehicule(yamaha));
        verifier("Ajout Renault Master", agence.ajouterVehicule(master));
        verifier("Ajout Mercedes Classe S", agence.ajouterVehicule(mercedes));
        verifier("Doublon d'immatriculation refusé",
                !agence.ajouterVehicule(new Voiture("AA-111-BB", "Citroen", "C3", 35.0, 5, "Diesel", false)));
        verifier("Ajout d'un 5e véhicule",
                agence.ajouterVehicule(new Voiture("AA-555-BB", "Renault", "Clio", 35.0, 5, "Essence", true)));
        verifier("Flotte pleine : 6e véhicule refusé",
                !agence.ajouterVehicule(new Voiture("AA-666-BB", "Fiat", "500", 30.0, 4, "Essence", false)));
        verifier("Véhicule null refusé", !agence.ajouterVehicule(null));
        verifier("Le 5e véhicule est bien dans la flotte", agence.rechercherParImmatriculation("AA-555-BB") != null);
        verifier("Le 6e véhicule n'est pas dans la flotte", agence.rechercherParImmatriculation("AA-666-BB") == null);

        // Test de l'ajout des clients
        titre("2. Ajout de clients");
        verifier("Ajout du particulier", agence.ajouterClient(alice));
        verifier("Ajout de l'entreprise", agence.ajouterClient(societe));
        verifier("Doublon de permis refusé",
                !agence.ajouterClient(new Particulier("Autre", "Nom", "P-001", "0600000009", 1990, false)));
        verifier("Le client P-001 est bien enregistré", agence.rechercherClientParPermis("P-001") == alice);

        // Test des recherches
        titre("3. Recherches");
        verifier("Recherche véhicule existant", agence.rechercherParImmatriculation("AA-222-BB") == yamaha);
        verifier("Recherche insensible à la casse", agence.rechercherParImmatriculation("aa-222-bb") == yamaha);
        verifier("Recherche véhicule inexistant -> null", agence.rechercherParImmatriculation("ZZ-000-ZZ") == null);
        verifier("Recherche client existant", agence.rechercherClientParPermis("P-002") == societe);
        verifier("Recherche client inexistant -> null", agence.rechercherClientParPermis("P-999") == null);

        // Test des affichages
        titre("4. Affichages");
        agence.afficherFlotte();
        agence.compterVehiculesParCategorie();
        agence.afficherCatalogueParCategorie();

        // Test d'une location
        titre("5. Location");
        ContratLocation contrat = agence.louerVehicule(alice, peugeot, 10, 3);
        verifier("Contrat créé", contrat != null);
        verifier("Véhicule à l'état LOUE", peugeot.getEtat() == EtatVehicule.LOUE);
        verifier("Montant = 45 x 3 x (1 - 0.05) = 128.25",
                contrat != null && Math.abs(contrat.calculerMontantTotal() - 128.25) < 0.001);
        verifier("Véhicule loué absent des disponibles", !peugeot.isDisponible());
        agence.afficherVehiculesDisponibles();

        // Test des refus de location
        titre("6. Refus de location");
        verifier("Véhicule déjà loué refusé", agence.louerVehicule(societe, peugeot, 12, 2) == null);
        verifier("Durée négative refusée", agence.louerVehicule(societe, yamaha, 12, -1) == null);
        verifier("Date invalide refusée", agence.louerVehicule(societe, yamaha, 400, 2) == null);
        verifier("Client null refusé", agence.louerVehicule(null, yamaha, 12, 2) == null);
        verifier("Véhicule null refusé", agence.louerVehicule(societe, null, 12, 2) == null);
        verifier("La moto est restée DISPONIBLE après les refus", yamaha.getEtat() == EtatVehicule.DISPONIBLE);
        verifier("Le véhicule déjà loué est resté LOUE", peugeot.getEtat() == EtatVehicule.LOUE);

        // Test de l'entretien
        titre("7. Entretien");
        yamaha.rouler(10500);
        agence.afficherVehiculesAEntretenir();
        verifier("Entretien d'un véhicule loué refusé", !agence.effectuerEntretien("AA-111-BB"));
        verifier("Entretien d'un véhicule inconnu refusé", !agence.effectuerEntretien("ZZ-000-ZZ"));
        verifier("Entretien de la moto effectué", agence.effectuerEntretien("AA-222-BB"));
        verifier("Moto de nouveau DISPONIBLE après entretien", yamaha.getEtat() == EtatVehicule.DISPONIBLE);
        agence.afficherVehiculesAEntretenir();

        // Affichage des statistiques
        titre("8. Statistiques (contrat en cours)");
        agence.afficherStatistiques();

        // Test du retour
        titre("9. Retour du véhicule");
        verifier("Retour du véhicule loué", agence.retournerVehicule("AA-111-BB"));
        verifier("Véhicule de nouveau DISPONIBLE", peugeot.getEtat() == EtatVehicule.DISPONIBLE);
        verifier("Second retour refusé (plus de contrat en cours)", !agence.retournerVehicule("AA-111-BB"));
        verifier("Retour d'un véhicule inconnu refusé", !agence.retournerVehicule("ZZ-000-ZZ"));

        // Statistiques après retour
        titre("10. Statistiques (CA = 128.25 attendu)");
        agence.afficherStatistiques();

        // Test de l'historique
        titre("11. Historique");
        verifier("Nouvelle location du véhicule de luxe",
                agence.louerVehicule(societe, mercedes, 20, 2) != null);
        agence.afficherHistoriqueClient("P-002");
        agence.afficherHistoriqueClient("P-001");
        agence.afficherHistoriqueClient("P-999");

        // Affichage du bilan
        System.out.println("\n=== BILAN : " + reussis + " réussi(s), " + echoues + " échec(s) ===");
    }
}