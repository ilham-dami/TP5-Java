package partie3;

import java.util.ArrayList;
import java.util.List;

public class Main_11 {

    public void executer() {

        UtilListe util =
                new UtilListe();

        // Liste String
        List<String> noms =
                new ArrayList<>();

        noms.add("Ilham");
        noms.add("ID1");
        noms.add("Engineer");

        // Liste Integer
        List<Integer> nombres =
                new ArrayList<>();

        nombres.add(7);
        nombres.add(14);
        nombres.add(28);

        System.out.println(
                "=== Liste String ===");

        util.afficherListe(noms);

        System.out.println(
                "\n=== Liste Integer ===");

        util.afficherListe(nombres);
    }

    public static void main(String[] args) {

        Main_11 app =
                new Main_11();

        app.executer();
    }
}
