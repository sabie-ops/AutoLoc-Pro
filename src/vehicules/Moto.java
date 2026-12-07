package vehicules;
import interfaces.Maintenable;

/**
 * Représente une moto de*location.
 */

public class Moto extends Vehicule implements Maintenable {
    private int cylindree;

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, 0, tarif, EtatVehicule.DISPONIBLE); // appel à super(...)
        this.cylindree = cylindree;
    }

    /**
     * Calcule le tarif de location de la moto.
     *
     * @param nbJours nombre de jours de location
     * @return montant total de la location
     */
    @Override
    public double calculerTarifLocation(int nbJours){
        return tarifJournalier * nbJours;
    }

    /**
     * Retourne la catégorie du véhicule.
     *
     * @return la catégorie "moto"
     */
    public String getCategorie(){
        return "moto";
    }

    public int getCylindree() { return cylindree; }

    public void setCylindree(int cylindree) {
        if (cylindree <= 0) {
            System.out.println("ERREUR : cylindrée invalide");
            return;
        }
        this.cylindree = cylindree;
    }

    // true si cylindrée > 125 cm3 (permis A2 ou A requis)
    /**
     **Indique si un permis A2 ou A est requis.
     *
     **@return true si la cylindrée dépase 125 cm3
     */
    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    /**
     * Retourne une représen*ation textuelle*de la moto.
     *
     * @return descript*on complète de la moto
     */
    @Override
    public String toString() {
        return "Moto " + super.toString() + " - " + cylindree + " cm3";
    }


    protected int kmProchainEntretien = Maintenable.KM_ENTRE_ENTRETIENS;

    /**
     * Vérifie si la moto nécessite un entretien.
     *
     * @return true si le kilométrage atteint le prochain seuil d'entretien
     */
    @Override
    public boolean necessiteEntretien() {
        return getKilometrage() >= kmProchainEntretien;
    }

    /**
     ** Définit le kilométrage du procha*n entretien.
     *
     * @param kmProchainEntretien prochain seuil d'entret*en
     */
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    /**
     * Effectue *'entretien de la moto.
     * Met temp*rairement le véhicule en maintenan*e,
     * rec*lcule le prochain seuil d'entretie* puis
     **remet le véhicule à l*état disponible.
     */
    public void effectuerEntretien() {
        etat = EtatVehicule.EN_MAINTENANCE;

        journaliser("Entretien effectué");

        kmProchainEntretien = getKilometrage() + KM_ENTRE_ENTRETIENS;

        etat = EtatVehicule.DISPONIBLE;
    }
}