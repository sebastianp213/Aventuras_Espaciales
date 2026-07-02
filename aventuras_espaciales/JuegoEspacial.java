package aventuras_espaciales;
import java.util.Scanner;

public class JuegoEspacial {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.println("=== AVENTURAS ESPACIALES ===");
		
		System.out.println("Ingrese su nombre");
		String nombre = s.nextLine();
		
		System.out.println("Seleccione una nave");
		System.out.println("1. Fenix");
		System.out.println("2. Eclipse");
		System.out.println("3. Galaxian");
		
		System.out.println("Opcion: ");
		int opcion = s.nextInt();
		
		Nave nave;
		
		switch(opcion) {
		case 1:
			nave = new Fenix();
			break;
		
		case 2:
			nave = new Eclipse();
			break;
			
		case 3:
			nave = new Galaxian();
			break;
			
			
		default:
			System.out.println("Opcion invalida");
			s.close();
			return;
		
		}
		
		
		Jugador jugador = new Jugador(nombre, nave);
		
		InfoJugador.mostrarEstadoJugador(jugador);
		
		
	
		

		
	}

}
