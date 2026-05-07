package partie3;

public class Main_4 {

    public void executer() {

        // Integer
        ComparateurInteger compInt =
                new ComparateurInteger();

        int resultatInt =
                compInt.comparer(15, 25);

        System.out.println(
                "Comparaison Integer = "
                        + resultatInt);

        // String
        ComparateurString compString =
                new ComparateurString();

        int resultatString =
                compString.comparer(
                        "Java",
                        "Programmation");

        System.out.println(
                "Comparaison String = "
                        + resultatString);
    }

    public static void main(String[] args) {

        Main_4 app =
                new Main_4();

        app.executer();
    }
}