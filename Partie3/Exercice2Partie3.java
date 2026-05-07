package Partie3;

public class Exercice2Partie3 {
	static class Paire<T, U> {
	    private T premier;
	    private U second;

	    public Paire(T premier, U second) {
	        this.premier = premier;
	        this.second = second;
	    }

	    public void afficherPaire() {
	        System.out.println("Le paire est ( " + premier + " , " + second +" )");
	    }

	    public static void main(String[] args) {
	        Paire<String, Integer> p = new Paire<>("Prix", 120);
	        p.afficherPaire();
	    }
	}


}
