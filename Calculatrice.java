package partie1;

public class Calculatrice {

    public double diviser(int dividende, int diviseur) {

        if (diviseur == 0) {
            throw new ArithmeticException("Le diviseur ne peut pas être zéro.");
        }
        return (double) dividende / diviseur;
    }
}