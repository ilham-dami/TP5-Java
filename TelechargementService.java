package partie2;

public class TelechargementService {

    private double limite;

    public TelechargementService(double limite) {

        this.limite = limite;
    }

    
    public void telechargerFichier(double taille)
            throws QuotaDepasseException {

        if (taille > limite) {

            throw new QuotaDepasseException("Quota dépassé.");
        }

        System.out.println("Téléchargement effectué.");
    }

    public double getLimite() {

        return limite;
    }
}