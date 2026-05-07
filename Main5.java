package partie2;

public class Main5 {

    public void executer() {

        AuthService auth = new AuthService();

        try {

            auth.login("ilham","0000");

        } catch (AuthentificationException e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Main5 app = new Main5();

        app.executer();
    }
}
