package partie1;

public class Main_exo6 {

    public void executer() {

        Machine machine = new Machine("Machine A");

        try {

            machine.demarrer();

            System.out.println("État : " + machine.getEtat());

            // Exception
            machine.demarrer();

        } catch (IllegalStateException e) {

            System.out.println( "Erreur : " + e.getMessage());
        }

        try {

            machine.arreter();

            System.out.println( "État : " + machine.getEtat());

            // Exception
            machine.arreter();

        } catch (IllegalStateException e) {

            System.out.println( "Erreur : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Main_exo6 app =  new Main_exo6();

        app.executer();
    }
}