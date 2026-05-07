package partie1;

import java.util.Scanner;

public class Main_exo3 {

    private Scanner scanner;

    public Main_exo3() {

        scanner = new Scanner(System.in);
    }

    public Integer lireIndex() {

        System.out.print("Entrer un index : ");

        try {

            return Integer.parseInt( scanner.nextLine().trim());

        } catch (NumberFormatException e) {

            System.out.println("Erreur : veuillez entrer un entier valide.");

            return null;
        }
    }

    public void executer() {

        TableauSecurise tableau =new TableauSecurise(5);

        System.out.println("Taille du tableau : " + tableau.getTaille());

        Integer index = lireIndex();

        if (index == null) {

            System.out.println("Opération annulée.");
            return;
        }

        System.out.println("\n=== Version avec if ===");

        tableau.accederAvecIf(index);

        System.out.println("\n=== Version avec try/catch ===");

        tableau.accederAvecTryCatch(index);
    }

    public static void main(String[] args) {

        Main_exo3 app = new Main_exo3();

        app.executer();
    }
}