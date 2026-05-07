package Partie3;

public class Exercice3Partie3 {
	interface Calcul<T> {
	    T addition(T a, T b);
	}

	static class CalculInt implements Calcul<Integer> {
	    public Integer addition(Integer a, Integer b) {
	        return a + b;
	    }
	}

	static class CalculDouble implements Calcul<Double> {
	    public Double addition(Double a, Double b) {
	        return a + b;
	    }
	}
	

    public static void main(String[] args) {
        CalculInt calculint = new CalculInt();
        System.out.println("Addition de deux intiers : " + calculint.addition(5, 7));

        CalculDouble calculdouble = new CalculDouble();
        System.out.println("Addition entre deux nombres de type double : " + calculdouble.addition(3.5, 2.2));
    }


}
