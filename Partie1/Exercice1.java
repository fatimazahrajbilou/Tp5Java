package Partie1;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Exercice1 {
	static class calcul
	{
		public static void division(int a,int b)
		{
			  try {  
			        System.out.println("le resultat de la division est " + a/b); 
			    }
			  catch (ArithmeticException e) { 
			        System.out.println("ArithmetiqueException !"); 
			    }
		}
	}

	public static void main(String[] args) {
		int a=0,b=0;
		
		try {
		Scanner input =new Scanner(System.in);
		System.out.println("Entrer le premier nombre");
		a=input.nextInt();
		System.out.println("Entrer le deuxieme nombre");
		b=input.nextInt();
		}
		catch(InputMismatchException e){	
			System.out.println("Saisie invalide des donnees"); 
		}

		calcul.division(a,b);

	}
}
