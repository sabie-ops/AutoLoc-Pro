package vehicules;

public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;


    public VehiculeLuxe(String immatriculation, String marque, String modele,double tarifJournalier,
                        int nombrePlaces,  String typeCarburant, boolean boiteAutomatique, boolean chauffeurInclus, String[] options){
        super(immatriculation, marque, modele , tarifJournalier, nombrePlaces , typeCarburant , boiteAutomatique);
        this.chauffeurInclus = chauffeurInclus;
        this.options = options;
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = super.calculerTarifLocation(nbJours) * 1.5;

        if (chauffeurInclus) {
            total += 80 * nbJours;
        }

        return total;
    }
}
