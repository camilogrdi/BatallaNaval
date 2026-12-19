Feature: Combate de la tercera versión del juego
    El jugador que destruye el barco capital del rival, o
    destruye los demás barcos que no son capital, gana el juego

Scenario: Ganador al hundir todos los barcos no capitales del rival
    Given un juego versión tres
    And un tablero en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- S1 XX XX -- -- S2 XX XX --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- HH HH HH -- -- XX XX S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    A1 A1 A1 A1 -- -- A2 XX XX A2
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase de PLAYING
    And es el turno del jugador dos

    When el jugador dos dispara a la posición "B2"
    Then el modelo confirma el impacto en la posición "B2"
    And el barco del jugador uno se hunde en la posición "B2"
    And el juego termina con el jugador dos como ganador
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- HH HH HH -- -- S2 XX XX --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- HH HH HH -- -- XX XX S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    A1 A1 A1 A1 -- -- A2 XX XX A2
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Ganador al hundir el barco capital del rival
    Given un juego versión tres
    And un tablero en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- XX S1 XX -- -- S2 S2 S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S1 XX S1 -- -- S2 S2 S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    A1 A1 A1 A1 -- -- XX A2 XX XX
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase de PLAYING
    And es el turno del jugador uno

    When el jugador uno dispara a la posición "H8"
    Then el modelo confirma el impacto en la posición "H8"
    And el barco del jugador dos se hunde en la posición "H8"
    And el juego termina con el jugador uno como ganador
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- XX S1 XX -- -- S2 S2 S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S1 XX S1 -- -- S2 S2 S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    A1 A1 A1 A1 -- -- HH HH HH HH
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """