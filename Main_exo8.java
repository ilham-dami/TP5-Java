package partie1;

import java.util.Scanner;

public class Main_exo8 {

    private Scanner scanner;

    public Main_exo8() {

        scanner = new Scanner(System.in);
    }

    public Integer lireAge() {

        System.out.print("Entrer votre âge : ");

        try {

            return Integer.parseInt(scanner.nextLine().trim());

        } catch (NumberFormatException e) {

            System.out.println("Erreur : veuillez entrer un entier.");

            return null;
        }
    }

    public void executer() {

        VerificateurAge verificateur = new VerificateurAge();

        Integer age = lireAge();

        if (age == null) {

            System.out.println("Opération annulée.");

            return;
        }

        try {

            verificateur.verifierAge(age);

        } catch (Exception e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Main_exo8 app = new Main_exo8();

        app.executer();
    }
}
