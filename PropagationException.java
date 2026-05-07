package partie1;

public class PropagationException {

    // Méthode C : lance l'exception
    public void methodeC() {

        System.out.println("[C] Exécution de C");

        throw new RuntimeException( "Exception lancée depuis C");
    }

    // Méthode B : ne gère pas l'exception
    public void methodeB() {

        System.out.println("[B] Appel de C");

        methodeC();

        System.out.println( "[B] Fin de B");
    }

    // Méthode A : gère l'exception
    public void methodeA() {

        System.out.println( "[A] Appel de B");

        try {

            methodeB();

        } catch (RuntimeException e) {

            System.out.println( "[A] Exception capturée : " + e.getMessage());
        }

        System.out.println( "[A] Programme continue");
    }
}
