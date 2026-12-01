package clients;

public class Entreprise extends Client{
    public String raisonSociale;
    public String siret;

    @Override
    public double calculerRemise(){
        return 0.10;
    }
}
