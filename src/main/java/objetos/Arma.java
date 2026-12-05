package objetos;

import entidades.Personaje;

public class Arma extends Objeto {

    private final int danoBase;
    private final TipoArma tipo;

    public Arma(String nombre, int peso, int danoBase, TipoArma tipo) {
        super(nombre, peso);
        if (danoBase < 0 || tipo == null) {
            throw new IllegalArgumentException(
                    "El arma necesita un daño base válido y un tipo.");
        }

        this.danoBase = danoBase;
        this.tipo = tipo;
    }

    @Override
    public void usar(Personaje personaje) {
        personaje.equiparArma(this);
    }

    /**
     * Daño extra que aporta el arma según el tipo de personaje.
     */
    public int calcularBonus(Personaje personaje) {
        if (tipo == personaje.getTipoArma()) {
            return danoBase;
        }

        return danoBase * 25 / 100;
    }

    public int getDanoBase() {
        return danoBase;
    }

    public TipoArma getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return getNombre() + " (" + tipo + ", daño " + danoBase + ", peso " + getPeso() + ")";
    }
}
