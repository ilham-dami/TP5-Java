package partie2;

public class UtilisateurService {

    public void inscrire(String email,int age)
            throws EmailInvalideException,
                   AgeInvalideException {

       
        if (email == null || !email.contains("@")) {

            throw new EmailInvalideException("Email invalide.");
        }

 
        if (age < 18) {

            throw new AgeInvalideException("Âge inférieur à 18 ans.");
        }

        System.out.println("Inscription réussie.");
    }
}