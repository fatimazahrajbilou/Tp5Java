package Prtie2;

public class Exercice7Partie2 {

    static class QuotaDepasseException extends Exception {
        public QuotaDepasseException(String message) {
            super(message);
        }
    }

    public static class Telechargement {
        private static final double taillemax = 100.0;

        public static void telechargerFichier(double taille) throws QuotaDepasseException {
            if (taille > taillemax) {
                throw new QuotaDepasseException("Taille depasse ");
            }
            System.out.println("Telechargement du fichier en cours...");
        }
    }


    public static void main(String[] args) {
        try {
            Telechargement.telechargerFichier(120);
        } catch (QuotaDepasseException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        try {
            Telechargement.telechargerFichier(80);
        } catch (QuotaDepasseException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
