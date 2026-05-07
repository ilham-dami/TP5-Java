package partie2;

public class CompteBancaire {

    private String code;
    private double solde;

    public CompteBancaire(String code,double solde) {

        this.code = code;
        this.solde = solde;
    }
    public void retirer(double montant)
            throws MontantInvalideException,
                   SoldeInsuffisantException {

      
        if (montant <= 0) {

            throw new MontantInvalideException("Montant invalide.");
        }

    
        if (montant > solde) {

            throw new SoldeInsuffisantException( "Solde insuffisant.");
        }

        solde -= montant;

        System.out.println("Retrait effectué avec succès.");
    }

    public double getSolde() {

        return solde;
    }

    public String getCode() {

        return code;
    }
}