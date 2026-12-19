Feature: Combate de la segunda versión del juego
    El jugador que destruye el barco capital del enemigo gana el juego

Scenario: Disparo que impacta un capital
    Given un juego versión dos
    And un tablero en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- A1 A1 A1 A1 -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- A2 A2 A2 A2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase de PLAYING
    And es el turno del jugador uno

    When el jugador uno dispara a la posición "H6"
    Then el modelo confirma el impacto en la posición "H6"
    And pasa a ser turno del jugador dos
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- A1 A1 A1 A1 -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- XX A2 A2 A2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Hundimiento de capital que gana el juego
    Given un juego versión dos
    And un tablero en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- A1 XX XX XX -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- XX A2 XX XX --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase de PLAYING
    And es el turno del jugador uno

    When el jugador uno dispara a la posición "H7"
    Then el modelo confirma el impacto en la posición "H7"    
    And el barco del jugador dos se hunde en la posición "H7"
    And el juego termina con el jugador uno como ganador
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- A1 XX XX XX -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- HH HH HH HH --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """