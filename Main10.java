package partie2;

public class Main10 {

    public void executer() {

        VerificateurAge verificateur = new VerificateurAge();

        try {

            verificateur.verifierAgeChecked(18);

        } catch (Exception e) {

            System.out.println("[Checked] Erreur : " + e.getMessage());
        }

      
        try {

            verificateur.verifierAgeRuntime(15);

        } catch (RuntimeException e) {

            System.out.println( "[Runtime] Erreur : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Main10 app = new Main10();

        app.executer();
    }
}
