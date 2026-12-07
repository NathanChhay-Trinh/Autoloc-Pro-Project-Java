package test;

import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.VehiculeLuxe;
import vehicules.Utilitaire;
import vehicules.EtatVehicule;
import java.util.Scanner;
import interfaces.Maintenable;

public class TestVehicules {

    public static void main(String[] args) {

        System.out.println("=== TEST ETAPE 1 : VEHICULES ===");
        Voiture v1 = new Voiture();
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la marque : ");
        String marque = sc.nextLine();

        System.out.print("Entrez le modele : ");
        String modele = sc.nextLine();
        Vehicule v2 = new Voiture("AB-123-CD",marque, modele,  35.0, 5, "Diesel", true);
        v2.rouler(250);
        Vehicule v3 = new Voiture("AB-123-CD",marque, modele,  35.0, 5, "Diesel", true);
        sc.close();

        System.out.println("=== TEST ETAPE 2 : VEHICULES ===");
        System.out.println(Vehicule.getCompteurVehicules()+" véhicules ont été créés.");
        Moto v4 = new Moto("AB-123-CD",marque, modele,  35.0, 4);
        System.out.println("== : " + (v2 == v3));
        System.out.println("Equals : " + v2.equals(v3));
        System.out.println("Hash code: " + v2.hashCode());
        System.out.println(Vehicule.getCompteurVehicules()+" véhicules ont été créés.");
        v4.setKilometrage(-1);
        v4.setTarifJournalier(-1);
        Vehicule[] Vehicules = {v1, v2, v3};
        for (Vehicule vehicule : Vehicules) {
            System.out.println(vehicule);
        }

        System.out.println("=== TEST ETAPE 3 : VEHICULES ===");
        Vehicule[] flotte = {
                new Voiture("AA-111-BB","Peugeot","308",45.0,5,"Essence",false),
                new Moto("AA-222-BB","Yamaha","MT-07",30.0,689),
                new Utilitaire("AA-333-BB","Renault","Master",60.0,12.0,1200),
                new VehiculeLuxe("AA-444-BB","Mercedes","Classe S",250.0,4,"Essence",true,true, new String[]{"WiFi","Bar"})
        };

        for (Vehicule v : flotte) {
            System.out.println(v);
        }

        System.out.println("=== TEST MOTO ===");
        for (Vehicule v : flotte) {
            if (v instanceof Moto) {
                Moto m = (Moto) v;

                System.out.println(m);   // downcast explicite
                System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
                System.out.println("Catégorie : " + m.getCategorie());
                System.out.println("Tarif 5 jours : " + m.calculerTarifLocation(5));
                m.rouler(15000);
            }
        }

        for (Vehicule v : flotte) {

            if (v instanceof Voiture) {
                if (v.getClass() == VehiculeLuxe.class) {
                    System.out.println("=== TEST VEHICULE DE LUXE ===");
                }
                else {
                    System.out.println("=== TEST VOITURE ===");
                }
                Voiture vo = (Voiture) v;
                System.out.println(vo);
                System.out.println("Tarif 5 jours : " + vo.calculerTarifLocation(5));
                System.out.println("Tarif 10 jours (réduction) : " + vo.calculerTarifLocation(10));
                vo.rouler(15000);
                System.out.println("Entretien nécessaire : " + vo.necessiteEntretien());
                vo.effectuerEntretien();
                System.out.println("Après entretien : " + vo.isDisponible()); //Le seul disponible

                System.out.println("Assuré : " + vo.estAssure());
                vo.souscrireAssurance(500);
                System.out.println("Assuré après souscription : " + vo.estAssure());
                System.out.println("Prime assurance : " + vo.calculerPrimeAssurance());

                System.out.println("Disponible : " + vo.estDisponiblePourReservation());
                vo.setEtat(EtatVehicule.LOUE);
                System.out.println("Disponible après location : " + vo.estDisponiblePourReservation());
                vo.libererReservation();
                System.out.println("Disponible après libération : " + vo.estDisponiblePourReservation());
            }
        }
        System.out.println("=== TEST UTILITAIRE ===");

        for (Vehicule v : flotte) {
            if (v instanceof  Utilitaire) {
                Utilitaire u = (Utilitaire) v;
                System.out.println("Peut transporter 500 kg : " + u.peutTransporter(500));
                System.out.println("Peut transporter 2000 kg : " + u.peutTransporter(2000));
                System.out.println("Tarif 3 jours : " + u.calculerTarifLocation(3));
                u.rouler(5000);
            }
        }

        for (Vehicule v : Vehicules) {
            if (v instanceof Maintenable) {
                Maintenable m = (Maintenable) v;

                if (m.necessiteEntretien()) {
                    System.out.println(v);
                }
            }
        }




    }
}
