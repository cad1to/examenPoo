package objetos;

import entidades.Personaje;

/**
 * Elemento que se puede guardar en un inventario y usar.
 */
public abstract class Objeto {

    private final String nombre;
    private final int peso;

    protected Objeto(String nombre, int peso) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que 0.");
        }

        this.nombre = nombre;
        this.peso = peso;
    }

    public abstract void usar(Personaje personaje);

    public String getNombre() {
        return nombre;
    }

    public int getPeso() {
        return peso;
    }

    @Override
    public String toString() {
        return nombre + " (peso " + peso + ")";
    }
}
