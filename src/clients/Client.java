package clients;


import com.sun.source.doctree.SystemPropertyTree;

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

    public void afficherInfo(){
        System.out.println("nom : "+nom);
        System.out.println("prenom : "+prenom);
        System.out.println("numero permis : "+numeroPermis);
        System.out.println("telephone : "+telephone);
        System.out.println("annee de naissance : "+anneeNaissance);
    }

    public static int getCompteurClients(){
        return compteurClients;
    }

    //@Override
    //    public String toString() {
    //        return String.format("Client{%s %s, permis=%s, tel=%s}",
    //                prenom, nom, numeroPermis, telephone);
    //    }
    //
    //    // Redéfinition de equals() : égalité basée uniquement sur numeroPermis
    //    @Override
    //    public boolean equals(Object obj) {
    //        if (this == obj) return true;
    //        if (obj == null || getClass() != obj.getClass()) return false;
    //        Client autre = (Client) obj;
    //        return Objects.equals(this.numeroPermis, autre.numeroPermis);
    //    }
    //
    //    // Redéfinition de hashCode() : basé sur le MÊME attribut que equals()
    //    @Override
    //    public int hashCode() {
    //        return Objects.hash(numeroPermis);
    //    }
}