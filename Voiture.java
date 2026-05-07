package partie3;

public class Voiture<T>
        extends Vehicule<T> {

    public Voiture(T vitesse) {

        super(vitesse);
    }

    public void accelerer() {

        System.out.println(
                "La voiture accélère.");
    }
}
