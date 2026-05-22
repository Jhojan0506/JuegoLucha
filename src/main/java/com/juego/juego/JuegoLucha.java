package com.juego.juego;

import com.juego.model.Personaje;
import com.juego.patrones.decorator.ArmaduraDecorator;
import com.juego.patrones.decorator.FuriaDecorator;
import com.juego.patrones.factory.InvocadorFactory;
import com.juego.patrones.factory.NinjaFactory;
import com.juego.patrones.factory.PersonajeFactory;
import com.juego.patrones.factory.SamuraiFactory;

import java.util.Scanner;

/**
 * Clase principal del juego de lucha.
 * Gestiona el flujo del juego: seleccion de personajes, aplicacion de habilidades
 * y ejecucion de la batalla por turnos.
 */
public class JuegoLucha {

    private Personaje jugador1;
    private Personaje jugador2;

    public JuegoLucha(Personaje jugador1, Personaje jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
    }

    /**
     * Inicia y ejecuta la pelea completa por turnos.
     */
    public void iniciarPelea() {
        System.out.println("\n======================================");
        System.out.println("         COMIENZA LA BATALLA          ");
        System.out.println("  " + jugador1.getNombre()
                + " [" + jugador1.getTipo() + "]"
                + "  vs  " + jugador2.getNombre()
                + " [" + jugador2.getTipo() + "]");
        System.out.println("======================================\n");

        int ronda = 1;
        while (jugador1.estaVivo() && jugador2.estaVivo()) {
            System.out.println("--- Ronda " + ronda + " ---");
            turno(jugador1, jugador2);
            if (jugador2.estaVivo()) {
                turno(jugador2, jugador1);
            }
            ronda++;
            System.out.println();
        }

        System.out.println("======================================");
        if (jugador1.estaVivo()) {
            System.out.println("  !" + jugador1.getNombre() + " ha ganado la batalla!");
        } else {
            System.out.println("  !" + jugador2.getNombre() + " ha ganado la batalla!");
        }
        System.out.println("======================================");
    }

    /**
     * Ejecuta el turno de un atacante contra un defensor.
     */
    private void turno(Personaje atacante, Personaje defensor) {
        System.out.println("Turno de " + atacante.getNombre()
                + " (HP: " + atacante.getPuntosDeVida() + ")"
                + " -> " + defensor.getNombre()
                + " (HP: " + defensor.getPuntosDeVida() + ")");
        atacante.atacar(defensor);
        System.out.println(defensor.getNombre() + " queda con "
                + defensor.getPuntosDeVida() + " HP.");
    }

    /**
     * Retorna la fabrica correspondiente al tipo de personaje elegido.
     */
    public static PersonajeFactory obtenerFabrica(int tipo) {
        switch (tipo) {
            case 1: return new NinjaFactory();
            case 2: return new SamuraiFactory();
            case 3: return new InvocadorFactory();
            default:
                System.out.println("Tipo invalido, se asignara Ninja por defecto.");
                return new NinjaFactory();
        }
    }

    /**
     * Aplica el decorator de habilidad al personaje segun la opcion elegida.
     */
    public static Personaje aplicarDecorator(Personaje personaje, int habilidad) {
        switch (habilidad) {
            case 1: return new ArmaduraDecorator(personaje);
            case 2: return new FuriaDecorator(personaje);
            default: return personaje;
        }
    }

    // ----------------------------------------------------------------
    // MAIN
    // ----------------------------------------------------------------
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== JUEGO DE LUCHA ANIME ===");
        System.out.println("Tipos disponibles: 1) Ninja  2) Samurai  3) Invocador");
        System.out.println();

        // Jugador 1
        System.out.print("Nombre del jugador 1: ");
        String nombre1 = scanner.nextLine();
        System.out.print("Tipo del jugador 1 (1/2/3): ");
        int tipo1 = Integer.parseInt(scanner.nextLine());
        System.out.print("Habilidad jugador 1 - 1) Armadura  2) Furia  3) Ninguna: ");
        int habilidad1 = Integer.parseInt(scanner.nextLine());

        // Jugador 2
        System.out.print("Nombre del jugador 2: ");
        String nombre2 = scanner.nextLine();
        System.out.print("Tipo del jugador 2 (1/2/3): ");
        int tipo2 = Integer.parseInt(scanner.nextLine());
        System.out.print("Habilidad jugador 2 - 1) Armadura  2) Furia  3) Ninguna: ");
        int habilidad2 = Integer.parseInt(scanner.nextLine());

        PersonajeFactory fabrica1 = obtenerFabrica(tipo1);
        PersonajeFactory fabrica2 = obtenerFabrica(tipo2);

        Personaje jugador1 = fabrica1.crearPersonaje(nombre1);
        Personaje jugador2 = fabrica2.crearPersonaje(nombre2);

        jugador1 = aplicarDecorator(jugador1, habilidad1);
        jugador2 = aplicarDecorator(jugador2, habilidad2);

        System.out.println();

        JuegoLucha juego = new JuegoLucha(jugador1, jugador2);
        juego.iniciarPelea();

        scanner.close();
    }
}
