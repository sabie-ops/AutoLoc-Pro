package clients;

/**
 * Représente un client particulier.
 * Un particulier peut bénéficier d'une remise spécifique.
 */
public class Particulier extends Client{
    private boolean estAssurePlusUnAn;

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

    public boolean getEstAssurePlusUnAn() {
        return estAssurePlusUnAn;
    }

    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn){
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    /**
     * Calcule la remise accordée à un client particulier.
     *
     * @return taux de remise de 5 %
     */
    @Override
    public double calculerRemise(){
        return 0.05;
    }
}
