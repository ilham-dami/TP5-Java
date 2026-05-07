package partie1;

public class CalculMath {

    public double racineCarree(int x) {

        if (x < 0) {

            throw new IllegalArgumentException("Impossible de calculer la racine carrée "  + "d'un nombre négatif : " + x);
        }

        return Math.sqrt(x);
    }
}