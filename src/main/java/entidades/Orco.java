package entidades;

public class Orco extends Enemigo {

    private static final int FUERZA_BRUTA = 8;

    public Orco(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }

    @Override
    public int calcularAtaque() {
        return FUERZA_BRUTA + 2 * getNivel();
    }
}
