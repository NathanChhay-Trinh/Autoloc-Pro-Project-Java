
package test;

import clients.Client;
import clients.Particulier;
import clients.Entreprise;

public class TestClients {

    public static void main(String[] args) {

        Particulier p = new Particulier(
                "Dupont", "Marie", "P12345",
                "0612345678", 2000, true
        );

        Entreprise e = new Entreprise(
                "Martin", "Paul", "E98765",
                "0698765432", 1985,
                "Martin SARL", "12345678900011"
        );

        System.out.println(p);
        System.out.println(e);

        System.out.println("Age : " + p.calculerAge(2026));

        System.out.println("Remise particulier : "
                + p.calculerRemise() * 100 + "%");

        System.out.println("Remise entreprise : "
                + e.calculerRemise() * 100 + "%");

        Client copie = new Client(p);

        System.out.println("Copie egale : "
                + p.equals(copie));

        System.out.println("Nombre de clients : "
                + Client.getCompteurClients());
    }
}
