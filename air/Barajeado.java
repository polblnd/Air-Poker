package air;

import java.util.ArrayList;
import java.util.List;
import java.util.EnumSet;
import java.util.Collections;
import java.util.Random;

enum Barajeado {
    Randomizado, Corte, Riffle, Pila;

    void barajeando(List<Card> mazo) {
        case Randomizado -> Collections.shuffle(mazo)
        case Corte -> cortar(mazo)
        case Riffle -> riffle(mazo)
        case Pila -> pila(mazo)
    }

    private static void cortar(List<Card> mazo) {
        int corte = 3;
        int cortado = mazo.size() / 2;
    }
}
