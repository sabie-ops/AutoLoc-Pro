package interfaces;

/**
 * Interface définissant les opérations de suivi et d'entretien d'un véhicule.
 */
public interface Maintenable {

    int KM_ENTRE_ENTRETIENS = 10000;

    /**
     * Planifie le kilométrage du prochain entretien.
     *
     * @param kmProchainEntretien le seuil kilométrique du prochain entretien
     */
    void planifierEntretien(int kmProchainEntretien);

    /**
     * Vérifie si le véhicule a atteint ou dépassé le seuil kilométrique d'entretien.
     *
     * @return true si un entretien est nécessaire, false sinon
     */
    boolean necessiteEntretien();

    /**
     * Effectue l'entretien du véhicule et met à jour son état et son prochain seuil.
     */
    void effectuerEntretien();
}