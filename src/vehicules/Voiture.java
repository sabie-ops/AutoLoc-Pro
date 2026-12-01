package vehicules;
import interfaces.Maintenable;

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
    @Override
    public String toString() {
        return "Voiture " + super.toString()
                + " - " + nombrePlaces + " places"
                + " - " + typeCarburant
                + " - boîte " + (boiteAutomatique ? "automatique" : "manuelle");
    }

    protected int kmProchainEntretien = Maintenable.KM_ENTRE_ENTRETIENS;

    @Override
    public boolean necessiteEntretien() {
        return getKilometrage() >= kmProchainEntretien;
    }

    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    public void effectuerEntretien() {
        etat = EtatVehicule.EN_MAINTENANCE;

        journaliser("Entretien effectué");

        kmProchainEntretien = getKilometrage() + KM_ENTRE_ENTRETIENS;

        etat = EtatVehicule.DISPONIBLE;
    }
}