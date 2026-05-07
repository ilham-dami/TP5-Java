package partie3;

public class Paire<T, U> {

    private T premier;
    private U second;

    public Paire(T premier, U second) {

        this.premier = premier;
        this.second = second;
    }

    public T getPremier() {

        return premier;
    }

    public U getSecond() {

        return second;
    }

    public void afficherPaire() {

        System.out.println("Paire : (" + premier  + ", "  + second  + ")");
    }
}