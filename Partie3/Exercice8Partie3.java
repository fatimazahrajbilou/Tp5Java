package Partie3;

public class Exercice8Partie3 {
	static class Animal<T> {
	    T nom;
	}

	static class Chien extends Animal<String> {
	    public Chien(String nom) {
	        this.nom = nom;
	    }
	}
	
	public static void main(String[] args) {
        Chien chien = new Chien("Border Collie");

        System.out.println("Nom du chien est " + chien.nom);
    }

}
