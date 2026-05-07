package partie2;

public class FormulaireService {


    public void validerFormulaire(String nom,String email)
            throws ChampObligatoireException {

        if (nom == null || nom.trim().isEmpty()) {

            throw new ChampObligatoireException("Le nom est obligatoire.");
        }

        if (email == null || email.trim().isEmpty()) {

            throw new ChampObligatoireException( "L'email est obligatoire.");
        }

        System.out.println("Formulaire valide.");
    }
}
