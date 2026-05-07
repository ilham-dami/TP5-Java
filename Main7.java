package partie2;

public class Main7 {

    public void executer() {

        TelechargementService service = new TelechargementService(50);

        try {

            service.telechargerFichier(150);

        } catch (QuotaDepasseException e) {

            System.out.println( "Erreur : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Main7 app = new Main7();

        app.executer();
    }
}