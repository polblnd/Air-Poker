package air;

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
                mazo.add(new NormalCard(palo, valor));
            }
        }

        mazo.add(new Comodin(Palo.Negro, Valor.Joker));
        mazo.add(new Comodin(Palo.Rojo, Valor.Joker));
    }

    public boolean isEmpty() { // Checar si el mazo esta vacío
        return mazo.size() == 0;
    }

    public void barajar() {

    }

    public void prueba() {
        for (Card carta : mazo) {
            System.out.println(carta);
        }
        System.out.println("Total: " + mazo.size());
    }
}
