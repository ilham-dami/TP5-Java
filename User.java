package partie3;

public class User {

    private String nom;

    public User(String nom) {

        this.nom = nom;
    }

    public String getNom() {

        return nom;
    }


    public String toString() {

        return "User : " + nom;
    }
}
