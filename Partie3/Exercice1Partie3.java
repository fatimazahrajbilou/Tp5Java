package Partie3;

public class Exercice1Partie3 {
	static class Boite<T> {
	    private T contenu;

	    public void setContenu(T contenu) {
	        this.contenu = contenu;
	    }

	    public T getContenu() {
	        return contenu;
	    }

	    public static void main(String[] args) {
	        Boite<String> BoiteString = new Boite<>();
	        BoiteString.setContenu("Hello world ");
	        System.out.println(BoiteString.getContenu());

	        Boite<Integer> BoiteInt = new Boite<>();
	        BoiteInt.setContenu(2026);
	        System.out.println(BoiteInt.getContenu());
	    }
	}

	
}
