package test;
import clients.Client;
import clients.Particulier;
import clients.Entreprise;

public class TestClients {

    public static void main(String[] args) {
        System.out.println("===== TESTS 1 : CLIENTS =====");
        // contructeur par défaut
        Client client1 = new Client();
        System.out.println(client1);

        // constructeur d'initialisation
        Client client2 = new Client("Dupont", "Alice", "PERMIS123", "0612345678", 2002);
        System.out.println(client2);
        System.out.println("Âge : " + client2.calculerAge(2026));

        // constructeur par copie
        Client client3 = new Client(client2);
        System.out.println("Client copié : "+ client2 + " Âge : " + client2.calculerAge(2026));

        System.out.println("\n===== TESTS 2 : EQUAL CLIENTS =====");
        // Vérification de equals() et hashCode()
        Client client4 = new Client("Martin", "Paul", "PERMIS123", "0698765432", 1999);
        System.out.println("client2 == client4 : " + (client2 == client4));
        System.out.println("client2.equals(client4) : " + client2.equals(client4));
        System.out.println("Même hashCode : " + (client2.hashCode() == client4.hashCode()));

        System.out.println("\nRemise du client : " + client2.calculerRemise());
        System.out.println("Nombre de clients créés : " + Client.getCompteurClients());

        System.out.println("\n===== TESTS 3 : Polymorphisme =====");
        Client[] clients1 = {
                new Particulier("Martin", "Jean", "PERMIS001", "0612345678", 1997, true),
                new Entreprise("Bernard", "Julie", "PERMIS004", "0645678901", 1990, "Bernard Services", "98765432100012")
        };
        for (Client c : clients1) {

            System.out.println(c);

            if (c instanceof Particulier) {
                Particulier p = (Particulier) c;

                System.out.println("Type : Particulier");
                System.out.println("Remise appliquée : " + p.calculerRemise() + " pour le particulier");

            } else if (c instanceof Entreprise) {
                Entreprise e = (Entreprise) c;

                System.out.println("Type : Entreprise");
                System.out.println("Remise appliquée : " + e.calculerRemise() + " pour l'entreprise");
            }

            System.out.println("-------------------------");
        }
        Client[] clients = {
                new Particulier(
                        "Dupont", "Jean", "PERMIS001",
                        "0612345678", 1998, true
                ),

                new Entreprise(
                        "Martin", "Paul", "PERMIS002",
                        "0623456789", 1985,
                        "Martin Transport", "12345678900012"
                )
        };

        double tarifLocation = 500.0;

        for (Client c : clients) {

            double remise = c.calculerRemise();

            double montantFinal = tarifLocation * (1 - remise);

            System.out.println(c);
            System.out.println("Remise : " + remise * 100 + "%");
            System.out.println("Montant initial : " + tarifLocation + " EUR");
            System.out.println("Montant après remise : " + montantFinal + " EUR");

            System.out.println("-------------------------");
        }
    }
}
