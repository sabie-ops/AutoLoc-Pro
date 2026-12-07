package vehicules;
import interfaces.Maintenable;

/**
 * Représente une voiture de location.
 * Une voiture possède un nombre de places,
 * un type de carburant et un type de boîte de vitesses.
 */
public class Voiture extends Vehicule implements Maintenable {
    protected int nombrePlaces;
    protected String typeCarburant;
    protected boolean boiteAutomatique;

    public Voiture(String immatriculation, String marque, String modele,double tarifJournalier,
                   int nombrePlaces, String typeCarburant, boolean boiteAutomatique) {
        super(immatriculation, marque, modele, 0 , tarifJournalier, EtatVehicule.DISPONIBLE);

        this.boiteAutomatique = boiteAutomatique;
        this.nombrePlaces = nombrePlaces;
        this.typeCarburant = typeCarburant;
    }

    /**
     * Calcule le tarif *e location d'une voiture.
     *
     * @param nbJours durée de location
     * @return montant total de la*location
     */

    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours >= 7) {
            return tarifJournalier * nbJours * 0.9;
        }

        return tarifJournalier * nbJours;
    }

    public String getCategorie(){
        return "voiture";
    }

    // ---------- Getters ----------
    public int getNombrePlaces() { return nombrePlaces; }
    public String getTypeCarburant() { return typeCarburant; }
    public boolean isBoiteAutomatique() { return boiteAutomatique; }

    // ---------- Setters ----------
    public void setNombrePlaces(int nombrePlaces) {
        if (nombrePlaces <= 0) {
            System.out.println("ERREUR : nombre de places invalide");
            return;
        }
        this.nombrePlaces = nombrePlaces;
    }

    public void setTypeCarburant(String typeCarburant) {
        if (typeCarburant != null && !typeCarburant.isEmpty())
            this.typeCarburant = typeCarburant;
    }

    public void setBoiteAutomatique(boolean boiteAutomatique) {
        this.boiteAutomatique = boiteAutomatique;
    }

    // Étend le toString() hérité
    /**
     * Retourne une représentation textuelle de la voiture.
     *
     * @return description complète de la voiture
     */
    @Override
    public String toString() {
        return "Voiture " + super.toString()
                + " - " + nombrePlaces + " places"
                + " - " + typeCarburant
                + " - boîte " + (boiteAutomatique ? "automatique" : "manuelle");
    }

    protected int kmProchainEntretien = Maintenable.KM_ENTRE_ENTRETIENS;

    /**
     * Vérifie si la voiture nécessite un entretien.
     *
     * @return true si le kilométrage atteint le prochain seuil d'entretien
     */
    @Override
    public boolean necessiteEntretien() {
        return getKilometrage() >= kmProchainEntretien;
    }

    /**
     * Planifie le prochain entretien.
     *
     * @param kmProchainEntretien kilométrage du prochain entretien
     */
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    /**
     * Effectue l'entretien du véhicule.
     * Le véhicule passe temporairement en maintenance,
     * le seuil du prochain entretien est recalculé,
     * puis le véhicule redevient disponible.
     */
    public void effectuerEntretien() {
        etat = EtatVehicule.EN_MAINTENANCE;

        journaliser("Entretien effectué");

        kmProchainEntretien = getKilometrage() + KM_ENTRE_ENTRETIENS;

        etat = EtatVehicule.DISPONIBLE;
    }
}