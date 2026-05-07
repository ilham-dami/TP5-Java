package partie1;

public class StringUtils {

    // Version sans try/catch
    public void afficherLongueur(String texte) {

        if (texte != null) {

            System.out.println( "Longueur = " + texte.length());

        } else {

            System.out.println("La chaîne est null");
        }
    }

    // Version avec try/catch
    public void afficherLongueurAvecException(String texte) {

        try {

            System.out.println("Longueur = " + texte.length());

        } catch (NullPointerException e) {

            System.out.println("Erreur : la chaîne est null");
        }
    }
}