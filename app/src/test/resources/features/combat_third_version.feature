@version_tres
Feature: Combate de la tercera versión del juego

Scenario: Ganador al hundir todos los barcos del rival
    Given Un tablero del juego con el siguiente estado:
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
    And es el turno del jugador "dos"

    When el jugador "dos" dispara a la posición "B2"
    Then el modelo confirma el impacto en la posición "B2"
    And el barco del jugador "uno" se hunde en la posición "B2"
    And el juego termina con el jugador "dos" como ganador
    And el juego pasa a la fase FINISHED

Scenario: Ganador al hundir el barco capital del rival
    Given Un tablero del juego con el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- C1
    -- A1 A1 A1 A1 -- -- B1 -- C1
    -- -- -- -- -- -- -- -- -- --
    B2 -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- C2 C2 -- -- -- -- -- --
    -- -- -- -- -- -- A2 A2 A2 A2
    -- -- -- S1 S1 S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase de PLAYING
    And es el turno del jugador "uno"

    When el jugador "uno" dispara a la posición "D1"
    Then el modelo confirma el impacto en la posición "D1"
    And el barco del jugador "dos" se hunde en la posición "D1"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- C1
    -- A1 A1 A1 A1 -- -- B1 -- C1
    -- -- -- -- -- -- -- -- -- --
    HH -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- C2 C2 -- -- -- -- -- --
    -- -- -- -- -- -- A2 A2 A2 A2
    -- -- -- S1 S1 S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "dos" dispara a la posición "B3"
    Then el modelo confirma el impacto en la posición "B3"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- C1
    -- A1 X2 A1 A1 -- -- B1 -- C1
    -- -- -- -- -- -- -- -- -- --
    HH -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- C2 C2 -- -- -- -- -- --
    -- -- -- -- -- -- A2 A2 A2 A2
    -- -- -- S1 S1 S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "uno" dispara a la posición "D7"
    Then el modelo confirma el impacto en la posición "D7"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- C1
    -- A1 X2 A1 A1 -- -- B1 -- C1
    -- -- -- -- -- -- -- -- -- --
    HH -- -- -- -- -- X1 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- C2 C2 -- -- -- -- -- --
    -- -- -- -- -- -- A2 A2 A2 A2
    -- -- -- S1 S1 S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "dos" dispara a la posición "B4"
    Then el modelo confirma el impacto en la posición "B4"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- C1
    -- A1 X2 X2 A1 -- -- B1 -- C1
    -- -- -- -- -- -- -- -- -- --
    HH -- -- -- -- -- X1 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- C2 C2 -- -- -- -- -- --
    -- -- -- -- -- -- A2 A2 A2 A2
    -- -- -- S1 S1 S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "uno" dispara a la posición "E7"
    Then el modelo confirma el impacto en la posición "E7"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- C1
    -- A1 X2 X2 A1 -- -- B1 -- C1
    -- -- -- -- -- -- -- -- -- --
    HH -- -- -- -- -- X1 -- -- --
    -- -- -- -- -- -- X1 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- C2 C2 -- -- -- -- -- --
    -- -- -- -- -- -- A2 A2 A2 A2
    -- -- -- S1 S1 S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "dos" dispara a la posición "B5"
    Then el modelo confirma el impacto en la posición "B5"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- C1
    -- A1 X2 X2 X2 -- -- B1 -- C1
    -- -- -- -- -- -- -- -- -- --
    HH -- -- -- -- -- X1 -- -- --
    -- -- -- -- -- -- X1 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- C2 C2 -- -- -- -- -- --
    -- -- -- -- -- -- A2 A2 A2 A2
    -- -- -- S1 S1 S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "uno" dispara a la posición "F7"
    Then el modelo confirma el impacto en la posición "F7"
    And el barco del jugador "dos" se hunde en la posición "F7"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- C1
    -- A1 X2 X2 X2 -- -- B1 -- C1
    -- -- -- -- -- -- -- -- -- --
    HH -- -- -- -- -- HH -- -- --
    -- -- -- -- -- -- HH -- -- --
    -- -- -- -- -- -- HH -- -- --
    -- -- C2 C2 -- -- -- -- -- --
    -- -- -- -- -- -- A2 A2 A2 A2
    -- -- -- S1 S1 S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "dos" dispara a la posición "B2"
    Then el modelo confirma el impacto en la posición "B2"
    And el barco del jugador "uno" se hunde en la posición "B2"
    And el juego termina con el jugador "dos" como ganador
    And el juego pasa a la fase FINISHED