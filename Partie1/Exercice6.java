package Partie1;

public class Exercice6 {
	public static class Machine {
	    private boolean etatdemachine;
	    public Machine (boolean etat)
	    {
	    	this.etatdemachine=etat;
	    }
	    public void demarrer() throws IllegalStateException {
	        if (etatdemachine) {
	            throw new IllegalStateException("Impossible : la machine est sous mode on");
	        }
	        etatdemachine = true;
	        System.out.println("la machine demarre.");
	    }
	}
	    public static void main(String[] args) {
	        Machine machine = new Machine(true);
	        try {
	            machine.demarrer();
	        } catch (IllegalStateException e) {
	            System.out.println(e.getMessage());
	        }
	        
	        
	    }


}
