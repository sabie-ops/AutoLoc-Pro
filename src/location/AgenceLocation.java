package location;

import vehicules.Vehicule;
import clients.Client;
import interfaces.Maintenable;
import vehicules.EtatVehicule;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

public class AgenceLocation {
    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules;
    private int nbClients;
    private int nbContrats;

    public AgenceLocation(int capV, int capC, int capCo) {
        this.flotte = new Vehicule[capV];
        this.clients = new Client[capC];
        this.contrats = new ContratLocation[capCo];
        this.nbVehicules = 0;
        this.nbClients = 0;
        this.nbContrats = 0;
    }

    public int getNbVehicules(){return nbVehicules;}
    public int getNbClients(){return nbClients;}
    public int getNbContrats(){return nbContrats;}

    public Vehicule rechercherParImmatriculation(String immat){
        for (int i = 0; i < nbVehicules; i++){
            if (flotte[i].getImmatriculation().equalsIgnoreCase(immat)){
                return flotte[i];
            }
        }
        return null;
    }

    public void afficherVehiculesDisponibles(){
        for(int i = 0; i < nbVehicules; i++){
            if(flotte[i].estDisponiblePourReservation()){
                System.out.println(flotte[i]);
            }
        }
    }

    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree){
        if(c == null || v == null){
            System.out.println("Location impossible : client ou véhicule invalide");
            return null;
        }
        if(nbContrats >= contrats.length){
            System.out.println("location impossible : nombre maximal atteint");
            return null;
        }
        if(!v.estDisponiblePourReservation()){
            System.out.println("location impossible : le véhicule n'est pas disponible");
            return null;
        }
        ContratLocation contrat = new ContratLocation(c, v, dateDebut, duree);
        contrats[nbContrats] = contrat;
        nbContrats++;
        return contrat;
    }



    public void afficherStatistiques(){
        double chiffreAffaires = 0.0;

        for(int i = 0; i < nbContrats; i++){

            if(contrats[i].isCloture()){
                chiffreAffaires = chiffreAffaires + contrats[i].calculerMontantTotal();
            }

        }

        int nbLoues = 0;
        int nbReviser = 0;

        for(int i = 0; i < nbVehicules; i++){

            if(flotte[i].getEtat() == EtatVehicule.LOUE){
                nbLoues++;
            }

            if (flotte[i] instanceof Maintenable) {

                if (((Maintenable) flotte[i]).necessiteEntretien()) {
                    nbReviser++;
                }

            }

        }

        double tauxOccupation = 0.0;

        if(nbVehicules > 0){
            tauxOccupation = ((double) nbLoues / nbVehicules) * 100;
        }
            System.out.println("Chiffre d'affaires : " + chiffreAffaires + " EUR");
            System.out.println("Taux d'occupation : " + tauxOccupation + " %");
            System.out.println("Véhicules à réviser : " + nbReviser);
    }

    public void compterVehiculesParCategorie(){
        int nbVoitures = 0;
        int nbVehiculesLuxe = 0;
        int nbMotos = 0;
        int nbUtilitaires = 0;

        for(int i = 0; i < nbVehicules; i++) {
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

    public boolean ajouterVehicule(Vehicule v){
        if(v == null || nbVehicules >= flotte.length){
            return false;
        }
        for(int i = 0; i < nbVehicules; i++){
            if (flotte[i].equals(v)){
                return false;
            }
        }
        flotte[nbVehicules] = v;
        nbVehicules++;
        return true;
    }

    public boolean ajouterClient(Client c){
        if(c == null || nbClients >= clients.length){
            return false;
        }
        for(int i = 0; i < nbClients; i++){
            if (clients[i].equals(c)){
                return false;
            }
        }
        clients[nbClients] = c;
        nbClients++;
        return true;
    }

    public Client rechercherClientParPermis(String numeroPermis){
        for(int i = 0; i < nbClients; i++){
            if(clients[i].getNumeroPermis().equalsIgnoreCase(numeroPermis)){
                return clients[i];
            }
        }
        return null ;
    }

    public boolean retournerVehicule(String immat){
        for(int i = 0; i < nbContrats; i++){
            if(!contrats[i].isCloture() && contrats[i].getVehicule().getImmatriculation().equalsIgnoreCase(immat)){
                contrats[i].cloturerContrat();
                return true;
            }
        }
        return false;
    }

    public void afficherFlotte(){
        for (int i = 0; i < nbVehicules; i++) {
            System.out.println(flotte[i]);
            System.out.println(" ");
        }
    }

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

    public boolean effectuerEntretien(String immat) {
        Vehicule v = rechercherParImmatriculation(immat);
        if (v != null && v instanceof Maintenable) {
            ((Maintenable) v).effectuerEntretien();
            return true;
        }
        return false;
    }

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
                        System.out.println(" ");
                    }
                }
            }
        }
    }

    public void afficherHistoriqueClient(String numeroPermis) {
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].getClient().getNumeroPermis().equalsIgnoreCase(numeroPermis)) {
                System.out.println(contrats[i]);
            }
        }
    }

    @Override
    public String toString() {
        return "AgenceLocation [nbVehicules=" + nbVehicules
                + ", nbClients=" + nbClients
                + ", nbContrats=" + nbContrats + "]";
    }
}


