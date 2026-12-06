package vehicules;
import interfaces.Maintenable;

public class Utilitaire extends Vehicule implements Maintenable  {
    private double volumeChargement;
    private double capaciteCharge;

    public Utilitaire(String immat, String marque, String modele, double tarif,
                      double volumeChargement, double capaciteCharge) {
        super(immat, marque, modele, 0, tarif, EtatVehicule.DISPONIBLE); // appel à super(...)
        this.volumeChargement = volumeChargement;
        this.capaciteCharge = capaciteCharge;
    }

    @Override
    public double calculerTarifLocation(int nbJours){
        return (tarifJournalier * nbJours) + 20;
    }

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
    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    @Override
    public String toString() {
        return "Utilitaire " + super.toString()
                + " - " + volumeChargement + " m3 - " + capaciteCharge + " kg";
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