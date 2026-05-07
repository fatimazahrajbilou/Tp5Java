package Prtie2;

public class Exercice5Partie2 {

    static class AuthentificationException extends Exception {
        public AuthentificationException(String message) {
            super(message);
        }
    }
    static class Authentification {
        private String nomUtilisateur = "fatima zahra";
        private String passWord = "1234";

        public void login(String username, String password) throws AuthentificationException {
            if (!username.equals(nomUtilisateur) || !password.equals(passWord)) {
                throw new AuthentificationException("Les informations entrees incorrectes");
            }
            System.out.println("Connexion  reussie ");
        }
    }

    public static void main(String[] args) {
        Authentification authentification = new Authentification();

        try {
            authentification.login("utilisateur1", "00000"); 
        } catch (AuthentificationException e) {
            System.out.println(e.getMessage());
        }

        try {
            authentification.login("fatima zahra", "1234");
        } catch (AuthentificationException e) {
            System.out.println( e.getMessage());
        }
    }

}
