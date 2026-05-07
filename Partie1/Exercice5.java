package Partie1;

public class Exercice5 {
	public static double racineCarree(int x) throws IllegalArgumentException {
	    if (x < 0) {
	        throw new IllegalArgumentException("nombre negatif");
	    }
	    return Math.sqrt(x);
	}

	public static void main(String[] args) {
	    int x = -2;

	    try {
	        System.out.println("La racine carree de " + x + " est " + racineCarree(x));
	    } catch (IllegalArgumentException e) {
	        System.out.println("Impossible de calculer la racine carree d'un nombre negatif");
	    }
	}

}
