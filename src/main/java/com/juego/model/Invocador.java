package com.juego.model;

/**
 * Invocador: fragil pero muy poderoso.
 * HP: 70 | Dano: 20-40
 */
public class Invocador extends Personaje {

    public Invocador(String nombre) {
        super(nombre, 70, 20, 40);
    }

    @Override
    public void atacar(Personaje oponente) {
        int dano = calcularDano();
        oponente.recibirDano(dano);
        System.out.println("[Invocador] " + getNombre() + " lanza un hechizo devastador sobre "
                + oponente.getNombre() + " causando " + dano + " puntos de dano.");
    }
}
