package partie1;

public class Machine {

    public enum Etat {
        ON,
        OFF
    }

    private String nom;
    private Etat etat;

    public Machine(String nom) {

        this.nom = nom;
        this.etat = Etat.OFF;
    }

    public void demarrer() {

        if (etat == Etat.ON) {

            throw new IllegalStateException("La machine est déjà ON.");
        }

        etat = Etat.ON;

        System.out.println( nom + " démarrée.");
    }

    public void arreter() {

        if (etat == Etat.OFF) {

            throw new IllegalStateException("La machine est déjà OFF.");
        }

        etat = Etat.OFF;

        System.out.println( nom + " arrêtée.");
    }

    public Etat getEtat() {

        return etat;
    }

    public String getNom() {

        return nom;
    }
}