package air;
import java.util.Scanner;

public class AirPoker {

	public static void main(String[] args) {
		String prueba;
		Scanner barajausuario = new Scanner(System.in);
    		
		Baraja baraja = new Baraja();
    		baraja.crearMazo();
	
		do {
			baraja.elegirBarajado(barajausuario);
			System.out.println("Quieres seguir revolviendo? y/n");
			prueba = barajausuario.nextLine();

		} while (prueba.equals("y"));
	}

}
