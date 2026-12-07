package vehicules;
import interfaces.Maintenable;

/**
 ** Représente un véhicule utilitaire.
 */
public class Utilitaire extends Vehicule implements Maintenable  {
    private double volumeChargement;
    private double capaciteCharge;

    public Utilitaire(String immat, String marque, String modele, double tarif,
                      double volumeChargement, double capaciteCharge) {
        super(immat, marque, modele, 0, tarif, EtatVehicule.DISPONIBLE); // appel à super(...)
        this.volumeChargement = volumeChargement;
        this.capaciteCharge = capaciteCharge;
    }

    /**
     * Calcule le tarif de location de l'utilitaire.
     *
     * @param nbJours nombre de jours de location
     * @return montant total de la location
     */
    @Override
    public double calculerTarifLocation(int nbJours){
        return (tarifJournalier * nbJours) + 20;
    }

    /**
     * Retourne la catégorie du véhicule.
     *
     * @return la catégorie "utilitaire"
     */
    public String getCategorie(){
        return "utilitaire";
    }

    public double getVolumeChargement() { return volumeChargement; }
    public double getCapaciteCharge() { return capaciteCharge; }

    public void setVolumeChargement(double volume) {
        if (volume < 0) {
            System.out.println("ERREUR : volume négatif");
            return;
        }
        this.volumeChargement = volume;
    }

    public void setCapaciteCharge(double capaciteCharge) {
        if (capaciteCharge < 0) {
            System.out.println("ERREUR : capacité négative");
            return;
        }
        this.capaciteCharge = capaciteCharge;
    }

    // true si le poids est <= à la capacité de charge
    /**
     * Vérifie si l'utilitaire peut transporter une charge donnée.
     *
     * @param poidsKg poids à transporter
     * @return true si la charge est supportée
     */
    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    /**
     * Retourne une représentation textuelle de l'utilitaire.
     *
     * @return description complète de l'utilitaire
     */
    @Override
    public String toString() {
        return "Utilitaire " + super.toString()
                + " - " + volumeChargement + " m3 - " + capaciteCharge + " kg";
    }

    protected int kmProchainEntretien = Maintenable.KM_ENTRE_ENTRETIENS;

    /**
     * Vérifie si l'utilitaire nécessite un entretien.
     *
     * @return true si le kilométrage atteint le seuil d'entretien
     */
    @Override
    public boolean necessiteEntretien() {
        return getKilometrage() >= kmProchainEntretien;
    }

    /**
     * Définit le kilométrage du prochain entretien.
     *
     * @param kmProchainEntretien prochain seuil d'entretien
     */
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    /**
     * Effectue l'entretien de l'utilitaire.
     * Le véhicule passe temporairement en maintenance,
     * le prochain seuil d'entretien est recalculé,
     * puis le véhicule redevient disponible.
     */
    public void effectuerEntretien() {
        etat = EtatVehicule.EN_MAINTENANCE;

        journaliser("Entretien effectué");

        kmProchainEntretien = getKilometrage() + KM_ENTRE_ENTRETIENS;

        etat = EtatVehicule.DISPONIBLE;
    }
}