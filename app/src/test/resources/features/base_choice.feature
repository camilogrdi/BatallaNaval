Feature: test para el modelo del juego usando el criterio Base Choice coverage

Scenario Outline: Validar reglas de disparos (Base Choice)
    Given un juego en fase <fase>
    And la flota del enemigo está <estado_flota>
    And una posición que contiene <contenido>
    When el jugador dispara a la posición
    Then el disparo resulta en <resultado_disparo>
    And la partida <fin_partida>

    Examples:
    | fase                 | estado_flota | contenido | resultado_disparo | fin_partida | 
    | "PLAYING"            | "Intacta"    | "Enemigo" | "Exitoso"         | "Sigue"     | 
    | "PLAYING"            | "Dañada"     | "Enemigo" | "Exitoso"         | "Termina"   | 
    | "PLAYING"            | "Intacta"    | "Agua"    | "Fallido"         | "Sigue"     | 
    | "PLAYING"            | "Intacta"    | "Amigo"   | "Fallido"         | "Sigue"     | 
    | "Distinta a PLAYING" | "Intacta"    | "Enemigo" | "Excepcion"       | "N/A"       |


    # Tests irrealizables
    # | fase    | estado_flota | resultado_disparo | contenido | fin_partida |
    # | PLAYING | Intacta      | Exitoso           | Enemigo   | Termina     |
    # | PLAYING | Intacta      | Fallido           | Enemigo   | Sigue       |
    # | PLAYING | Intacta      | Exitoso           | Agua      | Sigue       |
    # | PLAYING | Intacta      | Exitoso           | Amigo     | Sigue       |
    # | PLAYING | Dañada       | Exitoso           | Enemigo   | Sigue       |