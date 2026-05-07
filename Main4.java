package partie2;

public class Main4 {

    public void executer() {

        UtilisateurService service =  new UtilisateurService();

        try {

            service.inscrire( "ALLOgmail.com", 21);

        } catch (EmailInvalideException e) {

            System.out.println( "Erreur email : " + e.getMessage());

        } catch (AgeInvalideException e) {

            System.out.println("Erreur âge : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Main4 app = new Main4();

        app.executer();
    }
    
}