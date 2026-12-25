package air;

	enum Palo {
	
		Picas, Corazones, Diamantes, Treboles, Negro, Rojo;

		private static final Palo[] palos = Palo.values();
		public static Palo getPalo(int i) {
			
			return Palo.palos[i];
		}

	}

	enum Valor {
	
		Joker(1), Dos(2), Tres(3), Cuatro(4), Cinco(5), Seis(6), Siete(7), Ocho(8), Nueve(9), Diez(10), J(11), Q(12), K(13), As(14);

		private final int valor;

		Valor(int valor) {
			this.valor = valor;
		}
		public int getValor() {
			return valor;
		}
	}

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
		
		@Override
		public String toString() {
			return palo + "_" + valor;
		}
	}

	class normalCard extends Card {
    	public normalCard(Palo palo, Valor valor) {
        	super(palo, valor);
    	}
	}
