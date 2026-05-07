package Prtie2;

public class Exercice6Partie2 {
	
	    static class StockInsuffisantException extends Exception {
	        public StockInsuffisantException(String message) {
	            super(message);
	        }
	    }

	    static class Produit {
	        private String nom;
	        private int stock;

	        public Produit(String nom, int stock) {
	            this.nom = nom;
	            this.stock = stock;
	        }


	        public void retirerDuStock(int quantite) throws StockInsuffisantException {
	            if (quantite > stock) {
	                throw new StockInsuffisantException("Stock insuffisant pour retirer " );
	            }
	            stock -= quantite;
	            System.out.println("Le retrait du stock effectue avec succes");
	        }

	    }
	    public static void main(String[] args) {
	        Produit p = new Produit("Chargeur", 20);

	        try {
	            p.retirerDuStock(30);
	        } catch (StockInsuffisantException e) {
	            System.out.println(e.getMessage());
	        }

	        try {
	            p.retirerDuStock(5); 
	        } catch (StockInsuffisantException e) {
	            System.out.println(e.getMessage());
	        }

	    }
	}
