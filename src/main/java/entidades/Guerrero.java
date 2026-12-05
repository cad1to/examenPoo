package entidades;

import objetos.TipoArma;

public class Guerrero extends Personaje {

    private final int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, int capacidadInventario,
                    int fuerza) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        this.fuerza = fuerza;
    }

    @Override
    public int calcularAtaque() {
        return fuerza + 2 * getNivel();
    }

    @Override
    public TipoArma getTipoArma() {
        return TipoArma.ESPADA;
    }

    @Override
    public Posicion getPosicion() {
        return Posicion.FRENTE;
    }

    public int getFuerza() {
        return fuerza;
    }
}
