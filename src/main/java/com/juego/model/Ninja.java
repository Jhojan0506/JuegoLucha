package com.juego.model;

/**
 * Ninja: rapido y agresivo, pero fragil.
 * HP: 80 | Dano: 15-35
 */
public class Ninja extends Personaje {

    public Ninja(String nombre) {
        super(nombre, 80, 15, 35);
    }

    @Override
    public void atacar(Personaje oponente) {
        int dano = calcularDano();
        oponente.recibirDano(dano);
        System.out.println("[Ninja] " + getNombre() + " lanza un ataque furtivo sobre "
                + oponente.getNombre() + " causando " + dano + " puntos de dano.");
    }
}
