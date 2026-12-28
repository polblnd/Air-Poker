package air;

enum Palo {

    Picas, Corazones, Diamantes, Treboles, Negro, Rojo;

    private static final Palo[] palos = Palo.values();

    public static Palo getPalo(int i) {
        return Palo.palos[i];
    }
}
