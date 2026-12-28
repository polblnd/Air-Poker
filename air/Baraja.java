package air;

import java.util.ArrayList;
import java.util.List;

public class Baraja {
    private final List<Card> mazo = new ArrayList<>();

    public void crearMazo() {
        mazo.clear();
        Palo[] palos = {Palo.Picas, Palo.Corazones, Palo.Diamantes, Palo.Treboles};

        for (Palo palo : palos) {
            for (Valor valor : Valor.values()) {
                if (valor != Valor.Joker) {
                    if (valor == Valor.Dos) {
                        mazo.add(new Comodin(palo, valor));
                    } else {
                        mazo.add(new NormalCard(palo, valor));
                    }
                }
            }
        }

        mazo.add(new Comodin(Palo.Negro, Valor.Joker));
        mazo.add(new Comodin(Palo.Rojo, Valor.Joker));
    }

    public void prueba() {
        for (Card carta : mazo) {
            System.out.println(carta);
        }
        System.out.println("Total: " + mazo.size());
    }
}
