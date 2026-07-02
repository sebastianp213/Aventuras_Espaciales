package aventuras_espaciales;

public class PlanetaRocoso extends Planeta{
	
	public PlanetaRocoso(String nombre) {
		super(nombre, "Rocoso");
	
	}
	
	public void probabilidadesRecursos() {
		System.out.println("Mineral comun: 60%");
		System.out.println("Cristal: 25%");
		System.out.println("Nucelo energetico: 15%");
	}

}
