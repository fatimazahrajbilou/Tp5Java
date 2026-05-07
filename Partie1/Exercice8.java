package Partie1;

public class Exercice8 {
	 public static void verifierAge(int age) throws Exception {
	        if (age < 18) {
	            throw new Exception("Vous devez avoir 18 ans ou plus pour continuer ");
	        }

	        System.out.println("l\'age est valide.");
	    }

	    public static void main(String[] args) {
	        try {
	            verifierAge(20); 
	            verifierAge(15); 
	        } catch (Exception e) {
	            System.out.println( e.getMessage());
	        }
	    }
}
