
package location;

import clients.Client;
import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;
import vehicules.EtatVehicule;
import interfaces.Maintenable;
/**
 * Gère l'ensemble des clients, véhicules et contrats
 * de l'agence de location.
 * Cette classe constitue le cœur de l'application.
 *
 *
 */
public class AgenceLocation {

    // Tableaux et compteurs
    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;

    private int nbVehicules;
    private int nbClients;
    private int nbContrats;

    // Constructeur
    public AgenceLocation(int capV, int capC, int capCo) {
        flotte = new Vehicule[capV];
        clients = new Client[capC];
        contrats = new ContratLocation[capCo];

        nbVehicules = 0;
        nbClients = 0;
        nbContrats = 0;
    }

    // Recherche d'un véhicule par immatriculation
    public Vehicule rechercherParImmatriculation(String immat) {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getImmatriculation().equals(immat)) {
                return flotte[i];
            }
        }
        return null;
    }

    // Recherche d'un client par numéro de permis
    public Client rechercherClientParPermis(String numeroPermis) {
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNumeroPermis().equals(numeroPermis)) {
                return clients[i];
            }
        }
        return null;
    }

    // Ajouter un véhicule
    public boolean ajouterVehicule(Vehicule v) {
        if (v == null) {
            return false;
        }

        if (nbVehicules >= flotte.length) {
            System.out.println("La flotte est pleine.");
            return false;
        }

        if (rechercherParImmatriculation(v.getImmatriculation()) != null) {
            System.out.println("Ce véhicule existe déjà.");
            return false;
        }

        flotte[nbVehicules] = v;
        nbVehicules++;

        System.out.println("Véhicule ajouté avec succès.");
        return true;
    }

    // Ajouter un client
    public boolean ajouterClient(Client c) {
        if (c == null) {
            return false;
        }

        if (nbClients >= clients.length) {
            System.out.println("Le tableau des clients est plein.");
            return false;
        }

        if (rechercherClientParPermis(c.getNumeroPermis()) != null) {
            System.out.println("Ce client existe déjà.");
            return false;
        }

        clients[nbClients] = c;
        nbClients++;

        System.out.println("Client ajouté avec succès.");
        return true;
    }

    // Afficher toute la flotte
    public void afficherFlotte() {
        System.out.println("===== FLOTTE DE VEHICULES =====");

        for (int i = 0; i < nbVehicules; i++) {
            System.out.println(flotte[i]);
        }
    }

    // Afficher les véhicules disponibles
    public void afficherVehiculesDisponibles() {
        System.out.println("===== VEHICULES DISPONIBLES =====");

        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getEtat() == EtatVehicule.DISPONIBLE) {
                System.out.println(flotte[i]);
            }
        }
    }

    // Louer un véhicule
    public ContratLocation louerVehicule(
            Client c, Vehicule v, int dateDebut, int duree) {

        if (c == null || v == null) {
            System.out.println("Client ou véhicule invalide.");
            return null;
        }

        if (rechercherClientParPermis(c.getNumeroPermis()) == null) {
            System.out.println("Ce client n'est pas enregistré.");
            return null;
        }

        if (rechercherParImmatriculation(v.getImmatriculation()) == null) {
            System.out.println("Ce véhicule n'est pas enregistré.");
            return null;
        }

        if (v.getEtat() != EtatVehicule.DISPONIBLE) {
            System.out.println("Ce véhicule n'est pas disponible.");
            return null;
        }

        if (duree <= 0 || dateDebut < 1 || dateDebut > 365) {
            System.out.println("Date ou durée invalide.");
            return null;
        }

        if (nbContrats >= contrats.length) {
            System.out.println("Impossible : tableau des contrats plein.");
            return null;
        }

        ContratLocation contrat =
                new ContratLocation(c, v, dateDebut, duree);

        contrats[nbContrats] = contrat;
        nbContrats++;

        System.out.println("Location enregistrée avec succès.");
        return contrat;
    }

    // Retourner un véhicule
    public boolean retournerVehicule(String immat) {
        Vehicule v = rechercherParImmatriculation(immat);

        if (v == null) {
            System.out.println("Véhicule introuvable.");
            return false;
        }

        for (int i = 0; i < nbContrats; i++) {
            ContratLocation contrat = contrats[i];

            if (contrat.getVehicule().equals(v)
                    && !contrat.isCloture()) {

                contrat.cloturerContrat();
                System.out.println("Véhicule retourné avec succès.");
                return true;
            }
        }

        System.out.println("Aucun contrat actif pour ce véhicule.");
        return false;
    }

    // Afficher les statistiques
    public void afficherStatistiques() {
        double chiffreAffaires = 0;
        int nbLoues = 0;
        int nbAEntretenir = 0;

        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].isCloture()) {
                chiffreAffaires += contrats[i].calculerMontantTotal();
            }
        }

        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getEtat() == EtatVehicule.LOUE) {
                nbLoues++;
            }

            if (flotte[i] instanceof Maintenable) {
                Maintenable m = (Maintenable) flotte[i];

                if (m.necessiteEntretien()) {
                    nbAEntretenir++;
                }
            }
        }

        double tauxOccupation = 0;

        if (nbVehicules > 0) {
            tauxOccupation = (double) nbLoues / nbVehicules * 100;
        }

        System.out.println("===== STATISTIQUES DE L'AGENCE =====");
        System.out.printf("Chiffre d'affaires : %.2f EUR%n", chiffreAffaires);
        System.out.printf("Taux d'occupation : %.2f%%%n", tauxOccupation);
        System.out.println("Véhicules à réviser : " + nbAEntretenir);
    }

    // Compter les véhicules par catégorie
    public void compterVehiculesParCategorie() {
        int voitures = 0;
        int motos = 0;
        int utilitaires = 0;
        int vehiculesLuxe = 0;

        for (int i = 0; i < nbVehicules; i++) {
            Vehicule v = flotte[i];

            if (v instanceof VehiculeLuxe) {
                vehiculesLuxe++;
            } else if (v instanceof Voiture) {
                voitures++;
            } else if (v instanceof Moto) {
                motos++;
            } else if (v instanceof Utilitaire) {
                utilitaires++;
            }
        }

        System.out.println("===== VEHICULES PAR CATEGORIE =====");
        System.out.println("Voitures : " + voitures);
        System.out.println("Motos : " + motos);
        System.out.println("Utilitaires : " + utilitaires);
        System.out.println("Véhicules de luxe : " + vehiculesLuxe);
    }

    // Afficher les véhicules à entretenir
    public void afficherVehiculesAEntretenir() {
        System.out.println("===== VEHICULES A ENTRETENIR =====");

        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i] instanceof Maintenable) {
                Maintenable m = (Maintenable) flotte[i];

                if (m.necessiteEntretien()) {
                    System.out.println(flotte[i]);
                }
            }
        }
    }

    // Effectuer l'entretien d'un véhicule
    public boolean effectuerEntretien(String immat) {
        Vehicule v = rechercherParImmatriculation(immat);

        if (v == null) {
            System.out.println("Véhicule introuvable.");
            return false;
        }

        if (!(v instanceof Maintenable)) {
            System.out.println("Ce véhicule ne possède pas de maintenance.");
            return false;
        }

        Maintenable m = (Maintenable) v;

        if (!m.necessiteEntretien()) {
            System.out.println("Ce véhicule ne nécessite pas d'entretien.");
            return false;
        }

        if (v.getEtat() == EtatVehicule.LOUE) {
            System.out.println("Impossible : véhicule actuellement loué.");
            return false;
        }

        m.effectuerEntretien();
        System.out.println("Entretien effectué avec succès.");
        return true;
    }

    // Afficher le catalogue par catégorie
    public void afficherCatalogueParCategorie() {
        System.out.println("===== CATALOGUE PAR CATEGORIE =====");

        for (int i = 0; i < nbVehicules; i++) {
            System.out.println(
                    flotte[i].getCategorie() + " : " + flotte[i]
            );
        }
    }

    // Afficher l'historique d'un client
    public void afficherHistoriqueClient(String numeroPermis) {
        Client c = rechercherClientParPermis(numeroPermis);

        if (c == null) {
            System.out.println("Client introuvable.");
            return;
        }

        System.out.println("===== HISTORIQUE CLIENT =====");
        System.out.println(c);

        boolean trouve = false;

        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].getClient().equals(c)) {
                System.out.println(contrats[i]);
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("Aucun contrat pour ce client.");
        }
    }
}
