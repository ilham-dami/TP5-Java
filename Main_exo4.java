package partie1;

import java.util.Scanner;

public class Main_exo4 {

    private Scanner scanner;

    public Main_exo4() {

        scanner = new Scanner(System.in);
    }

    public void executer() {

        Convertisseur convertisseur = new Convertisseur();

        System.out.print("Entrer une chaîne : ");

        String chaine = scanner.nextLine();

        Integer resultat = convertisseur.convertirEnEntier(chaine);

        if (resultat != null) {

            System.out.println("Valeur convertie = " + resultat);
        }
    }

    public static void main(String[] args) {

        Main_exo4 app = new Main_exo4();

        app.executer();
    }
}