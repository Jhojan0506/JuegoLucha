package com.juego.juego;

import com.juego.model.*;
import com.juego.patrones.decorator.ArmaduraDecorator;
import com.juego.patrones.decorator.FuriaDecorator;
import com.juego.patrones.factory.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para JuegoLucha.
 * Usa Mockito para controlar el comportamiento de los personajes
 * y verificar el flujo correcto de la batalla.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas de JuegoLucha")
class JuegoLuchaTest {

    // ----------------------------------------------------------------
    // obtenerFabrica
    // ----------------------------------------------------------------

    @Test
    @DisplayName("obtenerFabrica(1) retorna NinjaFactory")
    void testObtenerFabricaNinja() {
        PersonajeFactory fabrica = JuegoLucha.obtenerFabrica(1);
        assertInstanceOf(NinjaFactory.class, fabrica);
    }

    @Test
    @DisplayName("obtenerFabrica(2) retorna SamuraiFactory")
    void testObtenerFabricaSamurai() {
        PersonajeFactory fabrica = JuegoLucha.obtenerFabrica(2);
        assertInstanceOf(SamuraiFactory.class, fabrica);
    }

    @Test
    @DisplayName("obtenerFabrica(3) retorna InvocadorFactory")
    void testObtenerFabricaInvocador() {
        PersonajeFactory fabrica = JuegoLucha.obtenerFabrica(3);
        assertInstanceOf(InvocadorFactory.class, fabrica);
    }

    @Test
    @DisplayName("obtenerFabrica con tipo invalido retorna NinjaFactory por defecto")
    void testObtenerFabricaInvalida() {
        PersonajeFactory fabrica = JuegoLucha.obtenerFabrica(99);
        assertInstanceOf(NinjaFactory.class, fabrica);
    }

    // ----------------------------------------------------------------
    // aplicarDecorator
    // ----------------------------------------------------------------

    @Test
    @DisplayName("aplicarDecorator(1) envuelve el personaje con ArmaduraDecorator")
    void testAplicarDecoratorArmadura() {
        Personaje ninja = new Ninja("Ryu");
        Personaje resultado = JuegoLucha.aplicarDecorator(ninja, 1);
        assertInstanceOf(ArmaduraDecorator.class, resultado);
    }

    @Test
    @DisplayName("aplicarDecorator(2) envuelve el personaje con FuriaDecorator")
    void testAplicarDecoratorFuria() {
        Personaje ninja = new Ninja("Ryu");
        Personaje resultado = JuegoLucha.aplicarDecorator(ninja, 2);
        assertInstanceOf(FuriaDecorator.class, resultado);
    }

    @Test
    @DisplayName("aplicarDecorator(3) retorna el personaje sin modificar")
    void testAplicarDecoratorNinguno() {
        Personaje ninja = new Ninja("Ryu");
        Personaje resultado = JuegoLucha.aplicarDecorator(ninja, 3);
        assertSame(ninja, resultado);
    }

    // ----------------------------------------------------------------
    // iniciarPelea — con Mockito para controlar el flujo
    // ----------------------------------------------------------------

    @Test
    @DisplayName("La pelea termina cuando un jugador muere")
    void testPeleaTerminaCuandoUnJugadorMuere() {
        // Mockito: controlamos el comportamiento de los personajes
        Personaje j1 = mock(Personaje.class);
        Personaje j2 = mock(Personaje.class);

        // j1 siempre vivo, j2 muere despues del primer ataque de j1
        when(j1.estaVivo()).thenReturn(true);
        when(j1.getNombre()).thenReturn("Jugador1");
        when(j1.getPuntosDeVida()).thenReturn(100);
        when(j1.getTipo()).thenReturn("Ninja");

        // j2 esta vivo al inicio de la ronda, pero muere tras el ataque
        when(j2.estaVivo())
                .thenReturn(true)   // condicion del while (comienza ronda)
                .thenReturn(false); // condicion "if j2.estaVivo()" -> no contraataca
        when(j2.getNombre()).thenReturn("Jugador2");
        when(j2.getPuntosDeVida()).thenReturn(0);
        when(j2.getTipo()).thenReturn("Samurai");

        JuegoLucha juego = new JuegoLucha(j1, j2);

        // No debe lanzar excepcion y debe terminar
        assertDoesNotThrow(() -> juego.iniciarPelea());

        // j1 debio atacar a j2
        verify(j1, atLeastOnce()).atacar(j2);
    }

    @Test
    @DisplayName("La pelea termina en la primera ronda si j1 muere al contraatacar j2")
    void testPeleaTerminaConJ1Muerto() {
        Personaje j1 = mock(Personaje.class);
        Personaje j2 = mock(Personaje.class);

        // j1 muere despues de ser atacado por j2
        when(j1.estaVivo())
                .thenReturn(true)   // condicion while (primera ronda inicia)
                .thenReturn(false); // condicion while (segunda iteracion no empieza)
        when(j1.getNombre()).thenReturn("Jugador1");
        when(j1.getPuntosDeVida()).thenReturn(0);
        when(j1.getTipo()).thenReturn("Ninja");

        when(j2.estaVivo()).thenReturn(true);
        when(j2.getNombre()).thenReturn("Jugador2");
        when(j2.getPuntosDeVida()).thenReturn(100);
        when(j2.getTipo()).thenReturn("Samurai");

        JuegoLucha juego = new JuegoLucha(j1, j2);
        assertDoesNotThrow(() -> juego.iniciarPelea());

        verify(j2, atLeastOnce()).atacar(j1);
    }

    // ----------------------------------------------------------------
    // Integracion basica: pelea real con personajes reales
    // ----------------------------------------------------------------

    @Test
    @DisplayName("Pelea real: uno de los dos personajes gana")
    void testPeleaRealTerminaConUnGanador() {
        Personaje j1 = new Ninja("Ryu");
        Personaje j2 = new Samurai("Ken");

        JuegoLucha juego = new JuegoLucha(j1, j2);
        juego.iniciarPelea();

        // Exactamente uno debe estar vivo al terminar
        assertTrue(j1.estaVivo() ^ j2.estaVivo(),
                "Solo un jugador debe sobrevivir");
    }
}
