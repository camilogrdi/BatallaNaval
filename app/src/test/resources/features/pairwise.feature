Feature: test para el modelo del juego utilizando el criterio Pairwise coverage

Scenario Outline: Validar reglas de colocación de barcos (Pairwise)
    Given el juego se encuentra en fase <fase>
    And la flota del jugador se encuentra <estado_flota>
    When el modelo registra un posicionamiento en una celda <estado_celda>
    And el barco se ubica <ubicacion_barco>
    Then la operación da como resultado <resultado>

    Examples:
    | ubicacion_barco      | estado_celda      | estado_flota | fase               | resultado     |
    | "Dentro del tablero" | "Libre"	       | "Con barcos" | "Setup"            | "true"        |
    | "Fuera del tablero"  | "Ocupada enemigo" | "Sin barcos" | "Setup"            | "false"       |
    | "Fuera del tablero"  | "Ocupada amigo"   | "Con barcos" | "Distinta a setup" | "Exception"   |
    | "Dentro del tablero" | "Libre"           | "Sin barcos" | "Distinta a setup" | "Exception"   |
    | "Dentro del tablero" | "Ocupada amigo"   | "Sin barcos" | "Setup"            | "false"       |
    | "Dentro del tablero" | "Ocupada enemigo" | "Con barcos" | "Distinta a setup" | "Exception"   |
    | "Fuera del tablero"  | "Libre"           | "Con barcos" | "Setup"            | "false"       |


    # tests irrealizables    
    # | ubicacion_barco    | estado_celda    | estado_flota | fase             | resultado     |
    # | Dentro del tablero | Ocupada amigo   | Sin barcos   | Distinta a setup | false         |
    # | Dentro del tablero | Ocupada enemigo | Sin barcos   | Setup            | Exception     |
    # | Fuera del tablero  | Ocupada amigo   | Con barcos   | Setup            | true          |
    # | Dentro del tablero | Libre           | Sin barcos   | Distinta a setup | true          |
    # | Dentro del tablero | Libre           | Con barcos   | Setup            | Exception     |
    # | Dentro del tablero | Ocupada amigo   | Con barcos   | Setup            | Exception     |
    # | Dentro del tablero | Ocupada amigo   | Con barcos   | Setup            | true          |
