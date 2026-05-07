package partie3;

public class Main_10 {

    public void executer() {

        User utilisateur =
                new User("Ilham");

        UserRepository repository =
                new UserRepository();

        repository.save(utilisateur);
    }

    public static void main(String[] args) {

        Main_10 app =
                new Main_10();

        app.executer();
    }
}
