package juego;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import entidades.Personaje;

/**
 * Grupo de personajes con un número máximo de miembros.
 */
public class Equipo {

    public static final int MAX_MIEMBROS = 3;

    private final String nombre;
    private final List<Personaje> miembros;
    private boolean disuelto;

    public Equipo(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del equipo no puede estar vacío.");
        }

        this.nombre = nombre;
        this.miembros = new ArrayList<>();
    }

    /**
     * @throws EquipoLlenoException si el equipo ya está completo
     */
    public void agregar(Personaje personaje) {
        if (personaje == null || !personaje.estaVivo()) {
            throw new IllegalArgumentException("Solo se pueden agregar personajes vivos.");
        }

        if (disuelto) {
            throw new IllegalStateException("El equipo " + nombre + " ya fue disuelto.");
        }

        if (miembros.contains(personaje)) {
            return;
        }

        if (miembros.size() >= MAX_MIEMBROS) {
            throw new EquipoLlenoException(String.format(
                    "El equipo %s ya tiene %d miembros: no se puede agregar a %s.",
                    nombre, MAX_MIEMBROS, personaje.getNombre()));
        }

        Equipo anterior = personaje.getEquipo();
        if (anterior != null) {
            anterior.quitar(personaje);
        }

        miembros.add(personaje);
        personaje.setEquipo(this);
    }

    public void quitar(Personaje personaje) {
        if (miembros.remove(personaje)) {
            personaje.setEquipo(null);
        }
    }

    public void disolver() {
        for (Personaje personaje : miembros) {
            personaje.setEquipo(null);
        }

        miembros.clear();
        disuelto = true;
    }

    public List<Personaje> getMiembros() {
        return Collections.unmodifiableList(miembros);
    }

    public List<Personaje> getMiembrosVivos() {
        List<Personaje> vivos = new ArrayList<>();
        for (Personaje personaje : miembros) {
            if (personaje.estaVivo()) {
                vivos.add(personaje);
            }
        }

        return vivos;
    }

    public boolean estaDisuelto() {
        return disuelto;
    }

    public String getNombre() {
        return nombre;
    }
}
