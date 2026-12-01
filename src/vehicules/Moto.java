package vehicules;

public class Moto extends Vehicule {
    private int cylindree;

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, 0, tarif, EtatVehicule.DISPONIBLE); // appel à super(...)
        this.cylindree = cylindree;
    }

    @Override
    public double calculerTarifLocation(int nbJours){
        return tarifJournalier * nbJours;
    }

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
    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    @Override
    public String toString() {
        return "Moto " + super.toString() + " - " + cylindree + " cm3";
    }
}