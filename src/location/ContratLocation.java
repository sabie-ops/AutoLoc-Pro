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
    /**
     * Constructeur de copie.
     * @param dateDebut
     * @param dureeJours
     */
    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours) {
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;
        v.reserver(c, dureeJours);
    }

    /**
     * @return le calule montant total de la tarification
     *
     */
    /*calcule le montant total du contrat avec la remise du client.@return le montant total en euros*/
    public double calculerMontantTotal() {
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise());
    }
    /**
     * @return cloture le contrat et libére la réservation du véhicule
     */
    public void cloturerContrat() {
        this.cloture = true;
        vehicule.libererReservation();
    }
    /**
     * @return client
     */
    public Client getClient() {
        return client;
    }
    /**
     * @return vehicule
     */
    public Vehicule getVehicule() {
        return vehicule;
    }
    /**
     * @return dateDebut
     */
    public int getDateDebut() {
        return dateDebut;
    }
    /**
     * @return dureeJours
     */
    public int getDureeJours() {
        return dureeJours;
    }
    /**
     * @return cloture
     */
    public boolean isCloture() {
        return cloture;
    }
    /**
     * Redéfinition de l'affichage
     * @return l'affichage du véhicule
     */
    @Override
    public String toString() {
        return String.format("Contrat{client=%s %s, vehicule=%s, debut=jour %d, duree=%d j, %s}",
                client.getNom(), client.getPrenom(), vehicule.getImmatriculation(),
                dateDebut, dureeJours, cloture ? "CLOTURE" : "EN COURS");
    }
    /**
     * Redéfinition de equals
     * @return recast de Contrat location avec obj on calque contration sur l'objet
     */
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
    /**
     * Calcule le code de hachage de l'objet à partir du client, du véhicule et de la date de début.
     * @return l'affichage du véhicule
     */
    @Override
    public int hashCode() {
        return Objects.hash(client, vehicule, dateDebut);
    }
}
