package entidades;

public class Dragon extends Enemigo {

    private static final int ALIENTO_FUEGO = 15;

    public Dragon(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }

    @Override
    public int calcularAtaque() {
        return ALIENTO_FUEGO + 3 * getNivel();
    }

    @Override
    public boolean atacaEnArea() {
        return true;
    }
}
