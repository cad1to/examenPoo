package entidades;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import objetos.Arma;
import objetos.TipoArma;

class EntidadesTest {

    @Test
    @DisplayName("Guerrero: fuerza + 2 × nivel")
    void ataqueGuerrero() {
        Guerrero g = new Guerrero("G", 100, 5, 20, 15);
        assertEquals(25, g.calcularAtaque());
    }

    @Test
    @DisplayName("Mago: 2 × poderMagico + nivel, gasta 10 de maná y sin maná ataca 0")
    void ataqueMagoYSinMana() {
        Mago m = new Mago("M", 60, 4, 10, 12, 15);
        assertEquals(28, m.calcularAtaque());
        assertEquals(5, m.getMana());
        assertEquals(0, m.calcularAtaque());
        assertEquals(5, m.getMana());
    }

    @Test
    @DisplayName("Arquero: punteria + nivel, gasta 1 flecha y sin flechas ataca 0")
    void ataqueArqueroYSinFlechas() {
        Arquero a = new Arquero("A", 80, 4, 10, 14, 1);
        assertEquals(18, a.calcularAtaque());
        assertEquals(0, a.getFlechas());
        assertEquals(0, a.calcularAtaque());
    }

    @Test
    @DisplayName("El Dragón causa más daño que el Orco al mismo nivel")
    void dragonMasFuerteQueOrco() {
        Dragon dragon = new Dragon("D", 100, 3);
        Orco orco = new Orco("O", 100, 3);

        assertTrue(dragon.calcularAtaque() > orco.calcularAtaque());
    }

    @Test
    @DisplayName("recibirDano nunca deja la vida por debajo de 0")
    void vidaNoBajaDeCero() {
        Orco o = new Orco("O", 30, 1);
        o.recibirDano(500);
        assertEquals(0, o.getVidaActual());
        assertFalse(o.estaVivo());
    }

    @Test
    @DisplayName("Personaje ataca a Enemigo y viceversa usando el tipo base Entidad")
    void ataquePolimorfico() {
        Entidad guerrero = new Guerrero("G", 100, 5, 20, 15);
        Entidad orco = new Orco("O", 100, 3);
        assertEquals(25, guerrero.atacar(orco));
        assertEquals(75, orco.getVidaActual());
        assertEquals(14, orco.atacar(guerrero));
        assertEquals(86, guerrero.getVidaActual());
    }

    @Test
    @DisplayName("Sobrecarga: el arma de su tipo suma completo; de otro tipo, 25 %")
    void bonusDeArma() {
        Guerrero g = new Guerrero("G", 100, 5, 30, 15);
        Arma espada = new Arma("Espada", 5, 8, TipoArma.ESPADA);
        Arma arco = new Arma("Arco", 5, 8, TipoArma.ARCO);
        g.recoger(espada);
        g.recoger(arco);

        g.usarObjeto(espada);
        assertEquals(33, g.atacar(new Orco("O1", 100, 1)));
        g.usarObjeto(arco);
        assertEquals(27, g.atacar(new Orco("O2", 100, 1)));
    }
}
