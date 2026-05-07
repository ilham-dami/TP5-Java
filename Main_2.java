package partie3;

public class Main_2 {

    public void executer() {

     
        Paire<String, Integer> paire1 = new Paire<>("Age",21);

        paire1.afficherPaire();


        Paire<String, Double> paire2 = new Paire<>("Note",16.5);

        paire2.afficherPaire();
    }

    public static void main(String[] args) {

        Main_2 app = new Main_2();

        app.executer();
    }
}