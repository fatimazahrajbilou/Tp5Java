package Partie3;

public class Exercice6Partie3 {
    public static <T> void afficherTableau(T[] tableau) {
        for (T elem : tableau) {
            System.out.print(elem + " ");
        }
        System.out.println();
    }

    public static <T> T getPremier(T[] tableau) {
        return tableau[0];
    }

    public static void main(String[] args) {
    	
        String[] mots = {"Bonjour", "Fatimazahra", "Java"};
        afficherTableau(mots);
        System.out.println("Premier element  de type String est  " + getPremier(mots));


        Integer[] nombres = {10, 20, 30, 40};
        afficherTableau(nombres);
        System.out.println("Premier element de type Int est  : " + getPremier(nombres));
    }
}
