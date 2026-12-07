package clients;


import com.sun.source.doctree.SystemPropertyTree;

import java.util.Objects;

/**
 * Représente un client de l'agence de location.
 * Un client est identifié par son numéro de permis.
 */
public class Client {

    private String nom;
    private String prenom;
    private String numeroPermis;
    private String telephone;
    private int anneeNaissance;
    private static int compteurClients = 0;

    public Client() {
        this.nom = "N/A";
        this.prenom = "N/A";
        this.numeroPermis = "N/A";
        this.telephone = "N/A";
        this.anneeNaissance = 2000;

        compteurClients++;

    }

    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
    }

    public Client(Client c) {
        this.nom = c.nom;
        this.prenom = c.prenom;
        this.numeroPermis = c.numeroPermis;
        this.telephone = c.telephone;
        this.anneeNaissance = c.anneeNaissance;
        compteurClients++;
    }

    /**
     * Calcule l'âge du client.
     *
     * @param anneeCourante année utilisée pour le calcul
     * @return âge du client
     */
    public int calculerAge(int anneeCourante) {
        return anneeCourante - anneeNaissance;
    }


    public String getNom() {
        return nom;
    }

    public String getPrenom() {return prenom;}

    public String getNumeroPermis(){return numeroPermis;}
    public String getTelephone(){return telephone;}

    public int getAnneeNaissance() {return anneeNaissance;}

    public void setNom(String nom) {
        if (nom != null && !nom.isEmpty())
            this.nom = nom;
    }

    public void setPrenom(String prenom) {
        if(prenom != null && !prenom.isEmpty())
            this.prenom = prenom;
    }

    public void setNumeroPermis(String numeroPermis) {
        if(numeroPermis != null && !numeroPermis.isEmpty())
            this.numeroPermis = numeroPermis;
    }

    public void setTelephone(String telephone) {
        if(telephone != null && !telephone.isEmpty())
            this.telephone = telephone;
    }

    public void setAnneeNaissance(int anneeNaissance) {
        this.anneeNaissance = anneeNaissance;
    }


    /**
     * Retourne le nombre total de clients créés.
     *
     * @return nombre de clients
     */
    public static int getCompteurClients(){
        return compteurClients;
    }

    /**
     * Calcule la remise accordée au client.
     *
     * @return taux de remise appliqué
     */
    public double calculerRemise(){
        return 0.0;
    }

    /**
     * Retourne une représentation textuelle du client.
     *
     * @return description du client
     */
    @Override
        public String toString() {
           return String.format("Client{%s %s, permis=%s, tel=%s}",
                   prenom, nom, numeroPermis, telephone);
       }


    /**
     * Compare deux clients à partir de leur numéro de permis.
     *
     * @param obj objet à comparer
     * @return true si les clients sont identiques
     */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Client autre = (Client) obj;
            return Objects.equals(this.numeroPermis, autre.numeroPermis);
        }

        // Redéfinition de hashCode() : basé sur le MÊME attribut que equals()
    /**
     * Retourne le code de hachage du client.
     *
     * @return code de hachage basé sur le numéro de permis
     */
        @Override
        public int hashCode() {
            return Objects.hash(numeroPermis);
        }

}