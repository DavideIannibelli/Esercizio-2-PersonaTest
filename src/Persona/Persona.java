package Persona;

public class Persona {
	public String nome;
	public String cognome;
	public int eta;
	
	public void calcolaEta() {
		int giorni = 365;
		int ore = 24;
		int minuti = 60;
		int secondi = 60;
			System.out.println("Tu vivi da " + eta*giorni +" giorni e " + eta*giorni*ore*minuti*secondi + " secondi");
}
}
