package clients;

/**
 * Représente un client professionnel.
 * Une entreprise bénéficie d'une remise spécifique
 * sur les contrats de location.
 */
public class Entreprise extends Client{
    private String raisonSociale;
    private String siret;

    public Entreprise(
            String nom,
            String prenom,
            String numeroPermis,
            String telephone,
            int anneeNaissance,
            String raisonSociale,
            String siret) {

        super(
                nom,
                prenom,
                numeroPermis,
                telephone,
                anneeNaissance
        );

        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }

    public String getRaisonSociale(){
        return raisonSociale;
    }

    public String getSiret(){
        return siret;
    }

    public void setRaisonSociale(String raisonSociale){
        this.raisonSociale = raisonSociale;
    }

    public void setSiret(String siret){
        this.siret = siret;
    }

    /**
     * Calcule la remise accordée à une entreprise.
     *
     * @return taux de remise de 10 %
     */
    @Override
    public double calculerRemise(){
        return 0.10;
    }
}
