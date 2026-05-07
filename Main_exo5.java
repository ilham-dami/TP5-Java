package partie1;

import java.util.Scanner;

public class Main_exo5 {

    private Scanner scanner;

    public Main_exo5() {

        scanner = new Scanner(System.in);
    }

    public Integer lireEntier() {

        System.out.print("Entrer un entier : ");

        try {

            return Integer.parseInt( scanner.nextLine().trim());

        } catch (NumberFormatException e) {

            System.out.println( "Erreur : veuillez entrer un entier valide.");

            return null;
        }
    }

    public void executer() {

        CalculMath calcul = new CalculMath();

        Integer valeur = lireEntier();

        if (valeur == null) {

            System.out.println( "Opération annulée.");

            return;
        }

        try {

            double resultat =calcul.racineCarree(valeur);

            System.out.println( "Racine carrée = " + resultat);

        } catch (IllegalArgumentException e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Main_exo5 app = new Main_exo5();

        app.executer();
    }
}
