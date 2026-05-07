package Partie3;

import java.util.Arrays;
import java.util.List;

public class Exercice11Partie3 {
	public static void afficherListe(List<?> liste) {
        for (Object element : liste) {
            System.out.println(element);
        }
    }

    public static void main(String[] args) {
        List<String> noms = Arrays.asList("Ali", "Sara");
        afficherListe(noms);
    }
}
