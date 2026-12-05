package entidades;

import objetos.TipoArma;

public class Arquero extends Personaje {

    private final int punteria;
    private int flechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, int capacidadInventario,
                   int punteria, int flechas) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        this.punteria = punteria;
        this.flechas = flechas;
    }

    @Override
    public int calcularAtaque() {
        if (flechas <= 0) {
            return 0;
        }

        flechas--;
        return punteria + getNivel();
    }

    @Override
    public TipoArma getTipoArma() {
        return TipoArma.ARCO;
    }

    @Override
    public Posicion getPosicion() {
        return Posicion.ATRAS;
    }

    public int getFlechas() {
        return flechas;
    }
}
