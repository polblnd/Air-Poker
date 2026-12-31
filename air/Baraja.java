package air;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.EnumSet;
import java.util.Collections;
import java.util.Random;

public class Baraja {
    private final List<Card> mazo = new ArrayList<>();

    public void crearMazo() {
        mazo.clear();
        Palo[] palos = {Palo.Picas, Palo.Corazones, Palo.Diamantes, Palo.Treboles};

        for (Palo palo : palos) { // Crear variacion que incluya PowerCard
            mazo.add(new Comodin(palo, Valor.Dos));

            for (Valor valor : EnumSet.range(Valor.Tres, Valor.As)) {
                mazo.add(switch (valor));	
		case Siete -> new Siete(palo);
		case Ocho -> new Ocho(palo);
		case Diez -> new Diez(palo);
		default -> new NormalCard(palo);
            }
        }

        mazo.add(new Comodin(Palo.Negro, Valor.Joker));
        mazo.add(new Comodin(Palo.Rojo, Valor.Joker));
    }

    public boolean isEmpty() { // Checar si el mazo esta vacío
        return mazo.size() == 0;
    }
    public void elegirBarajado(Scanner barajausuario) {
    	System.out.println("Que barajeado quieres?");
    	System.out.println("1) Randomizado  2) Corte  3) Riffle");
    	String opcion = barajausuario.nextLine();

    	switch (opcion) {
        	case "1" -> barajar(Barajeado.Randomizado);
        	case "2" -> barajar(Barajeado.Corte);
        	case "3" -> barajar(Barajeado.Riffle);
    	}

    	System.out.println("Nuevo orden:");
    	prueba();
    }
    public void barajar(Barajeado tipo) {
	tipo.barajeando(mazo);
    }

    public void prueba() {
	for (Card carta : mazo) {
		System.out.println(carta);
	}
	System.out.println("Total de cartas: " + mazo.size());
    }

}
