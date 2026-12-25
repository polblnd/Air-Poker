package air;


public class AirPoker {
	
	public static void main(String[] args) {
		Palo  palo1 = Palo.valueOf("Picas");
        Valor valor1 = Valor.valueOf("As");

        Card carta1 = new normalCard(palo1, valor1);
        System.out.println("Etiqueta: " + carta1);
        System.out.println("Valor: " + carta1.getGameValue());

        for (Valor valor : Valor.values()) {
            for (Palo palo : Palo.values()) {
                if (valor != Valor.Joker && (palo == Palo.Negro || palo == Palo.Rojo)) {
					continue;
                }
				if (valor == Valor.Joker && (palo != Palo.Negro && palo != Palo.Rojo)) {
					continue;
				}

                Card card = new normalCard(palo, valor);
                System.out.println(card.getValor() + " " + card.getGameValue() + " " + card.getPalo());
            }
        }
	}

}
