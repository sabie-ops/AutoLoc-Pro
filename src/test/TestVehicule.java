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

        Scanner sc = new Scanner(System.in);

//        System.out.print("Entrez la marque : ");
//        String marque = sc.nextLine();
//
//        System.out.print("Entrez le modèle : ");
//        String modele = sc.nextLine();
//
//        Vehicule v0;
//        v0 = new Vehicule("KEDLDEO0",marque,modele,40,35,true);
//        System.out.println(v0);
//
//        Vehicule v2;
//        v2 = new Vehicule(v0);
//
//        v0.rouler(250);
//        System.out.println("Après 250 km :" + v0.getKilometrage());
//
//        Vehicule v1;
//        v1= new Vehicule();
//        System.out.println(v1);
//
//
//        System.out.println(v2);
//
//        System.out.println(v2.equals(v1));
//        System.out.println(v2.equals(v0));
//
//
//        Vehicule[] tabVehicules = {
//                new Vehicule("AA-111-AA", "Renault", "Clio", 10000, 35, true),
//                new Vehicule("BB-222-BB", "Peugeot", "208", 5000, 40, true),
//                new Vehicule("CC-333-CC", "Citroen", "C3", 15000, 30, false)
//        };
//
//        for (Vehicule v : tabVehicules) {
//            System.out.println(v);
//        }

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
