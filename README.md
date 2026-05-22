# JuegoLucha - Patrones de Diseño

![Java CI](https://github.com/TU_USUARIO/juego-lucha-patrones/actions/workflows/ci.yml/badge.svg)
![JaCoCo Coverage](https://img.shields.io/badge/coverage-%3E80%25-brightgreen)
![Java](https://img.shields.io/badge/Java-17-blue)
![Maven](https://img.shields.io/badge/Maven-3.8%2B-orange)

Juego de lucha por turnos en Java con patrones de diseño **Factory Method** y **Decorator**, pruebas unitarias con **JUnit 5 + Mockito** y cobertura con **JaCoCo**.

---

## Descripcion

Dos jugadores eligen un personaje y una habilidad especial. Luego se enfrentan en una batalla por turnos hasta que uno quede sin puntos de vida.

---

## Patrones de Diseño Implementados

### Factory Method (Creacional)
Permite crear distintos tipos de personajes (Ninja, Samurai, Invocador) sin instanciarlos directamente. Cada fabrica concreta decide que objeto crear.

### Decorator (Estructural)
Agrega habilidades especiales a un personaje en tiempo de ejecucion sin modificar su clase base:
- **Armadura:** reduce el dano recibido en un 20%
- **Furia:** aumenta el dano causado en un 20%

---

## Personajes

| Personaje  | HP  | Dano minimo | Dano maximo |
|------------|-----|-------------|-------------|
| Ninja      | 80  | 15          | 35          |
| Samurai    | 120 | 10          | 25          |
| Invocador  | 70  | 20          | 40          |

---

## Estructura del Proyecto

```
juego-lucha-patrones/
├── .github/
│   └── workflows/
│       └── ci.yml
├── src/
│   ├── main/java/com/juego/
│   │   ├── model/
│   │   │   ├── Personaje.java
│   │   │   ├── Ninja.java
│   │   │   ├── Samurai.java
│   │   │   └── Invocador.java
│   │   ├── patrones/
│   │   │   ├── factory/
│   │   │   │   ├── PersonajeFactory.java
│   │   │   │   ├── NinjaFactory.java
│   │   │   │   ├── SamuraiFactory.java
│   │   │   │   └── InvocadorFactory.java
│   │   │   └── decorator/
│   │   │       ├── PersonajeDecorator.java
│   │   │       ├── ArmaduraDecorator.java
│   │   │       └── FuriaDecorator.java
│   │   └── juego/
│   │       └── JuegoLucha.java
│   └── test/java/com/juego/
│       ├── model/
│       │   └── PersonajeTest.java
│       ├── patrones/
│       │   ├── FactoryTest.java
│       │   └── DecoratorTest.java
│       └── juego/
│           └── JuegoLuchaTest.java
├── pom.xml
└── README.md
```

---

## Como ejecutar

### Prerequisitos
- Java 17+
- Maven 3.8+

### Compilar y ejecutar
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.juego.juego.JuegoLucha"
```

### Ejecutar pruebas
```bash
# Todas las pruebas
mvn test

# Una clase especifica
mvn test -Dtest=PersonajeTest

# Con reporte de cobertura
mvn test jacoco:report
```

El reporte de cobertura queda en `target/site/jacoco/index.html`.

---

## Pruebas Unitarias

| Clase de prueba    | Que prueba                                          |
|--------------------|-----------------------------------------------------|
| `PersonajeTest`    | Creacion, HP, dano, rangos, casos borde             |
| `FactoryTest`      | Instancias correctas por cada fabrica               |
| `DecoratorTest`    | Reduccion/aumento de dano, delegacion con Mockito   |
| `JuegoLuchaTest`   | Flujo de batalla, fabricas, decorators, integracion |

Cobertura objetivo: **>= 80%** verificada con JaCoCo.

---

## Diagrama de Clases

```mermaid
classDiagram
    direction TB

    class Personaje {
        <<abstract>>
        -String nombre
        -int puntosDeVida
        #int minDano
        #int maxDano
        +Personaje(nombre, hp, min, max)
        +atacar(oponente) void
        +recibirDano(dano) void
        #calcularDano() int
        +estaVivo() boolean
        +getNombre() String
        +getPuntosDeVida() int
        +getMinDano() int
        +getMaxDano() int
        +getTipo() String
    }

    class Ninja {
        +Ninja(nombre)
        +atacar(oponente) void
    }

    class Samurai {
        +Samurai(nombre)
        +atacar(oponente) void
    }

    class Invocador {
        +Invocador(nombre)
        +atacar(oponente) void
    }

    class PersonajeDecorator {
        <<abstract>>
        #Personaje personajeDecorado
        +PersonajeDecorator(personaje)
        +atacar(oponente) void
        +recibirDano(dano) void
        +estaVivo() boolean
        +getPuntosDeVida() int
        +getTipo() String
    }

    class ArmaduraDecorator {
        +ArmaduraDecorator(personaje)
        +recibirDano(dano) void
    }

    class FuriaDecorator {
        +FuriaDecorator(personaje)
        +atacar(oponente) void
    }

    class PersonajeFactory {
        <<abstract>>
        +crearPersonaje(nombre) Personaje
    }

    class NinjaFactory {
        +crearPersonaje(nombre) Personaje
    }

    class SamuraiFactory {
        +crearPersonaje(nombre) Personaje
    }

    class InvocadorFactory {
        +crearPersonaje(nombre) Personaje
    }

    class JuegoLucha {
        -Personaje jugador1
        -Personaje jugador2
        +JuegoLucha(j1, j2)
        +iniciarPelea() void
        -turno(atacante, defensor) void
        +obtenerFabrica(tipo) PersonajeFactory
        +aplicarDecorator(personaje, hab) Personaje
    }

    Personaje <|-- Ninja
    Personaje <|-- Samurai
    Personaje <|-- Invocador
    Personaje <|-- PersonajeDecorator

    PersonajeDecorator <|-- ArmaduraDecorator
    PersonajeDecorator <|-- FuriaDecorator
    PersonajeDecorator o-- Personaje : envuelve

    PersonajeFactory <|-- NinjaFactory
    PersonajeFactory <|-- SamuraiFactory
    PersonajeFactory <|-- InvocadorFactory

    PersonajeFactory ..> Personaje : crea
    JuegoLucha --> Personaje : gestiona
    JuegoLucha --> PersonajeFactory : usa
```

---

## Integracion Continua (GitHub Actions)

El pipeline se activa en cada `push` a `main`/`develop` y en pull requests.

Pasos del pipeline:
1. Checkout del codigo
2. Setup de JDK 17
3. Compilacion con Maven
4. Ejecucion de pruebas
5. Generacion de reporte JaCoCo
6. Publicacion de artefactos (reporte de cobertura + resultados de pruebas)

---

## Autores

Desarrollado como actividad academica — Ingenieria de Software II.

- Cristhian Garces
- Jhojan Carabali
- Juan Pablo Vasquez
