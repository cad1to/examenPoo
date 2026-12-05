package juego;

/**
 * Registro inmutable de un ataque.
 */
public final class RegistroCombate {

    private final int ronda;
    private final String atacante;
    private final String objetivo;
    private final int dano;

    public RegistroCombate(int ronda, String atacante, String objetivo, int dano) {
        this.ronda = ronda;
        this.atacante = atacante;
        this.objetivo = objetivo;
        this.dano = dano;
    }

    public int getRonda() {
        return ronda;
    }

    public String getAtacante() {
        return atacante;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public int getDano() {
        return dano;
    }

    @Override
    public String toString() {
        return String.format("Ronda %d: %s atacó a %s y causó %d de daño",
                ronda, atacante, objetivo, dano);
    }
}
