package location;

import clients.Client;
import vehicules.Vehicule;

import java.util.Objects;

public class ContratLocation {
    private Client client;
    private Vehicule vehicule;
    private int dateDebut;      // numéro de jour (1 à 365)
    private int dureeJours;
    private boolean cloture;

    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours) {
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;
        v.reserver(c, dureeJours);
    }

    /*calcule le montant total du contrat avec la remise du client.@return le montant total en euros*/
    public double calculerMontantTotal() {
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise());
    }

    /*clôture le contrat et libère la réservation du véhicule.*/
    public void cloturerContrat() {
        this.cloture = true;
        vehicule.libererReservation();
    }

    public Client getClient() {
        return client;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public int getDateDebut() {
        return dateDebut;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public boolean isCloture() {
        return cloture;
    }

    @Override
    public String toString() {
        return String.format("Contrat{client=%s %s, vehicule=%s, debut=jour %d, duree=%d j, %s}",
                client.getNom(), client.getPrenom(), vehicule.getImmatriculation(),
                dateDebut, dureeJours, cloture ? "CLOTURE" : "EN COURS");
    }

    /*deux contrats sont égaux s'ils ont le même client, le même véhicule et la même date de début.*/
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContratLocation autre = (ContratLocation) obj;
        return this.dateDebut == autre.dateDebut
                && this.client.equals(autre.client)
                && this.vehicule.equals(autre.vehicule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(client, vehicule, dateDebut);
    }
}
