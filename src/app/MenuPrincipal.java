package app;

import java.util.Scanner;
import location.AgenceLocation;

public class MenuPrincipal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n========== AUTOLOC PRO ==========");
            System.out.println("1. Ajouter un véhicule");
            System.out.println("2. Ajouter un client");
            System.out.println("3. Louer un véhicule");
            System.out.println("4. Retourner un véhicule");
            System.out.println("5. Afficher la flotte complète");
            System.out.println("6. Afficher les véhicules disponibles");
            System.out.println("7. Afficher les véhicules à entretenir");
            System.out.println("8. Effectuer l'entretien d'un véhicule");
            System.out.println("9. Afficher les statistiques de l'agence");
            System.out.println("10. Afficher le catalogue par catégorie");
            System.out.println("0. Quitter");

            System.out.print("Votre choix : ");
            choix = sc.nextInt();

            switch (choix) {

                case 1:
                    System.out.println("Ajouter un véhicule");
                    break;

                case 2:
                    System.out.println("Ajouter un client");
                    break;

                case 3:
                    System.out.println("Louer un véhicule");
                    break;

                case 4:
                    System.out.println("Retourner un véhicule");
                    break;

                case 5:
                    System.out.println("Afficher la flotte");
                    break;

                case 6:
                    System.out.println("Afficher les véhicules disponibles");
                    break;

                case 7:
                    System.out.println("Afficher les véhicules à entretenir");
                    break;

                case 8:
                    System.out.println("Effectuer l'entretien");
                    break;

                case 9:
                    System.out.println("Afficher les statistiques");
                    break;

                case 10:
                    System.out.println("Afficher le catalogue");
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);

        sc.close();
    }
}
