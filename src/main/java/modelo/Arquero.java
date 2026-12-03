package modelo;

public class Arquero extends Personaje{

    protected double flechas = 100;
    protected double punteria;

    public Arquero(String nombre, double punteria){
        super(nombre);
        this.punteria = punteria;

    }

    public double getFlechas() {
        return flechas;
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
        flechas = flechas - 1;
        System.out.println("Flechas restante: " + flechas);
        return punteria + nivel;
    }

}
