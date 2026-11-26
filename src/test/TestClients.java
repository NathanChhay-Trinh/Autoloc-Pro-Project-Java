import clients.Client;
import clients.Particulier;
import clients.Entreprise;

public class TestClients {

    public static void main(String[] args) {

        System.out.println("=== TEST ETAPE 2 : CLIENTS ===");

        // Test des constructeurs
        Client c1 = new Client();
        Client c2 = new Client(
                "Dupont", "Marie", "P12345",
                "0612345678", 2000
        );
        Client c3 = new Client(c2);

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        // Test des getters
        System.out.println("\n=== GETTERS ===");
        System.out.println("Nom : " + c2.getNom());
        System.out.println("Prenom : " + c2.getPrenom());
        System.out.println("Permis : " + c2.getNumeroPermis());
        System.out.println("Telephone : " + c2.getTelephone());

        // Test des setters
        System.out.println("\n=== SETTERS ===");
        c2.setNom("Martin");
        c2.setTelephone("0699999999");
        System.out.println(c2);

        // Test de equals
        System.out.println("\n=== EQUALS ===");
        Client c4 = new Client(
                "Autre", "Client", "P12345",
                "0600000000", 1995
        );