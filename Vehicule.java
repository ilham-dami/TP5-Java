package partie3;

public class Vehicule<T> {

    protected T vitesse;

    public Vehicule(T vitesse) {

        this.vitesse = vitesse;
    }

    public T getVitesse() {

        return vitesse;
    }

    public void afficherVitesse() {

        System.out.println(
                "Vitesse : "
                        + vitesse);
    }
}
