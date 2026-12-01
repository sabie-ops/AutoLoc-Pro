package test;
import java.util.Scanner;
import vehicules.Vehicule;

public class TestVehicule {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la marque : ");
        String marque = sc.nextLine();

        System.out.print("Entrez le modèle : ");
        String modele = sc.nextLine();

        Vehicule v0;
        v0 = new Vehicule("KEDLDEO0",marque,modele,40,35,true);
        System.out.println(v0);
        v0.rouler(250);
        System.out.println("Après 250 km :");
        System.out.println(v0);

        Vehicule v1;
        v1= new Vehicule();
        System.out.println(v1);

        Vehicule v2;
        v2 = new Vehicule(v1);
        System.out.println(v2);
    }
}
