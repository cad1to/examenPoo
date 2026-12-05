package objetos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import entidades.Guerrero;

class ObjetosTest {

    @Test
    @DisplayName("La poción no excede la vida máxima y se consume")
    void pocionNoExcedeYSeConsume() {
        Guerrero g = new Guerrero("G", 100, 5, 20, 15);
        Pocion pocion = new Pocion("Poción", 2, 50);
        g.recoger(pocion);
        g.recibirDano(20);

        g.usarObjeto(pocion);

        assertEquals(100, g.getVidaActual());
        assertFalse(g.getObjetos().contains(pocion));
    }

    @Test
    @DisplayName("El inventario rechaza un objeto que excede su capacidad")
    void inventarioRechazaExceso() {
        Inventario inventario = new Inventario(10);
        inventario.agregar(new Pocion("Poción", 4, 10));

        CapacidadExcedidaException e = assertThrows(CapacidadExcedidaException.class,
                () -> inventario.agregar(new Arma("Hacha", 7, 10, TipoArma.ESPADA)));

        assertTrue(e.getMessage().contains("Hacha"));
        assertEquals(4, inventario.getPesoActual());
    }

    @Test
    @DisplayName("Agregar, quitar, peso actual y listado de solo lectura")
    void operacionesInventario() {
        Inventario inventario = new Inventario(20);
        Arma espada = new Arma("Espada", 10, 8, TipoArma.ESPADA);
        inventario.agregar(espada);
        assertEquals(10, inventario.getPesoActual());
        assertTrue(inventario.contiene(espada));

        List<Objeto> lista = inventario.listar();
        assertThrows(UnsupportedOperationException.class, () -> lista.add(espada));

        assertTrue(inventario.quitar(espada));
        assertEquals(0, inventario.getPesoActual());
    }

    @Test
    @DisplayName("Al morir, el personaje suelta sus objetos y pierde su inventario")
    void soltarObjetosAlMorir() {
        Guerrero g = new Guerrero("G", 50, 1, 20, 10);
        Pocion pocion = new Pocion("Poción", 2, 10);
        g.recoger(pocion);
        g.recibirDano(50);

        List<Objeto> soltados = g.soltarObjetos();

        assertEquals(List.of(pocion), soltados);
        assertFalse(g.tieneInventario());
    }
}
