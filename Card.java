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
		
		@Override
		public String toString() {
			return palo + "_" + valor;
		}
	}
