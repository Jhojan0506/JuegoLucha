package com.juego.patrones.factory;

import com.juego.model.Personaje;
import com.juego.model.Samurai;

/**
 * Fabrica concreta para crear Samurais.
 */
public class SamuraiFactory extends PersonajeFactory {
    @Override
    public Personaje crearPersonaje(String nombre) {
        return new Samurai(nombre);
    }
}
