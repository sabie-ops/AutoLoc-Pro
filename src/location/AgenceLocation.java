package location;

import clients.Client;
import interfaces.Maintenable;
import vehicules.EtatVehicule;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

/**
 * Classe centrale de gestion de l'agence de location AutoLoc Pro.
 * Gère la flotte de véhicules, le répertoire des clients et les contrats de location.
 */
public class AgenceLocation {

    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules;
    private int nbClients;
    private int nbContrats;

    /**
     * Constructeur d'initialisation de l'agence avec des capacités fixes.
     *
     * @param capV  capacité maximale de la flotte de véhicules
     * @param capC  capacité maximale du répertoire clients
     * @param capCo capacité maximale de l'historique des contrats
     */
    public AgenceLocation(int capV, int capC, int capCo) {
        this.flotte = new Vehicule[capV];
        this.clients = new Client[capC];
        this.contrats = new ContratLocation[capCo];
        this.nbVehicules = 0;
        this.nbClients = 0;
        this.nbContrats = 0;
    }

    /**
     * Retourne le nombre actuel de véhicules enregistrés dans la flotte.
     *
     * @return le nombre de véhicules
     */
    public int getNbVehicules() {
        return nbVehicules;
    }

    /**
     * Retourne le nombre actuel de clients enregistrés dans l'agence.
     *
     * @return le nombre de clients
     */
    public int getNbClients() {
        return nbClients;
    }

    /**
     * Retourne le nombre actuel de contrats enregistrés dans l'agence.
     *
     * @return le nombre de contrats
     */
    public int getNbContrats() {
        return nbContrats;
    }

    /**
     * Recherche un véhicule dans la flotte à partir de son numéro d'immatriculation.
     *
     * @param immat l'immatriculation du véhicule recherché
     * @return le véhicule correspondant, ou null s'il est introuvable
     */
    public Vehicule rechercherParImmatriculation(String immat) {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getImmatriculation().equalsIgnoreCase(immat)) {
                return flotte[i];
            }
        }
        return null;
    }

    /**
     * Parcourt la flotte et affiche uniquement les véhicules disponibles à la réservation.
     */
    public void afficherVehiculesDisponibles() {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].estDisponiblePourReservation()) {
                System.out.println(flotte[i]);
            }
        }
    }

    /**
     * Crée et enregistre un contrat de location si le véhicule est disponible et la capacité suffisante.
     *
     * @param c         le client locataire
     * @param v         le véhicule à louer
     * @param dateDebut le jour de début de la location (entre 1 et 365)
     * @param duree     la durée de la location en jours
     * @return le contrat de location créé, ou null si la location est refusée
     */
    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree) {
        if (c == null || v == null) {
            System.out.println("Location impossible : client ou véhicule invalide");
            return null;
        }
        if (nbContrats >= contrats.length) {
            System.out.println("location impossible : nombre maximal atteint");
            return null;
        }
        if (!v.estDisponiblePourReservation()) {
            System.out.println("location impossible : le véhicule n'est pas disponible");
            return null;
        }
        ContratLocation contrat = new ContratLocation(c, v, dateDebut, duree);
        contrats[nbContrats] = contrat;
        nbContrats++;
        return contrat;
    }

    /**
     * Calcule et affiche les statistiques globales de l'agence :
     * chiffre d'affaires des contrats clôturés, taux d'occupation et nombre de véhicules à réviser.
     */
    public void afficherStatistiques() {
        double chiffreAffaires = 0.0;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].isCloture()) {
                chiffreAffaires = chiffreAffaires + contrats[i].calculerMontantTotal();
            }
        }
        int nbLoues = 0;
        int nbAReviser = 0;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getEtat() == EtatVehicule.LOUE) {
                nbLoues++;
            }
            if (flotte[i] instanceof Maintenable) {
                if (((Maintenable) flotte[i]).necessiteEntretien()) {
                    nbAReviser++;
                }
            }
        }
        double tauxOccupation = 0.0;
        if (nbVehicules > 0) {
            tauxOccupation = ((double) nbLoues / nbVehicules) * 100;
        }
        System.out.println("Chiffre d'affaires : " + chiffreAffaires + " EUR");
        System.out.println("Taux d'occupation : " + tauxOccupation + " %");
        System.out.println("Véhicules à réviser : " + nbAReviser);
    }

    /**
     * Compte et affiche le nombre de véhicules de la flotte par sous-type concret.
     */
    public void compterVehiculesParCategorie() {
        int nbVoitures = 0;
        int nbVehiculesLuxe = 0;
        int nbMotos = 0;
        int nbUtilitaires = 0;

        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i] instanceof VehiculeLuxe) {
                nbVehiculesLuxe++;
            } else if (flotte[i] instanceof Voiture) {
                nbVoitures++;
            } else if (flotte[i] instanceof Moto) {
                nbMotos++;
            } else if (flotte[i] instanceof Utilitaire) {
                nbUtilitaires++;
            }
        }
        System.out.println("Voitures : " + nbVoitures);
        System.out.println("Véhicules de luxe : " + nbVehiculesLuxe);
        System.out.println("Motos : " + nbMotos);
        System.out.println("Utilitaires : " + nbUtilitaires);
    }

    /**
     * Ajoute un véhicule dans la flotte en refusant les doublons ou une flotte pleine.
     *
     * @param v le véhicule à ajouter
     * @return true si le véhicule a été ajouté, false sinon
     */
    public boolean ajouterVehicule(Vehicule v) {
        if (v == null || nbVehicules >= flotte.length) {
            return false;
        }
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].equals(v)) {
                return false;
            }
        }
        flotte[nbVehicules] = v;
        nbVehicules++;
        return true;
    }

    /**
     * Ajoute un client dans le répertoire en refusant les doublons ou un tableau plein.
     *
     * @param c le client à ajouter
     * @return true si le client a été ajouté, false sinon
     */
    public boolean ajouterClient(Client c) {
        if (c == null || nbClients >= clients.length) {
            return false;
        }
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].equals(c)) {
                return false;
            }
        }
        clients[nbClients] = c;
        nbClients++;
        return true;
    }

    /**
     * Recherche un client enregistré à partir de son numéro de permis.
     *
     * @param numeroPermis le numéro de permis recherché
     * @return le client correspondant, ou null s'il est introuvable
     */
    public Client rechercherClientParPermis(String numeroPermis) {
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNumeroPermis().equalsIgnoreCase(numeroPermis)) {
                return clients[i];
            }
        }
        return null;
    }

    /**
     * Clôture le contrat en cours associé à l'immatriculation donnée et libère le véhicule.
     *
     * @param immat l'immatriculation du véhicule retourné
     * @return true si un contrat actif a été clôturé, false sinon
     */
    public boolean retournerVehicule(String immat) {
        for (int i = 0; i < nbContrats; i++) {
            if (!contrats[i].isCloture()
                    && contrats[i].getVehicule().getImmatriculation().equalsIgnoreCase(immat)) {
                contrats[i].cloturerContrat();
                return true;
            }
        }
        return false;
    }

    /**
     * Affiche l'ensemble des véhicules présents dans la flotte.
     */
    public void afficherFlotte() {
        for (int i = 0; i < nbVehicules; i++) {
            System.out.println(flotte[i]);
        }
    }

    /**
     * Affiche les véhicules implémentant Maintenable qui nécessitent un entretien.
     */
    public void afficherVehiculesAEntretenir() {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i] instanceof Maintenable) {
                Maintenable m = (Maintenable) flotte[i];
                if (m.necessiteEntretien()) {
                    System.out.println(flotte[i]);
                }
            }
        }
    }

    /**
     * Déclenche l'entretien d'un véhicule s'il existe et implémente Maintenable.
     *
     * @param immat l'immatriculation du véhicule à entretenir
     * @return true si l'entretien a été effectué, false sinon
     */
    public boolean effectuerEntretien(String immat) {
        Vehicule v = rechercherParImmatriculation(immat);
        if (v != null && v instanceof Maintenable) {
            ((Maintenable) v).effectuerEntretien();
            return true;
        }
        return false;
    }

    /**
     * Regroupe et affiche les véhicules de la flotte selon leur catégorie.
     */
    public void afficherCatalogueParCategorie() {
        for (int i = 0; i < nbVehicules; i++) {
            String categorieCourante = flotte[i].getCategorie();
            boolean dejaAffichee = false;

            for (int j = 0; j < i; j++) {
                if (flotte[j].getCategorie().equalsIgnoreCase(categorieCourante)) {
                    dejaAffichee = true;
                }
            }

            if (!dejaAffichee) {
                System.out.println("=== Catégorie : " + categorieCourante + " ===");
                for (int k = 0; k < nbVehicules; k++) {
                    if (flotte[k].getCategorie().equalsIgnoreCase(categorieCourante)) {
                        System.out.println(flotte[k]);
                    }
                }
            }
        }
    }

    /**
     * Affiche tous les contrats associés à un client donné via son numéro de permis.
     *
     * @param numeroPermis le numéro de permis du client
     */
    public void afficherHistoriqueClient(String numeroPermis) {
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].getClient().getNumeroPermis().equalsIgnoreCase(numeroPermis)) {
                System.out.println(contrats[i]);
            }
        }
    }

    /**
     * Retourne une représentation textuelle synthétique de l'état de l'agence.
     *
     * @return la chaîne décrivant le nombre de véhicules, clients et contrats
     */
    @Override
    public String toString() {
        return "AgenceLocation [nbVehicules=" + nbVehicules
                + ", nbClients=" + nbClients
                + ", nbContrats=" + nbContrats + "]";
    }
}