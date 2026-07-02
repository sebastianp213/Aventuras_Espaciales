package aventuras_espaciales;

public class Jugador {

	private String nombre;
	private int energia;
	private int creditos;
	private Nave nave;
	
	public Jugador(String nombre, Nave nave) {
		this.nombre = nombre;
		this.energia = 100;
		this.creditos = 0;
		this.nave = nave;
		
		
	}

	public String getNombre() {
		return nombre;
	}


	public int getEnergia() {
		return energia;
	}

	public void setEnergia(int energia) {
		this.energia = energia;
	}

	public int getCreditos() {
		return creditos;
	}

	public void setCreditos(int creditos) {
		this.creditos = creditos;
	}

	public Nave getNave() {
		return nave;
	}

	
}
