package Partie1;

public class Exercice4 {
		public static void ConvertirStringToEntier(String  s)
		{
			try {
	            System.out.println("Le nombre converti est " +Integer.parseInt(s));
	        } catch (NumberFormatException e) {
	            System.out.println("Erreur :la chaîne ne contient pas un nombre valide .");
	        }
		}

	public static void main(String[] args) {
		String s="helloY";
		ConvertirStringToEntier(s);

	}

}
