package clients;

public class Particulier extends Client{
    public boolean estAssurePlusUnAn;

    public Particulier (
            String nom,
            String prenom,
            String numeroPermis,
            String telephone,
            int anneeNaissance,
            boolean estAssurePlusUnAn) {

        super(
                nom,
                prenom,
                numeroPermis,
                telephone,
                anneeNaissance
        );

        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    @Override
    public double calculerRemise(){
        return 0.05;
    }
}
