package partie2;

public class Main3 {

    public void executer() {

        CompteBancaire compte = new CompteBancaire("A142",55200);

        try {
            compte.retirer(7000);

        } catch (MontantInvalideException e) {

            System.out.println("Erreur montant : " + e.getMessage());

        } catch (SoldeInsuffisantException e) {

            System.out.println("Erreur solde : " + e.getMessage());
        }

        System.out.println("Solde actuel = " + compte.getSolde());
    }

    public static void main(String[] args) {

        Main3 app = new Main3();

        app.executer();
    }
}