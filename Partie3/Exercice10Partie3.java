package Partie3;

public class Exercice10Partie3 {
	class Repository<T> {
	    void save(T obj) {
	        System.out.println("l\'Objet sauvegarde " );
	    }
	}

	class User {
	    String nom;
	    public User(String nom)
	    { this.nom = nom; 
	    }
	    public String toString() {
	    	return nom;
	    	}
	}

	class UserRepository extends Repository<User> {}


}
