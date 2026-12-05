package juego;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import entidades.Enemigo;
import entidades.Entidad;
import entidades.Personaje;
import entidades.Posicion;
import objetos.Objeto;

/**
 * Escenario donde un equipo combate contra enemigos por rondas.
 */
public class Mazmorra {

    public static final int TAMANO_OLEADA = 3;

    private final String nombre;
    private final Equipo equipo;
    private final List<Personaje> participantes;
    private final List<Enemigo> enemigos;
    private final List<Enemigo> oleadaActual;
    private final List<RegistroCombate> historial;
    private final List<Objeto> objetosEnSuelo;
    private int rondaActual;
    private boolean terminada;

    public Mazmorra(String nombre, Equipo equipo, List<Enemigo> enemigos) {
        if (equipo == null || equipo.getMiembrosVivos().isEmpty()) {
            throw new IllegalArgumentException(
                    "La mazmorra necesita un equipo con personajes vivos.");
        }

        if (enemigos == null || enemigos.isEmpty()) {
            throw new IllegalArgumentException("La mazmorra necesita al menos un enemigo.");
        }

        this.nombre = nombre;
        this.equipo = equipo;
        this.participantes = new ArrayList<>(equipo.getMiembros());
        this.enemigos = new ArrayList<>(enemigos);
        this.oleadaActual = new ArrayList<>();
        this.historial = new ArrayList<>();
        this.objetosEnSuelo = new ArrayList<>();
        this.rondaActual = 0;
        this.terminada = false;
        siguienteOleada();
    }

    /**
     * Ejecuta una ronda de combate.
     *
     * @return true si la mazmorra sigue en curso
     */
    public boolean ejecutarRonda() {
        if (terminada) {
            return false;
        }

        rondaActual++;

        for (Personaje personaje : participantes) {
            if (!personaje.estaVivo()) {
                continue;
            }

            Enemigo objetivo = primerEnemigoVivo();
            if (objetivo == null) {
                break;
            }

            registrarAtaque(personaje, objetivo);
        }

        for (Enemigo enemigo : oleadaActual) {
            if (!enemigo.estaVivo()) {
                continue;
            }

            if (enemigo.atacaEnArea()) {
                for (Personaje personaje : participantes) {
                    if (personaje.estaVivo()) {
                        registrarAtaque(enemigo, personaje);
                    }
                }
            } else {
                Personaje objetivo = elegirObjetivo();
                if (objetivo == null) {
                    break;
                }

                registrarAtaque(enemigo, objetivo);
            }
        }

        if (elegirObjetivo() == null) {
            terminar();
        } else if (primerEnemigoVivo() == null) {
            if (enemigos.isEmpty()) {
                terminar();
            } else {
                siguienteOleada();
            }
        }

        return !terminada;
    }

    public boolean estaTerminada() {
        return terminada;
    }

    public List<RegistroCombate> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    public List<Objeto> mostrarObjetosSuelo() {
        return Collections.unmodifiableList(objetosEnSuelo);
    }

    public List<Enemigo> getOleadaActual() {
        return Collections.unmodifiableList(oleadaActual);
    }

    public boolean equipoGano() {
        return terminada && enemigos.isEmpty() && primerEnemigoVivo() == null;
    }

    public int getRondaActual() {
        return rondaActual;
    }

    public String getNombre() {
        return nombre;
    }

    private void siguienteOleada() {
        oleadaActual.clear();
        int cuantos = enemigos.size() == 1 ? 1 : Math.min(TAMANO_OLEADA, enemigos.size() - 1);
        for (int i = 0; i < cuantos; i++) {
            oleadaActual.add(enemigos.remove(0));
        }
    }

    private Personaje elegirObjetivo() {
        for (Personaje personaje : participantes) {
            if (personaje.estaVivo() && personaje.getPosicion() == Posicion.FRENTE) {
                return personaje;
            }
        }

        for (Personaje personaje : participantes) {
            if (personaje.estaVivo()) {
                return personaje;
            }
        }

        return null;
    }

    private void registrarAtaque(Entidad atacante, Entidad objetivo) {
        int dano = atacante.atacar(objetivo);
        historial.add(new RegistroCombate(
                rondaActual, atacante.getNombre(), objetivo.getNombre(), dano));

        for (Personaje personaje : participantes) {
            if (!personaje.estaVivo() && personaje.tieneInventario()) {
                objetosEnSuelo.addAll(personaje.soltarObjetos());
            }
        }
    }

    private void terminar() {
        terminada = true;
        equipo.disolver();
    }

    private Enemigo primerEnemigoVivo() {
        for (Enemigo enemigo : oleadaActual) {
            if (enemigo.estaVivo()) {
                return enemigo;
            }
        }

        return null;
    }
}
