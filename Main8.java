package partie2;

public class Main8 {

    public void executer() {

        FormulaireService service = new FormulaireService();

        try {

            service.validerFormulaire("", "test@gmail.com");

        } catch (ChampObligatoireException e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Main8 app = new Main8();

        app.executer();
    }
}
