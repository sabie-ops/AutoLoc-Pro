package clients;

public class Particulier extends Client{
    public boolean estAssurePlusUnAn;

    @Override
    public double calculerRemise(){
        return 0.05;
    }
}
