package partie3;

public class Main_9 {

    public void executer() {

        // Voiture Integer
        Voiture<Integer> voiture1 =
                new Voiture<>(150);

        voiture1.afficherVitesse();

        voiture1.accelerer();

        // Voiture Double
        Voiture<Double> voiture2 =
                new Voiture<>(250.5);

        voiture2.afficherVitesse();

        voiture2.accelerer();
    }

    public static void main(String[] args) {

        Main_9 app =
                new Main_9();

        app.executer();
    }
}
