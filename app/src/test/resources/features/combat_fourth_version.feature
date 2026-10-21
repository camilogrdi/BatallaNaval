@version_cuatro
Feature: Combate de la cuarta versión del juego
    El jugador que destruye todos los cruceros del rival gana el juego

Scenario: Ganador al hundir todos los cruceros del rival
    Given Un tablero del juego con el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- C1 C1 -- -- C2 XX -- --
    -- -- -- -- -- -- -- -- -- --
    -- S1 XX S1 -- -- S2 S2 S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase de PLAYING
    And es el turno del jugador "uno"

    When el jugador "uno" dispara a la posición "E7"
    Then el modelo confirma el impacto en la posición "E7"
    And el barco del jugador "dos" se hunde en la posición "E7"
    And el juego termina con el jugador "uno" como ganador
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- C1 C1 -- -- HH HH -- --
    -- -- -- -- -- -- -- -- -- --
    -- S1 XX S1 -- -- S2 S2 S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """