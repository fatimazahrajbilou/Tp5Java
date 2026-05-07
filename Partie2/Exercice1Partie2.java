package Prtie2;

public class ExercicePartie2 {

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

        public void retirer(double montant) throws SoldeInsuffisantException {
            if (montant > solde) {
                throw new SoldeInsuffisantException("Impossible de faire le retrait . Solde insuffisant ");
            }
            solde -= montant;
            System.out.println("Le retrait est effectue avec succes ");
        }

        public void verser(double montant) {
            solde += montant;
            System.out.println("Le versement est effectue avec succes ");
        }

    }

    public static void main(String[] args) {
        CompteBancaire compte = new CompteBancaire(157, 500.0);
        compte.verser(200.0); 

        try {
            compte.retirer(1000.0);
        } catch (SoldeInsuffisantException e) {
            System.out.println( e.getMessage());
        }

        try {
            compte.retirer(300.0); 
        } catch (SoldeInsuffisantException e) {
            System.out.println(e.getMessage());
        }

    }
}
