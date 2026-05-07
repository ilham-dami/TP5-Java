package partie3;

public class Main_8 {

    public void executer() {

        Chien chien =
                new Chien("Leo");

        chien.afficherNom();

        chien.aboyer();
    }

    public static void main(String[] args) {

        Main_8 app =
                new Main_8();

        app.executer();
    }
}