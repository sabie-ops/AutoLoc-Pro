package clients;

public class Entreprise extends Client{
    public String raisonSociale;
    public String siret;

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

    @Override
    public double calculerRemise(){
        return 0.10;
    }
}
