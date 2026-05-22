package com.juego.model;

/**
 * Samurai: resistente y equilibrado.
 * HP: 120 | Dano: 10-25
 */
public class Samurai extends Personaje {

    public Samurai(String nombre) {
        super(nombre, 120, 10, 25);
    }

    @Override
    public void atacar(Personaje oponente) {
        int dano = calcularDano();
        oponente.recibirDano(dano);
        System.out.println("[Samurai] " + getNombre() + " ejecuta un corte de katana sobre "
                + oponente.getNombre() + " causando " + dano + " puntos de dano.");
    }
}
