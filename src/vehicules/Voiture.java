package vehicules;

public class Voiture extends Vehicule {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;

    public Voiture(String immat, String marque, String modele, double tarif,
                   int places, String carburant, boolean auto) {
        super(immat, marque, modele, 0, tarif, true); // appel à super(...)
        setNombrePlaces(places);
        setTypeCarburant(carburant);
        this.boiteAutomatique = auto;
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