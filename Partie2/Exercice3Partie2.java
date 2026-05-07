package Prtie2;

public class Exercice3Partie2 {

	    static class MontantInvalideException extends Exception {
	        public MontantInvalideException(String message) {
	            super(message);
	        }
	    }

	    static class SoldeInsuffisantException extends Exception {
	        public SoldeInsuffisantException(String message) {
	            super(message);
	        }
	    }

	    static class CompteBancaire {
	        private int code;
	        private double solde;

	        public CompteBancaire(int code, double solde) {
	            this.code = code;
	            this.solde = solde;
	        }

	        public void verser(double montant) throws MontantInvalideException {
	            if (montant <= 0) {
	                throw new MontantInvalideException("Erreur . Le montant invalide ");
	            	            }
	            solde += montant;
	            System.out.println("Le versement est effectue avec succes ");
	        }

	        public void retirer(double montant) throws MontantInvalideException, SoldeInsuffisantException {
	            if (montant <= 0) {
	                throw new MontantInvalideException("Erreur . Le montant invalide ");
	            }
	            if (montant > solde) {
	                throw new SoldeInsuffisantException("Solde insuffisant pour retirer " + montant);
	            }
	            solde -= montant;
	            System.out.println("Le retrait est effectue avec succes ");
	        }
	    }

	    public static void main(String[] args) {
	        CompteBancaire compte = new CompteBancaire(101, 500.0);

	        try {
	            compte.verser(-50); 
	        } catch (MontantInvalideException e) {
	            System.out.println(e.getMessage());
	        }

	        try {
	            compte.retirer(0);
	        } catch (MontantInvalideException | SoldeInsuffisantException e) {
	            System.out.println( e.getMessage());
	        }

	        try {
	            compte.retirer(1000); 
	        } catch (MontantInvalideException | SoldeInsuffisantException e) {
	            System.out.println( e.getMessage());
	        }

	        try {
	            compte.retirer(200); 
	        } catch (MontantInvalideException | SoldeInsuffisantException e) {
	            System.out.println(e.getMessage());
	        }

	    }
	}
