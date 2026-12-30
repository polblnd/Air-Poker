package air;

import java.util.ArrayList;
import java.util.List;
import java.util.EnumSet;
import java.util.Collections;
import java.util.Random;

enum Barajeado {
    Randomizado, Corte, Riffle;

    void barajeando(List<Card> mazo) {
	switch (this) {
        case Randomizado -> Collections.shuffle(mazo);
        case Corte -> cortar(mazo);
        case Riffle -> riffle(mazo);
	}
    }

    private static void cortar(List<Card> mazo) {
        int corte = 30;
	if (mazo.size() <= corte) {
		return;
	}
        int cortado = mazo.size() - corte;
        List<Card> partearriba = new ArrayList<>(mazo.subList(corte, mazo.size()));
        List<Card> parteabajo = new ArrayList<>(mazo.subList(0, corte));

        mazo.clear();
        mazo.addAll(partearriba);
        mazo.addAll(parteabajo);
    }

    private static void riffle(List<Card> mazo) {
	int mitad = mazo.size() / 2;
	
	List<Card> primermazo = new ArrayList<>(mazo.subList(0, mitad));
	List<Card> segundomazo = new ArrayList<>(mazo.subList(mitad, mazo.size()));

	mazo.clear();
	for (int i = 0; i < mitad; i++) {
		mazo.add(segundomazo.get(i));
		mazo.add(primermazo.get(i));
	}
    }
}
