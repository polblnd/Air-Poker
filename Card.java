
<<<<<<< HEAD
=======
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
>>>>>>> f83b667010089ad58f1b82f45f1c956a4b321643
