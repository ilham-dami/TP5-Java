package partie3;

public class Main_3 {

    public void executer() {

        // Integer
        CalculInteger calcInt =
                new CalculInteger();

        Integer resultatInt =
                calcInt.addition(12, 7);

        System.out.println(
                "Résultat Integer = "
                        + resultatInt);

        // Double
        CalculDouble calcDouble =
                new CalculDouble();

        Double resultatDouble =
                calcDouble.addition(10.5, 6.8);

        System.out.println(
                "Résultat Double = "
                        + resultatDouble);
    }

    public static void main(String[] args) {

        Main_3 app = new Main_3();

        app.executer();
    }
}