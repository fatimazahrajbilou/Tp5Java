package Partie3;

public class Exercice9Partie3 {
	class Vehicule<T> {
	    T vitesse;
	}

	class Voiture<T> extends Vehicule<T> {
	    public Voiture(T vitesse) {
	        this.vitesse = vitesse;
	    }
	}

}
