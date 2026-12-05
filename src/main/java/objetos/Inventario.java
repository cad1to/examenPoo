package objetos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Guarda objetos hasta una capacidad máxima de peso.
 */
public class Inventario {

    private final int capacidadMaxima;
    private final List<Objeto> objetos;

    public Inventario(int capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que 0.");
        }

        this.capacidadMaxima = capacidadMaxima;
        this.objetos = new ArrayList<>();
    }

    /**
     * @throws CapacidadExcedidaException si el objeto no cabe
     */
    public void agregar(Objeto objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("No se puede agregar un objeto nulo.");
        }

        if (getPesoActual() + objeto.getPeso() > capacidadMaxima) {
            throw new CapacidadExcedidaException(String.format(
                    "No cabe \"%s\" (peso %d): el inventario lleva %d de %d de capacidad.",
                    objeto.getNombre(), objeto.getPeso(), getPesoActual(), capacidadMaxima));
        }

        objetos.add(objeto);
    }

    public boolean quitar(Objeto objeto) {
        return objetos.remove(objeto);
    }

    public boolean contiene(Objeto objeto) {
        return objetos.contains(objeto);
    }

    public int getPesoActual() {
        int total = 0;
        for (Objeto objeto : objetos) {
            total += objeto.getPeso();
        }

        return total;
    }

    public List<Objeto> listar() {
        return Collections.unmodifiableList(objetos);
    }

    public List<Objeto> vaciar() {
        List<Objeto> sacados = new ArrayList<>(objetos);
        objetos.clear();
        return sacados;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }
}
