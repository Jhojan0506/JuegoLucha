package com.juego.patrones;

import com.juego.model.*;
import com.juego.patrones.factory.*;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para las fabricas concretas (Factory Method Pattern).
 */
@DisplayName("Pruebas de Factory Method")
class FactoryTest {

    @Test
    @DisplayName("NinjaFactory crea una instancia de Ninja con el nombre correcto")
    void testNinjaFactoryCreaInstanciaCorrecta() {
        PersonajeFactory factory = new NinjaFactory();
        Personaje personaje = factory.crearPersonaje("Naruto");

        assertInstanceOf(Ninja.class, personaje);
        assertEquals("Naruto", personaje.getNombre());
        assertEquals(80, personaje.getPuntosDeVida());
    }

    @Test
    @DisplayName("SamuraiFactory crea una instancia de Samurai con el nombre correcto")
    void testSamuraiFactoryCreaInstanciaCorrecta() {
        PersonajeFactory factory = new SamuraiFactory();
        Personaje personaje = factory.crearPersonaje("Kenshin");

        assertInstanceOf(Samurai.class, personaje);
        assertEquals("Kenshin", personaje.getNombre());
        assertEquals(120, personaje.getPuntosDeVida());
    }

    @Test
    @DisplayName("InvocadorFactory crea una instancia de Invocador con el nombre correcto")
    void testInvocadorFactoryCreaInstanciaCorrecta() {
        PersonajeFactory factory = new InvocadorFactory();
        Personaje personaje = factory.crearPersonaje("Merlin");

        assertInstanceOf(Invocador.class, personaje);
        assertEquals("Merlin", personaje.getNombre());
        assertEquals(70, personaje.getPuntosDeVida());
    }

    @Test
    @DisplayName("Las fabricas crean personajes independientes (no la misma instancia)")
    void testFactoriaCreaInstanciasIndependientes() {
        PersonajeFactory factory = new NinjaFactory();
        Personaje p1 = factory.crearPersonaje("A");
        Personaje p2 = factory.crearPersonaje("B");

        assertNotSame(p1, p2);
        assertEquals("A", p1.getNombre());
        assertEquals("B", p2.getNombre());
    }

    @Test
    @DisplayName("NinjaFactory: getTipo del personaje creado es 'Ninja'")
    void testNinjaGetTipo() {
        Personaje ninja = new NinjaFactory().crearPersonaje("X");
        assertEquals("Ninja", ninja.getTipo());
    }

    @Test
    @DisplayName("SamuraiFactory: getTipo del personaje creado es 'Samurai'")
    void testSamuraiGetTipo() {
        Personaje samurai = new SamuraiFactory().crearPersonaje("X");
        assertEquals("Samurai", samurai.getTipo());
    }

    @Test
    @DisplayName("InvocadorFactory: getTipo del personaje creado es 'Invocador'")
    void testInvocadorGetTipo() {
        Personaje invocador = new InvocadorFactory().crearPersonaje("X");
        assertEquals("Invocador", invocador.getTipo());
    }
}
