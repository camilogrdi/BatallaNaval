Feature: Combate entre barcos

Scenario: Disparo que no impacta un objetivo
    Given que el juego se encuentra en la fase de PLAYING
    And es el turno del jugador uno
    And Un tablero del juego con un barco del jugador uno en la posición E5 y un barco del jugador dos en la posición E8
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

    When El jugador uno dispara a la posición A5
    Then El modelo descarta un impacto
    And Pasa a ser turno del jugador dos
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
    Given un tablero del juego con dos barcos del jugador uno en posiciones E3 y E7 y dos barco del jugador dos en la posición E5 y E9
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- B2 -- B1 -- B2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And que el juego se encuentra en fase de PLAYING
    And es el turno del jugador uno

    When el jugador uno dispara a la posición E5
    Then el modelo confirma el impacto
    And el barco del jugador dos se hunde
    And pasa a ser turno del jugador dos
    And el tablero queda en el siguiente estado
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- HH -- B1 -- B2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Disparo que impacta un objetivo y gana el juego
    Given que el juego se encuentra en fase de PLAYING
    And es el turno del jugador uno
    And Un tablero del juego con un barco del jugador dos en la posición E5 y un barco del jugador uno en la posición E3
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

    When El jugador uno dispara a la posición E5
    Then el modelo confirma un impacto
    And el barco del jugador dos se hunde
    And el juego termina con el jugador uno como ganador
    And el juego pasa a la fase FINISHED