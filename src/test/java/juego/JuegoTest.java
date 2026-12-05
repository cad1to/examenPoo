package juego;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import entidades.Arquero;
import entidades.Dragon;
import entidades.Enemigo;
import entidades.Guerrero;
import entidades.Mago;
import entidades.Orco;
import entidades.Personaje;
import objetos.Pocion;

class JuegoTest {

    @Test
    @DisplayName("Equipo rechaza al cuarto miembro")
    void equipoRechazaCuarto() {
        Equipo equipo = new Equipo("E");
        equipo.agregar(new Guerrero("G", 100, 1, 10, 10));
        equipo.agregar(new Mago("M", 100, 1, 10, 10, 50));
        equipo.agregar(new Arquero("A", 100, 1, 10, 10, 10));

        assertThrows(EquipoLlenoException.class,
                () -> equipo.agregar(new Guerrero("G2", 100, 1, 10, 10)));
        assertEquals(3, equipo.getMiembros().size());
    }

    @Test
    @DisplayName("Al cambiar de equipo, el personaje deja el anterior")
    void cambioDeEquipo() {
        Guerrero g = new Guerrero("G", 100, 1, 10, 10);
        Equipo a = new Equipo("A");
        Equipo b = new Equipo("B");
        a.agregar(g);

        b.agregar(g);

        assertFalse(a.getMiembros().contains(g));
        assertTrue(b.getMiembros().contains(g));
        assertSame(b, g.getEquipo());
    }

    @Test
    @DisplayName("Disolver el equipo deja a los personajes vivos y sin equipo")
    void disolverConservaPersonajes() {
        Guerrero g = new Guerrero("G", 100, 1, 10, 10);
        Equipo equipo = new Equipo("E");
        equipo.agregar(g);

        equipo.disolver();

        assertTrue(equipo.estaDisuelto());
        assertTrue(g.estaVivo());
        assertNull(g.getEquipo());
    }

    @Test
    @DisplayName("Mazmorra registra atacante, objetivo y daño")
    void mazmorraRegistraCombate() {
        Guerrero g = new Guerrero("Thoren", 100, 5, 10, 15);
        Equipo equipo = new Equipo("E");
        equipo.agregar(g);
        Mazmorra mazmorra = new Mazmorra("M", equipo, List.of(new Orco("Orco", 100, 3)));

        mazmorra.ejecutarRonda();

        List<RegistroCombate> historial = mazmorra.getHistorial();
        assertEquals(2, historial.size());
        RegistroCombate primero = historial.get(0);
        assertEquals(1, primero.getRonda());
        assertEquals("Thoren", primero.getAtacante());
        assertEquals("Orco", primero.getObjetivo());
        assertEquals(25, primero.getDano());
        assertEquals("Orco", historial.get(1).getAtacante());
        assertEquals(14, historial.get(1).getDano());
        assertThrows(UnsupportedOperationException.class,
                () -> historial.add(new RegistroCombate(9, "x", "y", 0)));
    }

    @Test
    @DisplayName("Al morir el personaje sus objetos caen al suelo y el equipo se disuelve")
    void personajeEliminadoSueltaObjetos() {
        Mago m = new Mago("Ilsa", 10, 1, 10, 1, 0);
        Pocion pocion = new Pocion("Poción", 2, 10);
        m.recoger(pocion);
        Equipo equipo = new Equipo("E");
        equipo.agregar(m);
        List<Enemigo> enemigos = List.of(new Dragon("Dragón", 500, 5));
        Mazmorra mazmorra = new Mazmorra("M", equipo, enemigos);

        boolean sigue = mazmorra.ejecutarRonda();

        assertFalse(sigue);
        assertTrue(mazmorra.estaTerminada());
        assertFalse(m.tieneInventario());
        assertEquals(List.of(pocion), mazmorra.mostrarObjetosSuelo());
        assertTrue(equipo.estaDisuelto());
    }

    @Test
    @DisplayName("Los orcos atacan primero al personaje del frente")
    void orcoAtacaAlFrente() {
        Personaje mago = new Mago("Mago", 100, 1, 10, 1, 0);
        Personaje guerrero = new Guerrero("Guerrero", 100, 1, 10, 1);
        Equipo equipo = new Equipo("E");
        equipo.agregar(mago);
        equipo.agregar(guerrero);
        Mazmorra mazmorra = new Mazmorra("M", equipo, List.of(new Orco("Orco", 500, 1)));

        mazmorra.ejecutarRonda();

        List<RegistroCombate> historial = mazmorra.getHistorial();
        RegistroCombate ultimo = historial.get(historial.size() - 1);
        assertEquals("Orco", ultimo.getAtacante());
        assertEquals("Guerrero", ultimo.getObjetivo());
    }
}
