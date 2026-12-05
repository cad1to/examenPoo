package objetos;

import entidades.Personaje;

public class Pocion extends Objeto {

    private final int vidaRestaurada;

    public Pocion(String nombre, int peso, int vidaRestaurada) {
        super(nombre, peso);
        if (vidaRestaurada <= 0) {
            throw new IllegalArgumentException("La poción debe restaurar más de 0 de vida.");
        }

        this.vidaRestaurada = vidaRestaurada;
    }

    @Override
    public void usar(Personaje personaje) {
        personaje.curar(vidaRestaurada);
        personaje.consumir(this);
    }

    public int getVidaRestaurada() {
        return vidaRestaurada;
    }

    @Override
    public String toString() {
        return getNombre() + " (+" + vidaRestaurada + " vida, peso " + getPeso() + ")";
    }
}
