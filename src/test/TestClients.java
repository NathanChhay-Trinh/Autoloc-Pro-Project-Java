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
        Client[] flotte = {
                new Particulier("Martin", "Jean", "PERMIS001", "0612345678", 1997, true),
                new Entreprise("Bernard", "Julie", "PERMIS004", "0645678901", 1990, "Bernard Services", "98765432100012")
        };
        for (Client c : flotte) {
            System.out.println(c);
            if (c instanceof Entreprise) {
                Entreprise e = (Entreprise) c; // downcast explicite
                System.out.println("Remise appliquée : " + e.calculerRemise() + " pour l'entreprise");
            }
        }
        for (Client c : flotte) {
            if (c instanceof Particulier) {
                Particulier p = (Particulier) c; // downcast explicite
                System.out.println("Remise appliquée : " + p.calculerRemise() + " pour le particulier");
            }
        }
    }
}
