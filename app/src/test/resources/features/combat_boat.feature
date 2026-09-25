Feature: Combate entre barcos

Scenario: Disparo que no impacta un objetivo
    Given que el juego se encuentra en la fase de PLAYING
    And es el turno del jugador 1
    And Un tablero del juego con un barco del jugador 1 en 
        la posición E5 y un barco del jugador 2 en la posición E8
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- B1 -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When El jugador 1 dispara a la posición A5
    Then El modelo descarta un impacto
    And Pasa a ser turno del jugador 2
    And El tablero queda en el siguiente estado

    """
    -- -- -- -- WW -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- B1 -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Disparo que impacta un objetivo
    Given que el juego se encuentra en fase de PLAYING
    And es el turno del jugador 2
    And un tablero del juego con dos barcos del jugador 1 en posiciones E3 y E7
        y un barco del jugador 2 en la posición E5
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- B2 -- B1 -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador 2 dispara a la posición E7
    Then el modelo confirma el impacto
    And el barco del jugador 1 se hunde
    And pasa a ser turno del jugador 1
    And el tablero queda en el siguiente estado
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- B2 -- HH -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Disparo que impacta un objetivo y gana el juego
    Given que el juego se encuentra en fase de PLAYING
    And es el turno del jugador 1
    And Un tablero del juego con un barco del jugador 2 en la posición E5
        y un barco del jugador 1 en la posición E3
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- B2 -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When El jugador 1 dispara a la posición E5
    Then el modelo confirma un impacto
    And el barco del jugador 2 se hunde
    And el juego termina con el jugador 1 como ganador
    And el juego pasa a la fase FINISHED