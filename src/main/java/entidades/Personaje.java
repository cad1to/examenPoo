package entidades;

import java.util.ArrayList;
import java.util.List;

import juego.Equipo;
import objetos.Arma;
import objetos.Inventario;
import objetos.Objeto;
import objetos.TipoArma;

/**
 * Entidad controlada por un jugador, con inventario y equipo.
 */
public abstract class Personaje extends Entidad {

    private Inventario inventario;
    private Equipo equipo;
    private Arma armaEquipada;

    protected Personaje(String nombre, int vidaMaxima, int nivel, int capacidadInventario) {
        super(nombre, vidaMaxima, nivel);
        this.inventario = new Inventario(capacidadInventario);
    }

    public abstract TipoArma getTipoArma();

    public abstract Posicion getPosicion();

    @Override
    public int atacar(Entidad objetivo) {
        int bonus = armaEquipada == null ? 0 : armaEquipada.calcularBonus(this);
        return atacar(objetivo, bonus);
    }

    public void recoger(Objeto objeto) {
        verificarInventario();
        inventario.agregar(objeto);
    }

    public void usarObjeto(Objeto objeto) {
        verificarInventario();
        if (!inventario.contiene(objeto)) {
            throw new IllegalArgumentException(
                    getNombre() + " no lleva " + objeto.getNombre() + ".");
        }

        objeto.usar(this);
    }

    public void consumir(Objeto objeto) {
        verificarInventario();
        inventario.quitar(objeto);
        if (objeto == armaEquipada) {
            armaEquipada = null;
        }
    }

    public void equiparArma(Arma arma) {
        verificarInventario();
        if (!inventario.contiene(arma)) {
            throw new IllegalArgumentException(
                    getNombre() + " no lleva " + arma.getNombre() + ".");
        }

        this.armaEquipada = arma;
    }

    /**
     * Vacía y elimina el inventario, y devuelve los objetos que tenía.
     */
    public List<Objeto> soltarObjetos() {
        if (inventario == null) {
            return new ArrayList<>();
        }

        List<Objeto> soltados = inventario.vaciar();
        inventario = null;
        armaEquipada = null;
        return soltados;
    }

    public boolean tieneInventario() {
        return inventario != null;
    }

    public List<Objeto> getObjetos() {
        verificarInventario();
        return inventario.listar();
    }

    public int getPesoCargado() {
        return inventario == null ? 0 : inventario.getPesoActual();
    }

    public Arma getArmaEquipada() {
        return armaEquipada;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    private void verificarInventario() {
        if (inventario == null) {
            throw new IllegalStateException(
                    getNombre() + " fue eliminado: su inventario ya no existe.");
        }
    }
}
