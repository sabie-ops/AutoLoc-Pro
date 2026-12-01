package vehicules;

public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;


    public VehiculeLuxe(int nombrePlaces, String typeCarburant, boolean boiteAutomatique, boolean chauffeurInclus, String[] options){
        super(nombrePlaces , typeCarburant , boiteAutomatique);
        this.chauffeurInclus = chauffeurInclus;
        this.options = options;

    }
}
