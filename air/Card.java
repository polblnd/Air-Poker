package air;

public abstract class Card {
	private final Palo palo;
	private final Valor valor;

	protected Card(final Palo palo, final Valor valor) {
	this.palo = palo;
	this.valor = valor;
	}

	public Palo getPalo() {
		return this.palo;
	}

	public Valor getValor() {
		return this.valor;
	}

	public int getGameValue() {
		return this.valor.getValor();
	}

	public String toString() {
		return palo + "_" + valor;
	}
}

class NormalCard extends Card {
	NormalCard(Palo palo, Valor valor) {
		super(palo, valor);
	}
}

class Comodin extends Card {
	Comodin(Palo palo, Valor valor) {
		super(palo, valor);
	}
}

abstract class PowerCard extends Card {
	protected PowerCard(Palo palo, Valor valor) {
		super(palo, valor);
	}
	
	@Override
	public abstract void power(Game game);
}

class Siete extends PowerCard {
	Siete(Palo palo) {
		super(palo, Valor.Siete)
	}
}

class Ocho extends PowerCard {
	private int quimeraValue = 8;

	Ocho(Palo palo) {
		super(palo, Valor.Ocho);
	}
}

class Diez extends PowerCard {
	Diez(Palo palo) {
		super(palo, Valor.Diez);
	}
}
