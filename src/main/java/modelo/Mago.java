package modelo;

public class Mago extends Personaje{

    protected double MANA = 100;
    protected double poderMagico;

    public Mago(String nombre, double poderMagico){
        super(nombre);
        this.poderMagico = poderMagico;

    }

    public double getMana() {
        return MANA;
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
        MANA = MANA - 10;
        System.out.println("Mana restante: "+MANA);
        return (2 * poderMagico) + nivel;
    }

}
