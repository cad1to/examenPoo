package juego;

import java.util.ArrayList;
import java.util.List;

import entidades.Arquero;
import entidades.Dragon;
import entidades.Enemigo;
import entidades.Entidad;
import entidades.Guerrero;
import entidades.Mago;
import entidades.Orco;
import entidades.Personaje;
import objetos.Arma;
import objetos.CapacidadExcedidaException;
import objetos.Pocion;
import objetos.TipoArma;

/** Demostración del juego por consola. */
public class Main {

    public static void main(String[] args) {

        titulo("1. Creación de personajes e inventarios");

        Guerrero thoren = new Guerrero("Thoren", 120, 5, 25, 15);
        Mago ilsa = new Mago("Ilsa", 60, 4, 10, 12, 50);
        Arquero kael = new Arquero("Kael", 80, 4, 15, 14, 12);

        Arma espada = new Arma("Espada de hierro", 10, 8, TipoArma.ESPADA);
        Arma arco = new Arma("Arco largo", 6, 6, TipoArma.ARCO);
        Pocion pocionMayor = new Pocion("Poción mayor", 2, 40);
        Pocion pocionMenor = new Pocion("Poción menor", 2, 20);

        thoren.recoger(espada);
        thoren.recoger(pocionMayor);
        thoren.usarObjeto(espada);

        kael.recoger(arco);
        kael.usarObjeto(arco);

        ilsa.recoger(pocionMenor);

        for (Personaje p : List.of(thoren, ilsa, kael)) {
            System.out.println(p
                    + " | lleva " + p.getObjetos()
                    + " | peso " + p.getPesoCargado());
        }

        System.out.println("\nIntentando que Ilsa cargue un hacha muy pesada...");

        try {
            ilsa.recoger(new Arma("Hacha de batalla", 12, 10, TipoArma.ESPADA));
        } catch (CapacidadExcedidaException e) {
            System.out.println("  Excepción capturada: " + e.getMessage());
        }


        titulo("2. Equipo y mazmorra");

        Equipo equipo = new Equipo("Guardianes de Ébano");
        equipo.agregar(thoren);
        equipo.agregar(ilsa);
        equipo.agregar(kael);

        System.out.println("Equipo " + equipo.getNombre()
                + ": " + nombres(equipo.getMiembros()));

        System.out.println("Intentando agregar un cuarto personaje...");

        try {
            equipo.agregar(new Guerrero("Bruma", 100, 3, 20, 12));
        } catch (EquipoLlenoException e) {
            System.out.println("  Excepción capturada: " + e.getMessage());
        }

        List<Enemigo> enemigos = new ArrayList<>();
        enemigos.add(new Orco("Orco Gruñón", 70, 3));
        enemigos.add(new Orco("Orco Rabioso", 60, 2));
        enemigos.add(new Dragon("Vharax el Dragón", 220, 6));

        Mazmorra mazmorra = new Mazmorra("Cripta de Ébano", equipo, enemigos);

        System.out.println("Mazmorra \"" + mazmorra.getNombre()
                + "\" creada con " + nombres(enemigos));


        titulo("3. Combate");

        List<Personaje> participantes = List.of(thoren, ilsa, kael);
        boolean pocionUsada = false;
        int mostrados = 0;

        while (!mazmorra.estaTerminada()) {

            System.out.println("\n-- Ronda " + (mazmorra.getRondaActual() + 1)
                    + " | oleada: " + nombres(mazmorra.getOleadaActual()) + " --");

            List<Personaje> vivosAntes = vivos(participantes);

            mazmorra.ejecutarRonda();

            List<RegistroCombate> historial = mazmorra.getHistorial();

            for (; mostrados < historial.size(); mostrados++) {
                System.out.println("  " + historial.get(mostrados));
            }

            for (Personaje p : vivosAntes) {
                if (!p.estaVivo()) {
                    System.out.println("  *** Eliminación: " + p.getNombre()
                            + " llegó a 0 de vida."
                            + " ¿Tiene inventario? " + p.tieneInventario());

                    System.out.println("  *** Objetos en el suelo: "
                            + mazmorra.mostrarObjetosSuelo());
                }
            }

            boolean thorenHerido = thoren.estaVivo()
                    && thoren.getVidaActual() < thoren.getVidaMaxima() / 2;

            if (!pocionUsada && !mazmorra.estaTerminada() && thorenHerido) {
                int vidaAntes = thoren.getVidaActual();

                thoren.usarObjeto(pocionMayor);
                pocionUsada = true;

                System.out.println("  >> Thoren bebe la " + pocionMayor.getNombre()
                        + ": vida " + vidaAntes + " -> " + thoren.getVidaActual()
                        + ". ¿Sigue en su inventario? "
                        + thoren.getObjetos().contains(pocionMayor));
            }

            System.out.println("  Estado: " + participantes);
        }


        titulo("4. Fin de la mazmorra");

        if (mazmorra.equipoGano()) {
            System.out.println("¡El equipo venció al jefe!");
        } else {
            System.out.println("El equipo fue derrotado.");
        }

        System.out.println("¿Equipo disuelto? " + equipo.estaDisuelto()
                + " | miembros: " + equipo.getMiembros().size());

        for (Personaje p : participantes) {
            String nombreEquipo = p.getEquipo() == null
                    ? "ninguno"
                    : p.getEquipo().getNombre();

            System.out.println("  " + p
                    + " | equipo: " + nombreEquipo
                    + " | ¿tiene inventario? " + p.tieneInventario());
        }

        System.out.println("Objetos en el suelo: " + mazmorra.mostrarObjetosSuelo());

        Equipo nuevo = new Equipo("Sobrevivientes");

        for (Personaje p : participantes) {
            if (p.estaVivo()) {
                nuevo.agregar(p);
            }
        }

        System.out.println("Los sobrevivientes siguen existiendo y forman el equipo "
                + nuevo.getNombre() + ": " + nombres(nuevo.getMiembros()));


        titulo("5. Historial completo de combates");

        for (RegistroCombate registro : mazmorra.getHistorial()) {
            System.out.println("  " + registro);
        }

        System.out.println("Total de ataques registrados: "
                + mazmorra.getHistorial().size());
    }

    private static void titulo(String texto) {
        System.out.println("\n===== " + texto + " =====");
    }

    private static List<Personaje> vivos(List<Personaje> personajes) {
        List<Personaje> vivos = new ArrayList<>();

        for (Personaje p : personajes) {
            if (p.estaVivo()) {
                vivos.add(p);
            }
        }

        return vivos;
    }

    private static String nombres(List<? extends Entidad> entidades) {
        List<String> nombres = new ArrayList<>();

        for (Entidad e : entidades) {
            nombres.add(e.getNombre());
        }

        return String.join(", ", nombres);
    }
}
