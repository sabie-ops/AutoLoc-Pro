package vehicules;

import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;

import java.util.Objects;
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

    public abstract double calculerTarifLocation(int nbJours);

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

    public void rouler(int km){
        if (km < 0) {
            System.out.println("ERREUR : km négatif");
            return;
        }
        this.kilometrage += km;

    }

    public void afficherinfos(){
       System.out.println("Vehicule"+"{"+"immatriculation = "+immatriculation+","+" marque = "+marque+","+" modele = "+modele+","+" km = "+kilometrage+","+" tarif = "+tarifJournalier+","+" Etat = "+etat+"}");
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

    public static int getCompteurVehicules(){
        return compteurVehicules;
    }

    @Override
    public String toString() {
        return String.format("{immatriculation = '[%s]', marque = '%s', modele = '%s', kilometrage = '%d km', tarif = '%.2f %s/jour', etat = '%s'}",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE,
                etat);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return Objects.equals(this.immatriculation, autre.immatriculation);
    }
    @Override
    public int hashCode() {
        return Objects.hash(immatriculation);
    }

    public double TAUX_BASE_ASSURANCE = 0.03;

    public double calculerPrimeAssurance(){
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    public void souscrireAssurance(double montantFranchise){
        this.franchise = montantFranchise;
    }

    public boolean estAssure(){
        return true;
    }

    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    public void reserver(Client client, int dureeJours) {

        if (!estDisponiblePourReservation()) {
            System.out.println("Véhicule indisponible.");
            return;
        }

        etat = EtatVehicule.LOUE;
    }

    public void libererReservation() {
        etat = EtatVehicule.DISPONIBLE;
    }

}






