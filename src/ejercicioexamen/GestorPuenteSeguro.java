package ejercicioexamen;

public class GestorPuenteSeguro {
	private static final int pesoMax=15000;
	private static final int nVehiculosMax=10;
	private int nVehiculosDentro=0;
	private int pesoDentro=0;
	// Lo defino como un INT y no como boolean porque al salir una ambulancia del puente no puedo asegurar que no haya más ambulancias esperando
	private int nAmbulanciasEsperando=0;
	
	public synchronized void entrarPuente(int peso) {
		while(peso+pesoDentro>pesoMax || nVehiculosDentro>= nVehiculosMax || nAmbulanciasEsperando>0) {
			try {
				wait();
			}catch(InterruptedException e) {}
		}
		nVehiculosDentro++;
		pesoDentro+=peso;
	}
	
	public synchronized void entrarPuenteAmbulancia(int peso) {
		nAmbulanciasEsperando++;
		while(nVehiculosDentro>=0 || peso+pesoDentro>pesoMax) {
			try {
				wait();
			}catch(InterruptedException e) {}
		}
		nAmbulanciasEsperando--;
		nVehiculosDentro++;
		pesoDentro+=peso;
	}
	
	public synchronized void salirPuente(int peso) {
		nVehiculosDentro--;
		pesoDentro-=peso;
		notifyAll();
	}

}
