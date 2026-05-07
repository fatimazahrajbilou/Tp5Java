package Partie3;
import java.util.*;

public class Exercice12Partie3 {
	
	    public static void afficherNombres(List<? extends Number> liste) {
	        for (Number nombre : liste) {
	            System.out.println(nombre);
	        }
	    }

	    public static void main(String[] args) {
	     
	        List<Integer> entiers = Arrays.asList(10, 20, 30);
	        System.out.println("la Liste des entiers ");
	        afficherNombres(entiers);

	      
	        List<Double> doubles = Arrays.asList(1.5, 2.7, 3.9);
	        System.out.println("la Liste des doubles ");
	        afficherNombres(doubles);
	    }
	}
