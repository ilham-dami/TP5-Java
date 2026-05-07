package partie1;

public class Main_exo7 {

    public void executer() {

        PropagationException propagation = new PropagationException();

        propagation.methodeA();
    }

    public static void main(String[] args) {

        Main_exo7 app = new Main_exo7();

        app.executer();
    }
}
