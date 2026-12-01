package vehicules;

public class Voiture extends Vehicule {
    protected int nombrePlaces;
    protected String typeCarburant;
    protected boolean boiteAutomatique;

    public Voiture(String immatriculation, String marque, String modele,double tarifJournalier,
                   int nombrePlaces, String typeCarburant, boolean boiteAutomatique) {
        super(immatriculation, marque, modele, 0 , tarifJournalier, true);

        this.boiteAutomatique = boiteAutomatique;
        this.nombrePlaces = nombrePlaces;
        this.typeCarburant = typeCarburant;
    }

    public double calculerTarifLocation(int nbJours){
        return 0.0;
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
}