package modelo;

public class Guerrero extends Personaje{

    protected double fuerza;

    public Guerrero(String nombre, double fuerza){
        super(nombre);
        this.fuerza = fuerza;

    }

    public double getFuerza() {
        return fuerza;
    }

    @Override
    public void recibirDano(double dano) {
        if (vida_actual - dano > 0) {
            vida_actual = vida_actual - dano;
        } else {
            vida_actual = 0;
        }
    }

    @Override
    public double calcularAtaque() {
        return (fuerza + 2) * nivel;
    }

}
