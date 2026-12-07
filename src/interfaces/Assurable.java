package interfaces;

/**
 * Interface définissant les comportements liés à l'assurance d'un véhicule.
 */
public interface Assurable {

    double TAUX_BASE_ASSURANCE = 0.03;

    /**
     * Calcule la prime journalière d'assurance du véhicule.
     *
     * @return le montant de la prime journalière en euros
     */
    double calculerPrimeAssurance();

    /**
     * Indique si le véhicule est actuellement assuré.
     *
     * @return true si le véhicule est assuré, false sinon
     */
    boolean estAssure();

    /**
     * Souscrit une assurance pour le véhicule avec une franchise donnée.
     *
     * @param montantFranchise le montant de la franchise en euros
     */
    void souscrireAssurance(double montantFranchise);
}