package Partie3;

public class Exercice4Partie3 {
	interface Comparateur<T> {
	    int comparer(T a, T b);
	}

	static class ComparateurEntier implements Comparateur<Integer> {
	    public int comparer(Integer a, Integer b) {
	        return Integer.compare(a, b);
	    }
	}

	static class ComparateurString implements Comparateur<String> {
	    public int comparer(String a, String b) {
	        return Integer.compare(a.length(), b.length());
	    }
	}

	public static void main(String[] args) {
		
        Comparateur<Integer> comparerInt = new ComparateurEntier();
        System.out.println("Le resultat de Comparaison entre 10 et 20 est " + comparerInt.comparer(10, 20));
        System.out.println("Le resultat de Comparaison entre 30 et 15 est  " + comparerInt.comparer(30, 15));

   
        Comparateur<String> compStr = new ComparateurString();
        System.out.println("\nLe resultat de Comparaison (stylo,crayon) : " + compStr.comparer("stylo", "crayon"));
        System.out.println("Le resulatat de Comparaison (banane, kiwi) : " + compStr.comparer("banane", "kiwi"));
    }

}
