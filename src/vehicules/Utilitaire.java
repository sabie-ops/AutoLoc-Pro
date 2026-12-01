package vehicules;

public class Utilitaire extends Vehicule {
    private double volumeChargement; // en m3
    private double capaciteCharge;   // en kg

    public Utilitaire(String immat, String marque, String modele, double tarif,
                      double volume, double capacite) {
        super(immat, marque, modele, 0, tarif, true); // appel à super(...)
        setVolumeChargement(volume);
        setCapaciteCharge(capacite);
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

    public void setCapaciteCharge(double capacite) {
        if (capacite < 0) {
            System.out.println("ERREUR : capacité négative");
            return;
        }
        this.capaciteCharge = capacite;
    }

    // true si le poids est <= à la capacité de charge
    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    @Override
    public String toString() {
        return "Utilitaire " + super.toString()
                + " - " + volumeChargement + " m3 - " + capaciteCharge + " kg";
    }
}