package location;

import vehicules.Vehicule;

import clients.Client;
import vehicules.Vehicule;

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

    public boolean ajouterVehicule(Vehicule v) {
        if (v == null || nbVehicules >= flotte.length) {
            return false;
        }
        // Vérification de doublon via equals() (basé sur l'immatriculation)
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].equals(v)) {
                return false;
            }
        }
        flotte[nbVehicules++] = v;
        return true;
    }


}
