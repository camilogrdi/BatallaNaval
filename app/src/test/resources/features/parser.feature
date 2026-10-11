Feature: Funcionamiento del parser que traduce la entrada del usuario

# Particionado de equivalencia (no pairwise, no base choice)

Scenario Outline: Validar las diferentes versiones del juego seleccionadas por el usuario
    Given el juego requiere validar la versión según la entrada del usuario
    When el jugador ingresa <version> en la selección de versiones
    Then la versión es <resultado>

    Examples:
    | version | resultado                        |
    | "1"     | "ONE"                            |
    | "2"     | "TWO"                            |
    | "3"     | "THREE"                          |
    | "4 "    | "FOUR"                           |
    | "10"    | "[ERROR] Versión no disponible." |
    | "0 1"   | "Formato inválido"               |
    | "null"  | "Formato inválido"               |
    

Scenario Outline: Validar coordenadas introducidas por el usuario
    Given el juego requiere validar la coordenada que dió el usuario
    When el jugador ingresa <coordenada> cuando se le pide una coordenada
    Then la coordenada es <resultado>

    Examples:
    | coordenada | resultado                                      |
    | "A1"       | "(0, 0)"                                       |
    | "j10"      | "(9, 9)"                                       |
    | "B0"       | "La columna debe ser un número entre 1 y 10."  |
    | "B11"      | "La columna debe ser un número entre 1 y 10."  |
    | "@1"       | "La fila debe ser una letra entre A y J."      |
    | "k1"       | "La fila debe ser una letra entre A y J."      |
    | "A"        | "Formato inválido. Usa Letra+Número (ej: A5)." |
    | "A10B"     | "Formato inválido. Usa Letra+Número (ej: A5)." |
    | "null"     | "Formato inválido. Usa Letra+Número (ej: A5)." |


Scenario Outline: Validar orientación introducida por el usuario
    Given el juego requiere validar la orientación indicada por el usuario
    When el jugador ingresa <orientacion> cuando se le pide una orientación
    Then la orientación es <resultado>

    Examples:
    | orientacion | resultado                                  |
    | "H"         | "HORIZONTAL"                               |
    | "V"         | "VERTICAL"                                 |
    | "X"         | "Orientación inválida. Ingresa 'H' o 'V'." |
    | " "         | "La orientación no puede estar vacía."     |
    | "null"      | "La orientación no puede estar vacía."     |