package com.juego.model;

import java.util.Random;

/**
 * Clase base abstracta que representa un personaje del juego de lucha.
 * Define el estado y comportamiento comun de todos los personajes.
 */
public abstract class Personaje {

    private String nombre;
    private int puntosDeVida;
    protected int minDano;
    protected int maxDano;
    private Random rand;

    public Personaje(String nombre, int puntosDeVida, int minDano, int maxDano) {
        this.nombre = nombre;
        this.puntosDeVida = puntosDeVida;
        this.minDano = minDano;
        this.maxDano = maxDano;
        this.rand = new Random();
    }

    /**
     * Ataca a un oponente causando dano aleatorio dentro del rango del personaje.
     * Las subclases pueden sobreescribir este metodo para mensajes personalizados.
     */
    public void atacar(Personaje oponente) {
        int dano = calcularDano();
        oponente.recibirDano(dano);
        System.out.println(this.nombre + " ataca a " + oponente.getNombre()
                + " causando " + dano + " puntos de dano.");
    }

    /**
     * Calcula el dano del ataque dentro del rango min-max del personaje.
     */
    protected int calcularDano() {
        return rand.nextInt((maxDano - minDano) + 1) + minDano;
    }

    /**
     * Recibe dano, reduciendo los puntos de vida. No baja de 0.
     */
    public void recibirDano(int dano) {
        if (dano < 0) return;
        this.puntosDeVida -= dano;
        if (this.puntosDeVida < 0) {
            this.puntosDeVida = 0;
        }
    }

    public boolean estaVivo() {
        return this.puntosDeVida > 0;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getPuntosDeVida() {
        return this.puntosDeVida;

    }

    public int getMinDano() {
        return minDano;
    }

    public int getMaxDano() {
        return maxDano;
    }

    /**
     * Retorna el tipo concreto del personaje (sin decorators).
     */
    public String getTipo() {
        return getClass().getSimpleName();
    }
}
