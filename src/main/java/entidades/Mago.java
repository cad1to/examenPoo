package entidades;

import objetos.TipoArma;

public class Mago extends Personaje {

    public static final int COSTO_HECHIZO = 10;

    private final int poderMagico;
    private int mana;

    public Mago(String nombre, int vidaMaxima, int nivel, int capacidadInventario,
                int poderMagico, int mana) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        this.poderMagico = poderMagico;
        this.mana = mana;
    }

    @Override
    public int calcularAtaque() {
        if (mana < COSTO_HECHIZO) {
            return 0;
        }

        mana -= COSTO_HECHIZO;
        return 2 * poderMagico + getNivel();
    }

    @Override
    public TipoArma getTipoArma() {
        return TipoArma.BASTON;
    }

    @Override
    public Posicion getPosicion() {
        return Posicion.ATRAS;
    }

    public int getMana() {
        return mana;
    }
}
