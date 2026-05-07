package partie3;

public class Main_7 {

    public void executer() {

        // Integer
        double resultatInt =
                CalculGenerique
                        .somme(50, 20);

        System.out.println(
                "Somme Integer = "
                        + resultatInt);

        // Double
        double resultatDouble =
                CalculGenerique
                        .somme(45.5, 3.3);

        System.out.println(
                "Somme Double = "
                        + resultatDouble);
    }

    public static void main(String[] args) {

        Main_7 app =
                new Main_7();

        app.executer();
    }
}