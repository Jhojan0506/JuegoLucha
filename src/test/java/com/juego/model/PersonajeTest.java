package com.juego.model;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase base Personaje y sus subclases.
 */
@DisplayName("Pruebas de Personaje")
class PersonajeTest {

    private Ninja ninja;
    private Samurai samurai;
    private Invocador invocador;

    @BeforeEach
    void setUp() {
        ninja     = new Ninja("Ryu");
        samurai   = new Samurai("Kenshin");
        invocador = new Invocador("Merlin");
    }

    // ----------------------------------------------------------------
    // Creacion de personajes
    // ----------------------------------------------------------------

    @Test
    @DisplayName("Ninja se crea con 80 HP y rango de dano 15-35")
    void testCreacionNinja() {
        assertEquals("Ryu", ninja.getNombre());
        assertEquals(80, ninja.getPuntosDeVida());
        assertEquals(15, ninja.getMinDano());
        assertEquals(35, ninja.getMaxDano());
        assertTrue(ninja.estaVivo());
    }

    @Test
    @DisplayName("Samurai se crea con 120 HP y rango de dano 10-25")
    void testCreacionSamurai() {
        assertEquals("Kenshin", samurai.getNombre());
        assertEquals(120, samurai.getPuntosDeVida());
        assertEquals(10, samurai.getMinDano());
        assertEquals(25, samurai.getMaxDano());
        assertTrue(samurai.estaVivo());
    }

    @Test
    @DisplayName("Invocador se crea con 70 HP y rango de dano 20-40")
    void testCreacionInvocador() {
        assertEquals("Merlin", invocador.getNombre());
        assertEquals(70, invocador.getPuntosDeVida());
        assertEquals(20, invocador.getMinDano());
        assertEquals(40, invocador.getMaxDano());
        assertTrue(invocador.estaVivo());
    }

    // ----------------------------------------------------------------
    // recibirDano
    // ----------------------------------------------------------------

    @Test
    @DisplayName("HP se reduce correctamente al recibir dano")
    void testRecibirDano() {
        ninja.recibirDano(30);
        assertEquals(50, ninja.getPuntosDeVida());
    }

    @Test
    @DisplayName("HP no puede ser negativo")
    void testHpNoNegativo() {
        ninja.recibirDano(999);
        assertEquals(0, ninja.getPuntosDeVida());
        assertFalse(ninja.estaVivo());
    }

    @Test
    @DisplayName("Dano negativo es ignorado")
    void testDanoNegativoIgnorado() {
        int hpAntes = ninja.getPuntosDeVida();
        ninja.recibirDano(-10);
        assertEquals(hpAntes, ninja.getPuntosDeVida());
    }

    @Test
    @DisplayName("Recibir dano exactamente igual al HP deja en 0")
    void testDanoExactoAlHp() {
        ninja.recibirDano(80);
        assertEquals(0, ninja.getPuntosDeVida());
        assertFalse(ninja.estaVivo());
    }

    // ----------------------------------------------------------------
    // estaVivo
    // ----------------------------------------------------------------

    @Test
    @DisplayName("estaVivo retorna true cuando HP > 0")
    void testEstaVivoConHp() {
        assertTrue(ninja.estaVivo());
    }

    @Test
    @DisplayName("estaVivo retorna false cuando HP = 0")
    void testEstaVivoConHpCero() {
        ninja.recibirDano(80);
        assertFalse(ninja.estaVivo());
    }

    // ----------------------------------------------------------------
    // atacar — validacion del rango de dano
    // ----------------------------------------------------------------

    @RepeatedTest(20)
    @DisplayName("Ninja causa dano entre 15 y 35 en cada ataque")
    void testRangoDanoNinja() {
        Samurai objetivo = new Samurai("Objetivo");
        int hpAntes = objetivo.getPuntosDeVida();
        ninja.atacar(objetivo);
        int dano = hpAntes - objetivo.getPuntosDeVida();
        assertTrue(dano >= 15 && dano <= 35,
                "Dano del Ninja fuera de rango: " + dano);
    }

    @RepeatedTest(20)
    @DisplayName("Samurai causa dano entre 10 y 25 en cada ataque")
    void testRangoDanoSamurai() {
        Ninja objetivo = new Ninja("Objetivo");
        int hpAntes = objetivo.getPuntosDeVida();
        samurai.atacar(objetivo);
        int dano = hpAntes - objetivo.getPuntosDeVida();
        assertTrue(dano >= 10 && dano <= 25,
                "Dano del Samurai fuera de rango: " + dano);
    }

    @RepeatedTest(20)
    @DisplayName("Invocador causa dano entre 20 y 40 en cada ataque")
    void testRangoDanoInvocador() {
        Samurai objetivo = new Samurai("Objetivo");
        int hpAntes = objetivo.getPuntosDeVida();
        invocador.atacar(objetivo);
        int dano = hpAntes - objetivo.getPuntosDeVida();
        assertTrue(dano >= 20 && dano <= 40,
                "Dano del Invocador fuera de rango: " + dano);
    }

    // ----------------------------------------------------------------
    // getTipo
    // ----------------------------------------------------------------

    @Test
    @DisplayName("getTipo retorna el nombre de la subclase correcta")
    void testGetTipo() {
        assertEquals("Ninja",     ninja.getTipo());
        assertEquals("Samurai",   samurai.getTipo());
        assertEquals("Invocador", invocador.getTipo());
    }

    // ----------------------------------------------------------------
    // Caso borde: multiples golpes hasta morir
    // ----------------------------------------------------------------

    @Test
    @DisplayName("El personaje muere despues de recibir suficiente dano acumulado")
    void testMuerteAcumulada() {
        ninja.recibirDano(40);
        ninja.recibirDano(40);
        assertFalse(ninja.estaVivo());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 79})
    @DisplayName("Personaje sigue vivo con dano menor a su HP maximo")
    void testSigueVivoConDanoParcial(int dano) {
        ninja.recibirDano(dano);
        assertTrue(ninja.estaVivo());
    }
}
