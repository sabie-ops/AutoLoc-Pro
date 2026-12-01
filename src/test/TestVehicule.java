package test;
import java.util.Scanner;

import clients.Client;
import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;
public class TestVehicule {
    public static void main(String[] args){

        Scanner sc0 = new Scanner(System.in);

        System.out.print("Entrez la marque : ");
        String marque0 = sc0.nextLine();

        System.out.print("Entrez le modèle : ");
        String modele0 = sc0.nextLine();

        Vehicule v0 = new Voiture(
                "KEDLDEO0",
                marque0,
                modele0,
                35,
                5,
                "Essence",
                false
        );

        Scanner sc1 = new Scanner(System.in);

        System.out.print("Entrez la marque : ");
        String marque1 = sc1.nextLine();

        System.out.print("Entrez le modèle : ");
        String modele1 = sc1.nextLine();

        Vehicule v1 = new Voiture(
                "KEDLDEO0",
                marque1,
                modele1,
                30,
                4,
                "Essence",
                false
        );

        System.out.println(v0);
        System.out.println(v1);
        System.out.println(v0.equals(v1));

        Vehicule[] tabVehicules = {
                new Voiture("AA-111-BB","Peugeot","308",45.0,5,"Essence",false),
                new Moto("AA-222-BB","Yamaha","MT-07",30.0,689),
                new Utilitaire("AA-333-BB","Renault","Master",60.0,12.0,1200)
        };

        for (Vehicule v : tabVehicules) {
            System.out.println(v);
        }

        System.out.println(" ");

        Vehicule[] flotte = {
                new Voiture("AA-111-BB","Peugeot","308",45.0,5,"Essence",false),
                new Moto("AA-222-BB","Yamaha","MT-07",30.0,689),
                new Utilitaire("AA-333-BB","Renault","Master",60.0,12.0,1200),
                new VehiculeLuxe("AA-444-BB","Mercedes","Classe S",250.0,4,"Essence",true,
                        true, new String[]{"WiFi","Bar"})
        };
        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Moto) {
                Moto m = (Moto) v; // downcast explicite
                System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
        }

        System.out.println("le compteur est : "+ Vehicule.getCompteurVehicules() );
    }
}
