package vehicules;

/**
 * Représente un véhicule de luxe proposant
 * des services haut de gamme et éventuellement
 * un chauffeur privé.
 */
public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;


    public VehiculeLuxe(String immatriculation, String marque, String modele,double tarifJournalier,
                        int nombrePlaces,  String typeCarburant, boolean boiteAutomatique, boolean chauffeurInclus, String[] options){
        super(immatriculation, marque, modele , tarifJournalier, nombrePlaces , typeCarburant , boiteAutomatique);
        this.chauffeurInclus = chauffeurInclus;
        this.options = options;
    }

    /**
     * Calcule le tarif de location d'un véhicule de luxe.
     * Le tarif de base correspond au tarif d'une voiture
     * multiplié par 1.5. Un supplément journalier est
     * appliqué si un chauffeur est inclus.
     *
     * @param nbJours nombre de jours de location
     * @return montant total de la location
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = super.calculerTarifLocation(nbJours) * 1.5;

        if (chauffeurInclus) {
            total += 80 * nbJours;
        }

        return total;
    }

    /**
     * Retourne la catégorie du véhicule.
     *
     * @return la catégorie "Véhicule luxe"
     */
    @Override
    public String getCategorie() {
        return "Véhicule luxe";
    }

}
