package interfaces;

import clients.Client;

/**
 * Interface définissant le cycle de réservation d'un véhicule.
 */
public interface Reservable {

    /**
     * Indique si le véhicule est disponible pour être réservé.
     *
     * @return true si disponible, false sinon
     */
    boolean estDisponiblePourReservation();

    /**
     * Réserve le véhicule pour un client et une durée donnés.
     *
     * @param client     le client qui réserve le véhicule
     * @param dureeJours la durée de la location en jours
     */
    void reserver(Client client, int dureeJours);

    /**
     * Libère la réservation en cours et rend le véhicule à nouveau disponible.
     */
    void libererReservation();
}