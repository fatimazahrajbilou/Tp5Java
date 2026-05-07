package Prtie2;

public class Exercice4Partie2{
   static class EmailInvalideException extends Exception {
       public EmailInvalideException(String message)
       { 
    	   super(message);
       }
}

   static class AgeInvalideException extends Exception {
    public AgeInvalideException(String message)
    { 
    	super(message);
    	}
}

   static class InscriptionUtilisateur {
    
    public static void inscrire(String email, int age) throws EmailInvalideException, AgeInvalideException {
        
        if (email == null || !email.matches("^[A-Za-z0-9._%+-]+@gmail.com$")) {
            throw new EmailInvalideException("Erreur . Email entre n\'est pas valide ");
        }
        
        if (age < 18) {
            throw new AgeInvalideException("Erreur . Age entre n\'est pas valide ");
        }
        
        System.out.println("Inscription enregistree avec succes ");
    }
    
    public static void main(String[] args) {
        try {
            inscrire("fatimazahra@gmail.com", 25);  
            inscrire("fatimazahra!email.com", 20);   
        } catch (EmailInvalideException | AgeInvalideException e) {
            System.out.println(e.getMessage());
        }
    }
}
}