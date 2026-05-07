package partie1;

import java.util.Scanner;

public class Main_exo1 {

    private Scanner scanner;

    // Constructeur
    public Main_exo1() {
        scanner = new Scanner(System.in);
    }

    public Integer lireEntier(String message) {

        System.out.print(message);

        try {

            return Integer.parseInt(scanner.nextLine().trim());

        } catch (NumberFormatException e) {

            System.out.println(
                    "Erreur : veuillez entrer un entier valide.");

            return null;
        }
    }

    public void executer() {

        Calculatrice calculatrice = new Calculatrice();

        Integer a = lireEntier("Entrer le dividende : ");
        Integer b = lireEntier("Entrer le diviseur : ");

        if (a == null || b == null) {
            System.out.println("Opération annulée.");
            return;
        }

        try {

            double resultat = calculatrice.diviser(a, b);

            System.out.println("Résultat = " + resultat);

        } catch (ArithmeticException e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Main_exo1 app = new Main_exo1();

        app.executer();
    }
}