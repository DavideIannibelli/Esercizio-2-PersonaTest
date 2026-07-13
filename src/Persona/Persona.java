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
		
		int etaGiorni = eta * giorni;
		long etaSecondi = (long) etaGiorni * ore * minuti * secondi;
		
		
			System.out.println("Tu vivi da " + etaGiorni+" giorni e " + etaSecondi + " secondi");
}
	public void conversioneGradi() {
		double gradiF = 80.5;
		double gradiC = (gradiF - 32) * 5.0 / 9.0;
		System.out.println("Ci sono " + gradiC+ "°C o se vuoi saperlo in gradi Fahrenheit "+ gradiF +"°F");
		
		
	}
}
