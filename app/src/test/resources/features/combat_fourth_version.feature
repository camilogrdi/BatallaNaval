@version_cuatro_lanchas
Feature: Combate de la cuarta versión del juego

Scenario: Ganador al hundir todas las lanchas del rival
    Given Un tablero del juego con el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- B1 -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    S2 S2 S2 -- -- B2 -- -- -- B2
    """
    And el juego se encuentra en fase de PLAYING
    And es el turno del jugador "uno"

    When el jugador "uno" dispara a la posición "H8"
    Then el modelo confirma el impacto en la posición "H8"
    And el barco del jugador "dos" se hunde en la posición "H8"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- B1 -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- HH -- --
    -- -- -- -- -- -- -- -- -- --
    S2 S2 S2 -- -- B2 -- -- -- B2
    """

    When el jugador "dos" dispara a la posición "C9"
    Then el modelo confirma el impacto en la posición "C9"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- B1 -- S1 S1 X2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- HH -- --
    -- -- -- -- -- -- -- -- -- --
    S2 S2 S2 -- -- B2 -- -- -- B2
    """

    When el jugador "uno" dispara a la posición "J6"
    Then el modelo confirma el impacto en la posición "J6"
    And el barco del jugador "dos" se hunde en la posición "J6"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- B1 -- S1 S1 X2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- HH -- --
    -- -- -- -- -- -- -- -- -- --
    S2 S2 S2 -- -- HH -- -- -- B2
    """

    When el jugador "dos" dispara a la posición "C10"
    Then el modelo descarta el impacto en la posición "C10"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- B1 -- S1 S1 X2 WW
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- HH -- --
    -- -- -- -- -- -- -- -- -- --
    S2 S2 S2 -- -- HH -- -- -- B2
    """

    When el jugador "uno" dispara a la posición "J10"
    Then el modelo confirma el impacto en la posición "J10"
    And el barco del jugador "dos" se hunde en la posición "J10"
    And el juego termina con el jugador "uno" como ganador
    And el juego pasa a la fase FINISHED


@version_cuatro_submarinos
Scenario: Ganador al hundir todos los submarinos del rival

    Given Un tablero del juego con el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- B1 -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    S2 S2 S2 -- -- B2 -- -- -- B2
    """
    And el juego se encuentra en fase de PLAYING
    And es el turno del jugador "uno"

    When el jugador "uno" dispara a la posición "J1"
    Then el modelo confirma el impacto en la posición "J1"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- B1 -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    X1 S2 S2 -- -- B2 -- -- -- B2
    """

    When el jugador "dos" dispara a la posición "C3"
    Then el modelo confirma el impacto en la posición "C3"
    And el barco del jugador "uno" se hunde en la posición "C3"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- B1 -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    X1 S2 S2 -- -- B2 -- -- -- B2
    """

    When el jugador "uno" dispara a la posición "J2"
    Then el modelo confirma el impacto en la posición "J2"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- B1 -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    X1 X1 S2 -- -- B2 -- -- -- B2
    """

    When el jugador "dos" dispara a la posición "C5"
    Then el modelo confirma el impacto en la posición "C5"
    And el barco del jugador "uno" se hunde en la posición "C5"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- HH -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    X1 X1 S2 -- -- B2 -- -- -- B2
    """

    When el jugador "uno" dispara a la posición "J3"
    Then el modelo confirma el impacto en la posición "J3"
    And el barco del jugador "dos" se hunde en la posición "J3"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- HH -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    HH HH HH -- -- B2 -- -- -- B2
    """

    When el jugador "dos" dispara a la posición "E3"
    Then el modelo confirma el impacto en la posición "E3"
    And el barco del jugador "uno" se hunde en la posición "E3"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- HH -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    HH HH HH -- -- B2 -- -- -- B2
    """

    When el jugador "uno" dispara a la posición "H2"
    Then el modelo confirma el impacto en la posición "H2"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- HH -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- X1 S2 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    HH HH HH -- -- B2 -- -- -- B2
    """

    When el jugador "dos" dispara a la posición "C7"
    Then el modelo confirma el impacto en la posición "C7"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- HH -- X2 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- X1 S2 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    HH HH HH -- -- B2 -- -- -- B2
    """

    When el jugador "uno" dispara a la posición "H3"
    Then el modelo confirma el impacto en la posición "H3"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- HH -- X2 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- X1 X1 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    HH HH HH -- -- B2 -- -- -- B2
    """

    When el jugador "dos" dispara a la posición "C8"
    Then el modelo confirma el impacto en la posición "C8"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- HH -- X2 X2 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- X1 X1 S2 -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    HH HH HH -- -- B2 -- -- -- B2
    """

    When el jugador "uno" dispara a la posición "H4"
    Then el modelo confirma el impacto en la posición "H4"
    And el barco del jugador "dos" se hunde en la posición "H4"
    And el juego termina con el jugador "uno" como ganador
    And el juego pasa a la fase FINISHED