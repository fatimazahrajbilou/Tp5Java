package Partie1;


public class Exercice3 {
	static class AccederTab{
		 public static void accederTableau(int[] tableau, int i) {
		        if (i>= 0 && i < tableau.length)
		            System.out.println("le contenu de l\'indice "+i +"est "+ tableau[i]);
		        System.out.println("L\'indice incorrect.");
		    }
		 public static void accederTableau1(int[] tab, int j)
		 {
			 try {
			 System.out.println("le contenu de l\'indice "+j +"est "+ tab[j]);
			 }
			 catch(ArrayIndexOutOfBoundsException e)
			 {
				 System.out.println("L\'indice invalide.");  
			 }
		 }
	}
	
	public static void main(String[] args) {
		int[] tab = new int[5]; 
		AccederTab.accederTableau1(tab,6);
	}

}
