package com.juego.patrones.factory;

import com.juego.model.Personaje;
import com.juego.model.Invocador;

/**
 * Fabrica concreta para crear Invocadores.
 */
public class InvocadorFactory extends PersonajeFactory {
    @Override
    public Personaje crearPersonaje(String nombre) {
        return new Invocador(nombre);
    }
}
