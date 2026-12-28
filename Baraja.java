package air;

import java.util.ArrayList;
import java.util.List;


public class Baraja {
    private final List<Card> mazo = new ArrayList<>();

    public void crearMazo() {
        mazo.clear();

        for (Palo palo : palos()) {
            for (Valor valor : Valor.values()) {
                if (valor != Valor.Joker) {
                    mazo.add(crearCarta(palo, valor));
                }
            }
        }

        mazo.add(new Card(Palo.Negro, Valor.Joker));
        mazo.add(new Card(Palo.Negro, Valor.Joker));
    }
}
