# Batalla naval

Este proyecto es parte del éxamen final de la asignatura Ingeniería de Software, 
dictada en la carrera de Analista en Computación de la UNRC. El objetivo del mismo es 
aplicar los diferentes conocimientos adquiridos a lo largo del cursado, entre  ellos, 
patrones de diseño, principios de diseño, testing BDD, particionado del espacio de
entradas y dobles de prueba.

El proyecto consiste en una implementación simplificada de la batalla naval, donde dos
jugadores se turnan para primero ubicar sus barcos en un tablero compartido, y luego
disparar a posiciones del tablero con el objetivo de derribar la flota enemiga.

El juego cuenta con 4 versiones distintas, cada una varía en cuanto a la configuración
de las flotas y el criterio utilizado para determinar el ganador.

#### Los barcos disponibles son los siguientes:
    
- Lancha
    - Ocupa 1 casillero en el tablero
    - Representación visual: "B" + < jugador >
- Crucero
    - Ocupa 2 casilleros
    - Representación visual: "C" + < jugador >
- Submarino
    - Ocupa 3 casilleros
    - Representación visual: "S" + < jugador >
- Capital
    - Ocupa 4 casilleros
    - Representación visual: "A" + < jugador >

Todos los barcos pueden colocarse de manera vertical u horizontal (la orientación es 
indiferente para las lanchas).

#### Los criterios de finalización disponibles son los siguientes:

- Destruir todos:
    - El jugador que logre destruir todos los barcos pertenecientes a la flota del
    rival gana el juego
- Destruir barco capital:
    - El jugador que logre destruir el barco capital del enemigo gana el juego
- Destruir todos o capital:
    - El jugador que logre destruir el barco capital del rival, o bien, destruir
    todos los barcos del rival que no son capital, gana el juego
- Destruir cruceros:
    - El jugador que logre destruir todos los cruceros del rival gana el juego

#### El juego combina los diferentes elementos definidos anteriormente en cuatro configuraciones:

- Versión 1:
    - Flota: 5x Lancha
    - Criterio: Destruir todos
- Versión 2:
    - Flota: 1x Lancha, 1x Crucero, 1x Submarino, 1x Capital
    - Criterio: Destruir capital
- Versión 3:
    - Flota: 1x Lancha, 1x Crucero, 1x Submarino, 1x Capital
    - Criterio: Destruir todos o capital
- Versión 4:
    - Flota: 3x Crucero, 2x Submarino
    - Criterio: Destruir cruceros

#### Otras representaciones visuales presentes en el juego:

- Casilleros donde no se registra ninguna interacción: 
    - "--"
- Casilleros donde hay agua:
    - "WW"
- Casilleros donde se registró un impacto:
    - "XX"
- Casilleros donde hay un barco destruido:
    - "HH"

# Ejecución

Para ejecutar el juego:

```
./gradlew run
```
Para ejecutar los tests:

```
./gradlew test
```

# Diagrama UML

El diseño del proyecto:

![alt text](batallaNavalDiagrama.png)
