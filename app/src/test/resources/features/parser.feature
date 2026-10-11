Feature: Funcionamiento del parser que traduce la entrada del usuario

Scenario Outline: Validar las diferentes versiones del juego seleccionadas por el usuario
    Given el juego requiere validar la versión según la entrada del usuario
    When el jugador ingresa <version> en la consola
    Then la validación resulta en <resultado>

    Examples: Casos
    | version | resultado                        |
    | "1"     | "ONE"                            |
    | "2"     | "TWO"                            |
    | "3"     | "THREE"                          |
    | "4 "    | "FOUR"                           |
    | "10"    | "[ERROR] Versión no disponible." |
    | "0 1"   | "Formato inválido"               |
    | null    | "Formato inválido"               |
    