package Partie3;

public class Exercice7Partie3 {
	public static <T extends Number> double somme(T a, T b) {
	    return a.doubleValue() + b.doubleValue();
	}
	public static void main(String[] args) {
     
        Integer x = 10, y = 20;
        System.out.println("Somme de deux entier  : " + somme(x, y));
        

        Float f1 = 3.2f, f2 = 4.8f;
        System.out.println("Somme de deux Float : " + somme(f1, f2));

        Double a = 5.5, b = 2.3;
        System.out.println("Somme de deux Double : " + somme(a, b));

    }

}
