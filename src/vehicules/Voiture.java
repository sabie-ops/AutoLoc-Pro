package vehicules;

public class Voiture  extends Vehicule{
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int places;
    private String carburant;
    private Boolean auto;

    public Voiture(String immatriculation, String marque, String modele, double tarif, int places, String carburant, boolean auto){
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarif;
        this.places = places;
        this.carburant = carburant;
        this.auto = auto;
    }

    public Voiture(String immat, String marque, String modele, double tarif, int nombrePortes) {
        super(immat, marque, modele, 0, tarif, true);
        setNombrePortes(nombrePortes);
    }

    public int getNombrePortes() { return nombrePortes; }

    public void setNombrePortes(int nombrePortes) {
        if (nombrePortes <= 0) {
            System.out.println("ERREUR : nombre de portes invalide");
            return;
        }
        this.nombrePortes = nombrePortes;
    }

    @Override
    public String toString() {
        return "Voiture " + super.toString() + " - " + nombrePortes + " portes";
    }

}
