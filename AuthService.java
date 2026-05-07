package partie2;

public class AuthService {

    public void login(String username,String password)
            throws AuthentificationException {

        if (!username.equals("ilham") || !password.equals("1234")) {

            throw new AuthentificationException("Identifiants incorrects");
        }

        System.out.println("Connexion réussie.");
    }
}
