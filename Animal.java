package partie3;

public class Animal<T> {

    protected T nom;

    public Animal(T nom) {

        this.nom = nom;
    }

    public T getNom() {

        return nom;
    }

    public void afficherNom() {

        System.out.println(
                "Nom : " + nom);
    }
}
