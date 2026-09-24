Feature: Combate entre barcos

Scenario: Disparo que no impacta un objetivo
    Given que el juego se encuentra en la fase de PLAYING
    And es el turno del jugador 1
    And Un tablero del juego con un barco del jugador 2 en la posición E5
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- B2 -- -- -- -- --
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
    -- -- -- -- B2 -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Disparo que impacta un objetivo
    Given que el juego se encuentra en fase de PLAYING
    And es el turno del jugador 1
    And un tablero del juego con dos barcos del jugador 2 en posiciones E5 y E7
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- B2 -- B2 -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador 1 dispara a la posición E5
    Then el modelo confirma el impacto
    And el barco del jugador 2 se hunde
    And pasa a ser turno del jugador 2
    And el tablero queda en el siguiente estado
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- HH -- B2 -- -- --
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
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- B2 -- -- -- -- --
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