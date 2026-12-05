package entidades;

/**
 * Entidad hostil, sin inventario ni equipo.
 */
public abstract class Enemigo extends Entidad {

    protected Enemigo(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }

    public boolean atacaEnArea() {
        return false;
    }
}
