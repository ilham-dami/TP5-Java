package partie3;

public class Main_6 {

    public void executer() {

        // Tableau String
        String[] mots = {
                "ENSA",
                "JAVA",
                "ID1"
        };

        // Tableau Integer
        Integer[] nombres = {
                5,
                10,
                15
        };

        System.out.println(
                "=== Tableau String ===");

        UtilitaireTableau
                .afficherTableau(mots);

        System.out.println(
                "Premier String = "
                        + UtilitaireTableau
                        .getPremier(mots));

        System.out.println(
                "\n=== Tableau Integer ===");

        UtilitaireTableau
                .afficherTableau(nombres);

        System.out.println(
                "Premier Integer = "
                        + UtilitaireTableau
                        .getPremier(nombres));
    }

    public static void main(String[] args) {

        Main_6 app =
                new Main_6();

        app.executer();
    }
}