package aventuras_espaciales;

public class Nave {

	private String nombre;
	private String velocidad;
	private int capacidadCarga;
	private int vida;
	private Bodega bodega;
	
	public Nave(String nombre, String velocidad, int capacidadCarga) {
		
		this.nombre = nombre;
		this.velocidad = velocidad;
		this.capacidadCarga = capacidadCarga;
		this.vida = 100;
		this.bodega = new Bodega();
	}

	public String getNombre() {
		return nombre;
	}

	public String getVelocidad() {
		return velocidad;
	}

	public int getCapacidadCarga() {
		return capacidadCarga;
	}

	public int getVida() {
		return vida;
	}
	
	public void setVida(int vida) {
		this.vida = vida;
	}

	public Bodega getBodega() {
		return bodega;
	}

	
	
	
}
