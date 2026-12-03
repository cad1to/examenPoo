package modelo;

public abstract class Personaje {
    protected  String nombre;
    protected  double vida_actual;
    protected static int VIDA_MAXIMA = 100;
    protected int nivel;

    Personaje (String nombre){
        this.nombre = nombre;
        this.vida_actual = VIDA_MAXIMA;
        this.nivel = 1;
    }

    public abstract void recibirDano(double dano);

    public abstract double calcularAtaque();

    public String getNombre() {
        return nombre;
    }

    public double getVida_actual() {
        return vida_actual;
    }

    public int getNivel() {
        return nivel;
    }


}
