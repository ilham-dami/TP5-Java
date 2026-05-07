package partie1;

public class Convertisseur {

    public Integer convertirEnEntier(String chaine) {

        try {

            return Integer.parseInt(chaine);

        } catch (NumberFormatException e) {

            System.out.println("Erreur : saisie invalide. " + "Veuillez entrer un entier.");

            return null;
        }
    }
}