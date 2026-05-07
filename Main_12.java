package partie3;

import java.util.ArrayList;
import java.util.List;

public class Main_12 {

    public void executer() {

        UtilNombre util =
                new UtilNombre();

        // List<Integer>
        List<Integer> entiers =
                new ArrayList<>();

        entiers.add(2);
        entiers.add(4);
        entiers.add(6);

        // List<Double>
        List<Double> doubles =
                new ArrayList<>();

        doubles.add(6.5);
        doubles.add(2.8);
        doubles.add(9.9);

        System.out.println(
                "=== Liste Integer ===");

        util.afficherNombres(entiers);

        System.out.println(
                "\n=== Liste Double ===");

        util.afficherNombres(doubles);
    }

    public static void main(String[] args) {

        Main_12 app =
                new Main_12();

        app.executer();
    }
}
