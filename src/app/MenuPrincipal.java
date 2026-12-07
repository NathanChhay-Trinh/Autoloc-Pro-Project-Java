package app;
import java.util.Scanner;
import location.AgenceLocation;
import vehicules.*;
import clients.Client;
import clients.Entreprise;
import clients.Particulier;
/**
 * Point d'entrée de l'application.
 * Cette classe affiche les menus et permet à l'utilisateur
 * d'interagir avec l'agence de location.
 *
 *
 */

public class MenuPrincipal {
    public static void main(String[] args) {
        // jeu de données de démonstration
        AgenceLocation agence = new AgenceLocation(10, 10, 10);
        Particulier particulier = new Particulier(
                "Dupont",
                "Jean",
                "PERMIS001",
                "0601020304",
                1995,
                true
        );

        Entreprise entreprise = new Entreprise(
                "Martin",
                "Sophie",
                "PERMIS002",
                "0611223344",
                1985,
                "TechCorp",
                "12345678900012"
        );

        Voiture voiture = new Voiture(
                "AA-123-AA",
                "Renault",
                "Clio",
                50.0,
                5,
                "Essence",
                false
        );

        Moto moto = new Moto(
                "BB-456-BB",
                "Yamaha",
                "MT-07",
                40.0,
                689
        );

        Utilitaire utilitaire = new Utilitaire(
                "CC-789-CC",
                "Renault",
                "Master",
                80.0,
                12,
                1500
        );

        VehiculeLuxe vehiculeluxe = new VehiculeLuxe(
                "DD-111-DD",
                "Mercedes",
                "Classe S",
                200.0,
                5,
                "Diesel",
                true,
                true,
                new String[]{"GPS", "Cuir", "Toit ouvrant"}
        );

        Voiture entretien = new Voiture(
                "EE-222-EE",
                "Peugeot",
                "308",
                55.0,
                5,
                "Diesel",
                false
        );

// véhicule nécessitant un entretien
        entretien.rouler(12000);
        entretien.setEtat(EtatVehicule.EN_MAINTENANCE);

        agence.ajouterVehicule(voiture);
        agence.ajouterVehicule(moto);
        agence.ajouterVehicule(utilitaire);
        agence.ajouterVehicule(vehiculeluxe);
        agence.ajouterVehicule(entretien);

        agence.ajouterClient(particulier);
        agence.ajouterClient(entreprise);

        Scanner sc = new Scanner(System.in);

        int choix;
        do {

            System.out.println("1 - Ajouter un véhicule");
            System.out.println("2 - Ajouter un client");
            System.out.println("3 - Louer un véhicule");
            System.out.println("4 - Retourner un véhicule");
            System.out.println("5 - Afficher la flotte complète");
            System.out.println("6 - Afficher les véhicules disponibles");
            System.out.println("7 - Afficher les véhicules à entretenir");
            System.out.println("8 - Effectuer l'entretien d'un véhicule");
            System.out.println("9 - Afficher les statistiques de l'agence");
            System.out.println("10 - Afficher le catalogue par catégorie");
            System.out.println("0 - Quitter");
            choix = sc.nextInt();
            sc.nextLine();
            switch (choix) {
                // Ajouter un véhicule
                case 1:
                    Vehicule v;

                    System.out.println("Voulez-vous ajoutez : ");
                    System.out.println("1 - Voiture");
                    System.out.println("2 - Moto");
                    System.out.println("3 - Utilitaire");
                    int type = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Veuillez saisir l'immatriculation");
                    String immatriculation = sc.nextLine();

                    System.out.println("Veuillez saisir la marque");
                    String marque = sc.nextLine();

                    System.out.println("Veuillez saisir le modele");
                    String modele = sc.nextLine();

                    System.out.println("Veuillez saisir le tarif journalier");
                    double tarif = sc.nextDouble();
                    sc.nextLine();
                    switch (type) {
                        case 1 :
                            System.out.println("Veuillez saisir le nombre de places");
                            int places = sc.nextInt();
                            sc.nextLine();

                            System.out.println("Veuillez saisir le type de carburant");
                            String carburant = sc.nextLine();

                            System.out.println("Boite auto? (y/n)");
                            boolean auto = sc.nextLine().equalsIgnoreCase("y");

                            System.out.println("Est ce une voiture de luxe? (y/n)");
                            boolean luxe = sc.nextLine().equalsIgnoreCase("y");
                            if (luxe) {
                                System.out.println("Y a t il un chauffeur? (y/n)");
                                boolean chauffeur = sc.nextLine().equalsIgnoreCase("y");

                                System.out.println("Combien d'option");
                                int nbOptions = sc.nextInt();
                                sc.nextLine();
                                String[] options = new String[nbOptions];

                                for (int i = 0; i < nbOptions; i++) {
                                    System.out.print("Option " + (i + 1) + " : ");
                                    options[i] = sc.nextLine();
                                }
                                v = new VehiculeLuxe(immatriculation, marque, modele, tarif, places, carburant, auto, chauffeur, options);
                                agence.ajouterVehicule(v);
                            }else {
                                v = new Voiture(immatriculation, marque, modele, tarif, places, carburant, auto);
                                agence.ajouterVehicule(v);
                            }
                            break;
                        case 2 :
                            System.out.println("Veuillez saisir le nombre de cylindrees");
                            int cylindree = sc.nextInt();
                            sc.nextLine();
                            v = new Moto(immatriculation, marque, modele, tarif, cylindree);
                            agence.ajouterVehicule(v);
                            break;
                        case 3 :
                            System.out.println("Veuillez saisir le volume");
                            int volume = sc.nextInt();
                            sc.nextLine();
                            System.out.println("Veuillez la capacité");
                            int capacite = sc.nextInt();
                            sc.nextLine();
                            v = new Utilitaire(immatriculation, marque, modele, tarif, volume, capacite);
                            agence.ajouterVehicule(v);
                            break;
                    }

                    break;
                    // Ajouter un client
                case 2:
                    Client c;

                    System.out.println("Voulez-vous ajouter :");
                    System.out.println("1 - Particulier");
                    System.out.println("2 - Entreprise");

                    int typeClient = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Veuillez saisir le nom");
                    String nom = sc.nextLine();

                    System.out.println("Veuillez saisir le prénom");
                    String prenom = sc.nextLine();

                    System.out.println("Veuillez saisir le numéro de permis");
                    String numeroPermis = sc.nextLine();

                    System.out.println("Veuillez saisir le téléphone");
                    String telephone = sc.nextLine();

                    System.out.println("Veuillez saisir l'année de naissance");
                    int anneeNaissance = sc.nextInt();
                    sc.nextLine();

                    switch (typeClient) {

                        case 1:
                            System.out.println("Assuré depuis plus d'un an ? (y/n)");
                            boolean assurePlusUnAn =
                                    sc.nextLine().equalsIgnoreCase("y");

                            c = new Particulier(nom, prenom, numeroPermis, telephone, anneeNaissance, assurePlusUnAn);

                            agence.ajouterClient(c);
                            break;

                        case 2:
                            System.out.println("Veuillez saisir la raison sociale");
                            String raisonSociale = sc.nextLine();

                            System.out.println("Veuillez saisir le numéro SIRET");
                            String siret = sc.nextLine();

                            c = new Entreprise(nom, prenom, numeroPermis, telephone, anneeNaissance, raisonSociale, siret);

                            agence.ajouterClient(c);
                            break;

                        default:
                            System.out.println("Type de client invalide");
                    }

                    break;
                    // Louer un véhicule
                case 3:
                    System.out.println("Veuillez saisir le client (numéro de permis)");
                    String numeropermis = sc.nextLine();

                    Client cLouer = agence.rechercherClientParPermis(numeropermis);

                    System.out.println("Veuillez saisir le véhicule (immatriculation)");
                    String immat = sc.nextLine();

                    Vehicule vLouer = agence.rechercherParImmatriculation(immat);

                    System.out.println("Veuillez saisir la date de debut");
                    int dateDebut = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Veuillez saisir la duree");
                    int duree = sc.nextInt();
                    sc.nextLine();
                    if (cLouer != null && vLouer != null) agence.louerVehicule(cLouer, vLouer, dateDebut, duree);
                    break;
                    // Libérer un véhicule
                case 4:
                    System.out.println("Veuillez saisir le véhicule (immatriculation)");
                    String immatLiberer = sc.nextLine();
                    agence.retournerVehicule(immatLiberer);
                    break;
                    // Afficher la flotte
                case 5:
                    agence.afficherFlotte();
                    break;
                    // Afficher les véhicules disponibles
                case 6:
                    agence.afficherVehiculesDisponibles();
                    break;
                    // Afficher les véhicules à entretenir
                case 7:
                    agence.afficherVehiculesAEntretenir();
                    break;
                    // Effectuer un entretien
                case 8:
                    System.out.println("Veuillez saisir le véhicule (immatriculation)");
                    String immatEntretenir = sc.nextLine();
                    agence.effectuerEntretien(immatEntretenir);
                    break;
                    // Afficher les statistiques
                case 9:
                    agence.afficherStatistiques();
                    break;
                    // Afficher le catalogue par catégorie
                case 10:
                    agence.afficherCatalogueParCategorie();
                    break;
                    // Fermer l'application
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide");
            }

        } while (choix != 0);

                sc.close();
            }

}
