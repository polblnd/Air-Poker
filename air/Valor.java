package air;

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
