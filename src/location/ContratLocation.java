package location;
import clients.Client;
import vehicules.Vehicule;
/**
 * Représente un contrat de location entre un client
 * et un véhicule pour une période déterminée.
 * Un contrat peut être clôturé lors de la restitution du véhicule.
 *
 *
 */
public class ContratLocation {
    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;
    // Constructeur
    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours) {
        client = c;
        vehicule = v;
        vehicule.reserver(c, dureeJours);
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
    }
    //Getters
    public Client getClient() {
        return client;
    }
    public int getDateDebut() {
        return dateDebut;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }
    public boolean isCloture() {
        return cloture;
    }
    //Setters
    public void setVehicule(Vehicule vehicule) {
        this.vehicule = vehicule;
    }

    public void setClient(Client client) {
        this.client = client;
    }


    public void setDateDebut(int dateDebut) {
        this.dateDebut = dateDebut;
    }

    public void setDureeJours(int dureeJours) {
        this.dureeJours = dureeJours;
    }

    public void setCloture(boolean cloture) {
        this.cloture = cloture;
    }

    // Calculer le montant total
    public double calculerMontantTotal(){
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise());
    }

    // Clôturer un contrat
    public void cloturerContrat() {
        vehicule.libererReservation();
        cloture = true;
    }
}
