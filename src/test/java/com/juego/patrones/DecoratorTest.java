package com.juego.patrones;

import com.juego.model.Ninja;
import com.juego.model.Personaje;
import com.juego.model.Samurai;
import com.juego.patrones.decorator.ArmaduraDecorator;
import com.juego.patrones.decorator.FuriaDecorator;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para los decorators ArmaduraDecorator y FuriaDecorator.
 * Usa Mockito para aislar el comportamiento del decorator del personaje decorado.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas de Decorators")
class DecoratorTest {

    // ----------------------------------------------------------------
    // ArmaduraDecorator
    // ----------------------------------------------------------------

    @Test
    @DisplayName("ArmaduraDecorator reduce el dano recibido en 20%")
    void testArmaduraReduceDano() {
        Ninja ninja = new Ninja("Ryu");
        ArmaduraDecorator armadura = new ArmaduraDecorator(ninja);

        armadura.recibirDano(100);

        // 100 * 0.8 = 80 de dano efectivo; ninja tiene 80 HP -> queda en 0
        assertEquals(0, armadura.getPuntosDeVida());
    }

    @Test
    @DisplayName("ArmaduraDecorator: dano 50 -> dano efectivo 40")
    void testArmaduraReduceDanoParcial() {
        Ninja ninja = new Ninja("Ryu");  // 80 HP
        ArmaduraDecorator armadura = new ArmaduraDecorator(ninja);

        armadura.recibirDano(50);  // 50 * 0.8 = 40

        assertEquals(40, armadura.getPuntosDeVida());
    }

    @Test
    @DisplayName("ArmaduraDecorator delega estaVivo al personaje decorado")
    void testArmaduraDelegaEstaVivo() {
        Ninja ninja = new Ninja("Ryu");
        ArmaduraDecorator armadura = new ArmaduraDecorator(ninja);
        assertTrue(armadura.estaVivo());
    }

    @Test
    @DisplayName("ArmaduraDecorator delega atacar al personaje decorado (via Mockito)")
    void testArmaduraDelegaAtacar() {
        Ninja ninja = spy(new Ninja("Ryu"));
        Samurai objetivo = new Samurai("Ken");

        ArmaduraDecorator armadura = new ArmaduraDecorator(ninja);
        armadura.atacar(objetivo);

        // Verificar que el ataque fue delegado al ninja subyacente
        verify(ninja, times(1)).atacar(objetivo);
    }

    @Test
    @DisplayName("ArmaduraDecorator conserva el nombre del personaje decorado")
    void testArmaduraConservaNombre() {
        Ninja ninja = new Ninja("Ryu");
        ArmaduraDecorator armadura = new ArmaduraDecorator(ninja);
        assertEquals("Ryu", armadura.getNombre());
    }

    @Test
    @DisplayName("ArmaduraDecorator conserva el tipo del personaje decorado")
    void testArmaduraConservaTipo() {
        Ninja ninja = new Ninja("Ryu");
        ArmaduraDecorator armadura = new ArmaduraDecorator(ninja);
        assertEquals("Ninja", armadura.getTipo());
    }

    // ----------------------------------------------------------------
    // FuriaDecorator
    // ----------------------------------------------------------------

    @RepeatedTest(20)
    @DisplayName("FuriaDecorator causa dano mayor al rango base del personaje (20% mas)")
    void testFuriaAumentaDano() {
        Ninja ninja = new Ninja("Ryu");
        FuriaDecorator furia = new FuriaDecorator(ninja);

        Samurai objetivo = new Samurai("Ken");  // 120 HP
        int hpAntes = objetivo.getPuntosDeVida();
        furia.atacar(objetivo);
        int dano = hpAntes - objetivo.getPuntosDeVida();

        // Rango base ninja: 15-35, con furia: (15*1.2)=18 a (35*1.2)=42
        assertTrue(dano >= 18 && dano <= 42,
                "Dano con furia fuera del rango esperado: " + dano);
    }

    @Test
    @DisplayName("FuriaDecorator delega recibirDano al personaje decorado (via Mockito)")
    void testFuriaDelegaRecibirDano() {
        Ninja ninja = spy(new Ninja("Ryu"));
        FuriaDecorator furia = new FuriaDecorator(ninja);

        furia.recibirDano(30);

        verify(ninja, times(1)).recibirDano(30);
    }

    @Test
    @DisplayName("FuriaDecorator conserva el nombre del personaje decorado")
    void testFuriaConservaNombre() {
        Ninja ninja = new Ninja("Ryu");
        FuriaDecorator furia = new FuriaDecorator(ninja);
        assertEquals("Ryu", furia.getNombre());
    }

    @Test
    @DisplayName("FuriaDecorator conserva el tipo del personaje decorado")
    void testFuriaConservaTipo() {
        Ninja ninja = new Ninja("Ryu");
        FuriaDecorator furia = new FuriaDecorator(ninja);
        assertEquals("Ninja", furia.getTipo());
    }

    // ----------------------------------------------------------------
    // Combinacion de decorators (stacking)
    // ----------------------------------------------------------------

    @Test
    @DisplayName("Se pueden apilar ambos decorators sobre un mismo personaje")
    void testDecoratorApilados() {
        Ninja ninja = new Ninja("Ryu");
        Personaje conArmadura = new ArmaduraDecorator(ninja);
        Personaje conArmaduraYFuria = new FuriaDecorator(conArmadura);

        // Tipo y nombre se conservan a traves de la cadena
        assertEquals("Ninja", conArmaduraYFuria.getTipo());
        assertEquals("Ryu", conArmaduraYFuria.getNombre());
        assertTrue(conArmaduraYFuria.estaVivo());
    }

    @Test
    @DisplayName("Armadura apilada sobre Furia reduce correctamente el dano recibido")
    void testArmaduraApilada() {
        Ninja ninja = new Ninja("Ryu");  // 80 HP
        Personaje conFuria = new FuriaDecorator(ninja);
        ArmaduraDecorator conArmadura = new ArmaduraDecorator(conFuria);

        conArmadura.recibirDano(50);  // 50 * 0.8 = 40

        assertEquals(40, conArmadura.getPuntosDeVida());
    }
}
