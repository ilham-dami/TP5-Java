package partie2;

public class Main6 {

    public void executer() {

        Produit produit = new Produit("Stylo", 25);

        try {

            produit.retirerDuStock(30);

        } catch (
                StockInsuffisantException e) {

            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("Stock restant = " + produit.getStock());
    }

    public static void main(String[] args) {

        Main6 app = new Main6();

        app.executer();
    }
}