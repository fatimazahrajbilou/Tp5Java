package Partie1;

public class Exercice7 {
    public static void methodeA() {
        try {
            methodeB();
        } catch (Exception e) {
            System.out.println("Exception geree dans A : " + e.getMessage());
        }
    }

    public static void methodeB() throws Exception {
        methodeC();
    }

    public static void methodeC() throws Exception {
        throw new Exception("Exception lancee dans C");
    }

    public static void main(String[] args) {
    	
        methodeA();
        
        try {
            methodeB();
        } catch (Exception e) {
            System.out.println( e.getMessage());
        }
    }
}
