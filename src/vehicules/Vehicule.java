package vehicules;

import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;

import java.util.Objects;

/**
 * Représente un véhicule louable de l'agence.
 * Classe abstraite mère de toutes les catégories de véhicules.
 */

public abstract class Vehicule implements Assurable, Reservable {
    protected String immatriculation;
    protected String marque;
    protected String modele;
    private int kilometrage;
    protected double tarifJournalier;
//    private boolean disponible;
    protected EtatVehicule etat;
    private static int compteurVehicules = 0;
    public static final String DEVISE = "EUR";
    private double franchise;

    /**
     * Calcule le tarif de location du véhicule.
     *
     * @param nbJours nombre de jours de location
     * @return montant total de la location
     */

    public abstract double calculerTarifLocation(int nbJours);

    /**
     * Retourne le nom de la catégorie du véhicule.
     *
     * @return catégorie du véhicule
     */

    public abstract String getCategorie();

    protected void journaliser(String action){
        System.out.println("[log] " + getCategorie() + " " + immatriculation + " : " + action );

    }


    public Vehicule(){
       this.immatriculation = "N/A";
       this.marque = "N/A";
       this.modele = "N/A";
       this.kilometrage = 0;
       this.tarifJournalier = 0.0;
       this.etat = EtatVehicule.DISPONIBLE;

        compteurVehicules++;
    }

    public Vehicule(String immatriculation,String marque,String modele,int kilometrage,double tarifJournalier,EtatVehicule etat){
            this.immatriculation = immatriculation;
            this.marque = marque;
            this.modele = modele;
            this.kilometrage =kilometrage;
            this.tarifJournalier=tarifJournalier;
            this.etat = etat;
            compteurVehicules++;
    }


    protected Vehicule(Vehicule v){
        this.immatriculation = v.immatriculation;
        this.marque = v.marque;
        this.modele = v.modele;
        this.kilometrage = v.kilometrage;
        this.tarifJournalier = v.tarifJournalier;
        this.etat = v.etat;

        compteurVehicules++;
    }

    /**
     * Ajoute des kilomètres au véhicule.
     *
     * @param km nombre de kilomètres parcourus
     */

    public void rouler(int km){
        if (km < 0) {
            System.out.println("ERREUR : km négatif");
            return;
        }
        this.kilometrage += km;

    }

    //Getters
    public String getImmatriculation(){
        return immatriculation;
    }
    public String getMarque(){
        return marque;
    }
    public  String getModele(){
        return modele;
    }
    public int getKilometrage(){
        return kilometrage;
    }
    public double getTarifJournalier(){
        return tarifJournalier;
    }
    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }
    public EtatVehicule getEtat() {
        return etat;
    }

    //Setters
    public void setMarque(String marque) {
        if (marque != null && !marque.isEmpty())
            this.marque = marque;
    }

    public void setModele(String modele) {
        if (modele != null && !modele.isEmpty())
            this.modele = modele;
    }

    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0 ) {
            System.out.println("ERREUR : le kilometrage est en négatif ");
            return;
        }this.kilometrage = kilometrage;
    }


    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0) {
            System.out.println("ERREUR : le tarif est en négatif ");

        }this.tarifJournalier = tarifJournalier;
    }

    public void setEtat(EtatVehicule etat) {
        this.etat = etat;
    }

    /**
     * Retourne le nombre total de véhicules créés.
     *
     * @return nombre total de véhicules
     */
    public static int getCompteurVehicules(){
        return compteurVehicules;
    }

    /**
     * Retourne une représentation textuelle du véhicule.
     *
     * @return description du véhicule
     */
    @Override
    public String toString() {
        return String.format("{immatriculation = '[%s]', marque = '%s', modele = '%s', kilometrage = '%d km', tarif = '%.2f %s/jour', etat = '%s'}",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE,
                etat);
    }

    /**
     * Compare deux véhicules à partir de leur immatriculation.
     *
     * @param obj objet à comparer
     * @return true si les véhicules sont égaux
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return Objects.equals(this.immatriculation, autre.immatriculation);
    }

    /**
     * Calcule le code de hachage du véhicule.
     *
     * @return code de hachage
     */
    @Override
    public int hashCode() {
        return Objects.hash(immatriculation);
    }

    public double TAUX_BASE_ASSURANCE = 0.03;


    /**
     * Calcule la prime d'assurance journalière.
     *
     * @return montant de la prime d'assurance
     */
    public double calculerPrimeAssurance(){
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    /**
     * Souscrit une assurance en enregistrant la franchise.
     *
     * @param montantFranchise montant de la franchise
     */
    public void souscrireAssurance(double montantFranchise){
        this.franchise = montantFranchise;
    }

    /**
     * Indique si le véhicule est assuré.
     *
     * @return true si le véhicule est assuré
     */
    public boolean estAssure(){
        return true;
    }

    /**
     * Vérifie si le véhicule est disponible à la réservation.
     *
     * @return true si le véhicule est disponible
     */

    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    /**
     * Réserve le véhicule pour un client.
     *
     * @param client client réservant le véhicule
     * @param dureeJours durée de réservation
     */
    public void reserver(Client client, int dureeJours) {

        if (!estDisponiblePourReservation()) {
            System.out.println("Véhicule indisponible.");
            return;
        }

        etat = EtatVehicule.LOUE;
    }

    /**
     * Libère la réservation du véhicule.
     */
    public void libererReservation() {
        etat = EtatVehicule.DISPONIBLE;
    }

}






