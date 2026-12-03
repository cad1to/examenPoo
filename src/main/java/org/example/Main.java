package org.example;

import modelo.Arquero;
import modelo.Guerrero;
import modelo.Mago;
import modelo.Personaje;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Personaje guerrero = new Guerrero("Diego", 1.2);
        Personaje mago = new Mago("Rafa", 10);
        Personaje arquero = new Arquero("Isaa", 10);
        System.out.println("Vida del Guerrero: " + guerrero.getVida_actual());
        guerrero.recibirDano(mago.calcularAtaque());
        System.out.println("El guerrero despues de recibir daño del mago: " + guerrero.getVida_actual());
        mago.recibirDano(arquero.calcularAtaque());
        System.out.println("El mago despues de recibir daño del arquero: " + mago.getVida_actual());
        arquero.recibirDano(guerrero.calcularAtaque());
        System.out.println("El aquero despues de recibir daño del guerrero: " + arquero.getVida_actual());

    }
}
