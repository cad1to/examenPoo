package entidades;

/**
 * Clase base de todo lo que tiene vida y puede combatir.
 */
public abstract class Entidad {

    private final String nombre;
    private int vidaActual;
    private final int vidaMaxima;
    private final int nivel;

    protected Entidad(String nombre, int vidaMaxima, int nivel) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        if (vidaMaxima <= 0 || nivel <= 0) {
            throw new IllegalArgumentException(
                    "La vida máxima y el nivel deben ser mayores que 0.");
        }

        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
    }

    public abstract int calcularAtaque();

    /**
     * Ataque normal. Método sobrecargado: ver {@link #atacar(Entidad, int)}.
     */
    public int atacar(Entidad objetivo) {
        return atacar(objetivo, 0);
    }

    /**
     * Ataque con daño extra. Método sobrecargado: ver {@link #atacar(Entidad)}.
     */
    public int atacar(Entidad objetivo, int bonus) {
        if (objetivo == null || !estaVivo() || !objetivo.estaVivo()) {
            return 0;
        }

        int ataqueBase = calcularAtaque();
        int dano = ataqueBase > 0 ? ataqueBase + Math.max(0, bonus) : 0;
        objetivo.recibirDano(dano);
        return dano;
    }

    public void recibirDano(int cantidad) {
        if (cantidad <= 0) {
            return;
        }

        vidaActual = Math.max(0, vidaActual - cantidad);
    }

    public void curar(int cantidad) {
        if (cantidad <= 0 || !estaVivo()) {
            return;
        }

        vidaActual = Math.min(vidaMaxima, vidaActual + cantidad);
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getNivel() {
        return nivel;
    }

    @Override
    public String toString() {
        return nombre + " (vida " + vidaActual + "/" + vidaMaxima + ", nivel " + nivel + ")";
    }
}
