package partie1;

public class Main_exo2 {

    public void executer() {

        StringUtils utils = new StringUtils();

        String texte1 = "DAMI Ilham";
        String texte2 = null;

        System.out.println("=== Sans try/catch ===");

        utils.afficherLongueur(texte1);
        utils.afficherLongueur(texte2);

        System.out.println("\n=== Avec try/catch ===");

        utils.afficherLongueurAvecException(texte1);
        utils.afficherLongueurAvecException(texte2);
    }

    public static void main(String[] args) {

        Main_exo2 app = new Main_exo2();

        app.executer();
    }
}