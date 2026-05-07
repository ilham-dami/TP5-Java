package partie2;

public class Main9 {

    public void executer() {

        LectureFichierService service =  new LectureFichierService();

        try {

            service.lireFichier("test.txt");

        } catch (FichierIntrouvableException e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Main9 app = new Main9();

        app.executer();
    }
}