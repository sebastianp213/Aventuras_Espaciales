package aventuras_espaciales;

public class InfoJugador {

	public static void mostrarEstadoJugador(Jugador jugador) {
		System.out.println("=== Estado del jugador ===");
		
		System.out.println("Nombre: " + jugador.getNombre());
		System.out.println("Energía: " + jugador.getEnergia());
		System.out.println("Créditos: " + jugador.getCreditos());
		
		
		System.out.println("Nave: " + jugador.getNave().getNombre());
		System.out.println("Velocidad: " + jugador.getNave().getVelocidad());
		System.out.println("Vida: " + jugador.getNave().getVida());
		System.out.println("Capacidad máxima: " + jugador.getNave().getCapacidadCarga() + "toneladas");
		System.out.println("Carga actual: " + jugador.getNave().getBodega().getCargaActual() + "toneladas");
		

	}

}
