package app;

import java.util.Scanner;
import location.AgenceLocation;
import location.ContratLocation;

import vehicules.Vehicule;
import vehicules.EtatVehicule;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;

public class MenuPrincipal {

    public static void main(String[] args) {

        AgenceLocation agence = new AgenceLocation(20, 20, 20);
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
            sc.nextLine();

            switch (choix) {

                case 1: {

                    System.out.println("Type de véhicule :");
                    System.out.println("1. Voiture");
                    System.out.println("2. Moto");
                    System.out.println("3. Utilitaire");

                    int type = Integer.parseInt(sc.nextLine());

                    System.out.print("Immatriculation : ");
                    String immat = sc.nextLine();

                    System.out.print("Marque : ");
                    String marque = sc.nextLine();

                    System.out.print("Modèle : ");
                    String modele = sc.nextLine();

                    System.out.print("Tarif journalier : ");
                    double tarif = Double.parseDouble(sc.nextLine());

                    Vehicule v = null;

                    switch (type) {

                        case 1:
                            v = new Voiture(
                                    immat,
                                    marque,
                                    modele,
                                    tarif,
                                    5,
                                    "Essence",
                                    false
                            );
                            break;


                        case 2:
                            System.out.print("Cylindrée : ");
                            int cylindree =
                                    Integer.parseInt(sc.nextLine());

                            v = new Moto(
                                    immat,
                                    marque,
                                    modele,
                                    tarif,
                                    cylindree
                            );
                            break;

                        case 3:
                            System.out.print("Volume utile : ");
                            double volume =
                                    Double.parseDouble(sc.nextLine());

                            System.out.print("Charge utile : ");
                            double charge =
                                    Double.parseDouble(sc.nextLine());

                            v = new Utilitaire(
                                    immat,
                                    marque,
                                    modele,
                                    tarif,
                                    volume,
                                    charge
                            );
                            break;
                    }

                    if (agence.ajouterVehicule(v)) {
                        System.out.println("Véhicule ajouté.");
                    } else {
                        System.out.println("Ajout refusé.");
                    }

                    break;
                }

                case 2: {

                    System.out.println("Type de client :");
                    System.out.println("1. Particulier");
                    System.out.println("2. Entreprise");

                    int typeClient = Integer.parseInt(sc.nextLine());

                    Client client = null;

                    if (typeClient == 1) {

                        System.out.print("Nom : ");
                        String nom = sc.nextLine();

                        System.out.print("Prenom : ");
                        String prenom = sc.nextLine();

                        System.out.print("Numéro permis : ");
                        String permis = sc.nextLine();

                        System.out.print("Telephone : ");
                        String telephone = sc.nextLine();

                        System.out.print("Annee de Naissance : ");
                        int anneeNaissance = Integer.parseInt(sc.nextLine());

                        client = new Particulier(
                                nom,
                                prenom,
                                permis,
                                telephone,
                                anneeNaissance,
                                true
                        );

                    } else if (typeClient == 2) {

                        System.out.print("Nom : ");
                        String nom = sc.nextLine();

                        System.out.print("Prenom : ");
                        String prenom = sc.nextLine();

                        System.out.print("Numéro permis : ");
                        String permis = sc.nextLine();

                        System.out.print("Telephone : ");
                        String telephone = sc.nextLine();

                        System.out.print("Annee de Naissance : ");
                        int anneeNaissance = Integer.parseInt(sc.nextLine());

                        System.out.print("Raison sociale : ");
                        String raison = sc.nextLine();

                        System.out.print("SIRET : ");
                        String siret = sc.nextLine();

                        client = new Entreprise(
                                nom,
                                prenom,
                                permis,
                                telephone,
                                anneeNaissance,
                                raison,
                                siret
                        );
                    }

                    if (agence.ajouterClient(client)) {
                        System.out.println("Client ajouté avec succès.");
                    } else {
                        System.out.println("Ajout refusé.");
                    }

                    break;
                }

                case 3: {

                    System.out.print("Numéro de permis : ");
                    String permis = sc.nextLine();

                    Client client =
                            agence.rechercherClientParPermis(permis);

                    System.out.print("Immatriculation : ");
                    String immat = sc.nextLine();

                    Vehicule vehicule =
                            agence.rechercherParImmatriculation(immat);

                    System.out.print("Date de début : ");
                    int dateDebut =
                            Integer.parseInt(sc.nextLine());

                    System.out.print("Durée (jours) : ");
                    int duree =
                            Integer.parseInt(sc.nextLine());

                    ContratLocation contrat =
                            agence.louerVehicule(
                                    client,
                                    vehicule,
                                    dateDebut,
                                    duree
                            );

                    if (contrat != null) {
                        System.out.println("Location créée.");
                    } else {
                        System.out.println("Échec de la location.");
                    }

                    break;
                }

                case 4: {

                    System.out.print("Immatriculation : ");
                    String immat = sc.nextLine();

                    boolean retour =
                            agence.retournerVehicule(immat);

                    if (retour) {
                        System.out.println("Véhicule retourné.");
                    } else {
                        System.out.println("Aucun contrat actif trouvé.");
                    }

                    break;
                }

                case 5: {

                    if (agence.getNbVehicules() == 0) {
                        System.out.println("La flotte est vide.");
                    } else {
                        agence.afficherFlotte();
                    }

                    break;
                }

                case 6: {

                    if (agence.getNbVehicules() == 0) {
                        System.out.println("Aucun véhicule dans la flotte.");
                    } else {
                        agence.afficherVehiculesDisponibles();
                    }

                    break;
                }

                case 7: {

                    if (agence.getNbVehicules() == 0) {

                        System.out.println("Aucun véhicule dans la flotte.");

                    } else {

                        agence.afficherVehiculesAEntretenir();
                    }

                    break;
                }

                case 8: {

                    System.out.print("Immatriculation : ");
                    String immat = sc.nextLine();

                    boolean entretien = agence.effectuerEntretien(immat);

                    if (entretien == true) {
                        System.out.println("Entretien effectué avec succès.");
                    } else {
                        System.out.println("Véhicule introuvable ou non maintenable.");
                    }

                    break;
                }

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
