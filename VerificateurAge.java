package partie2;

public class VerificateurAge {

  
    public void verifierAgeChecked(int age)
            throws Exception {

        if (age < 18) {

            throw new Exception( "Âge inférieur à 18 ans.");
        }

        System.out.println("[Checked] Accès autorisé.");
    }


    public void verifierAgeRuntime(int age) {

        if (age < 18) {

            throw new RuntimeException( "Âge inférieur à 18 ans.");
        }

        System.out.println( "[Runtime] Accès autorisé.");
    }
}
