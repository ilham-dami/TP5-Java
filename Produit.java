package partie2;

public class Produit {

    private String nom;
    private int stock;

    public Produit(String nom,int stock) {

        this.nom = nom;
        this.stock = stock;
    }

   
    public void retirerDuStock(int quantite)
            throws StockInsuffisantException {

        if (quantite > stock) {

            throw new StockInsuffisantException("Stock insuffisant.");
        }

        stock -= quantite;

        System.out.println("Retrait du stock effectué.");
    }

    public int getStock() {

        return stock;
    }

    public String getNom() {

        return nom;
    }
}