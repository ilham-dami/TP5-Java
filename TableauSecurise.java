package partie1;

public class TableauSecurise {

    private int[] tableau;

    public TableauSecurise(int taille) {

        tableau = new int[taille];

        // Initialisation du tableau
        for (int i = 0; i < tableau.length; i++) {

            tableau[i] = (i + 2) * 15;
        }
    }

    // Version avec if
    public void accederAvecIf(int index) {

        if (index >= 0 && index < tableau.length) {

            System.out.println(
                    "[if] tableau[" + index + "] = "
                            + tableau[index]);

        } else {

            System.out.println(
                    "[if] Erreur : index invalide");
        }
    }

    // Version avec try/catch
    public void accederAvecTryCatch(int index) {

        try {

            System.out.println(
                    "[try/catch] tableau[" + index + "] = "
                            + tableau[index]);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println(
                    "[try/catch] Erreur : index hors limites");
        }
    }

    public int getTaille() {

        return tableau.length;
    }
}
