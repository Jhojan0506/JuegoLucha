package com.juego.patrones.factory;

import com.juego.model.Personaje;

/**
 * Fabrica abstracta — Factory Method Pattern.
 * Define la interfaz para crear personajes sin exponer la logica de instanciacion.
 */
public abstract class PersonajeFactory {
    public abstract Personaje crearPersonaje(String nombre);
}
