package Partie1;

public class Exercice2 {
	static class Afficher{
		public static void AfficherLongueur(String chaine)
		{
			if(chaine == null)
				System.out.println("la chaine est null . Impossible de calculer sa longueur");
			System.out.println("la longueur de la chaine est "+chaine.length());
		}
		
		public static void AfficherLongueur1(String chaine)
		{
			try {
				System.out.println("la longueur de la chaine est "+chaine.length());
			}
			catch(NullPointerException e) {
				System.out.println("la chaine est null . Impossible de calculer sa longueur ");
			}
			}
	}

	public static void main(String[] args) {
		
		String a=null;
		Afficher.AfficherLongueur1(a);

	}

}
