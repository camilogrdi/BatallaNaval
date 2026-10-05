@version_cuatro
Feature: Combate de la cuarta versión del juego

Scenario: Ganador al hundir todos los cruceros del rival
    Given Un tablero del juego con el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- C1 C1 -- C1 -- S1 S1 S1 --
    -- -- -- -- C1 -- -- -- -- --
    -- C1 C1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- C2 C2 -- --
    -- -- -- -- -- -- -- -- -- C2
    S2 S2 S2 -- -- C2 C2 -- -- C2
    """
    And el juego se encuentra en fase de PLAYING
    And es el turno del jugador "uno"

    When el jugador "uno" dispara a la posición "H8"
    Then el modelo confirma el impacto en la posición "H8"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- C1 C1 -- C1 -- S1 S1 S1 --
    -- -- -- -- C1 -- -- -- -- --
    -- C1 C1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- C2 X1 -- --
    -- -- -- -- -- -- -- -- -- C2
    S2 S2 S2 -- -- C2 C2 -- -- C2
    """

    When el jugador "dos" dispara a la posición "C9"
    Then el modelo confirma el impacto en la posición "C9"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- C1 C1 -- C1 -- S1 S1 X2 --
    -- -- -- -- C1 -- -- -- -- --
    -- C1 C1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- C2 X1 -- --
    -- -- -- -- -- -- -- -- -- C2
    S2 S2 S2 -- -- C2 C2 -- -- C2
    """

    When el jugador "uno" dispara a la posición "J6"
    Then el modelo confirma el impacto en la posición "J6"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- C1 C1 -- C1 -- S1 S1 X2 --
    -- -- -- -- C1 -- -- -- -- --
    -- C1 C1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- C2 X1 -- --
    -- -- -- -- -- -- -- -- -- C2
    S2 S2 S2 -- -- X1 C2 -- -- C2
    """

    When el jugador "dos" dispara a la posición "C10"
    Then el modelo descarta el impacto en la posición "C10"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- C1 C1 -- C1 -- S1 S1 X2 WW
    -- -- -- -- C1 -- -- -- -- --
    -- C1 C1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- C2 X1 -- --
    -- -- -- -- -- -- -- -- -- C2
    S2 S2 S2 -- -- X1 C2 -- -- C2
    """

    When el jugador "uno" dispara a la posición "J10"
    Then el modelo confirma el impacto en la posición "J10"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- C1 C1 -- C1 -- S1 S1 X2 WW
    -- -- -- -- C1 -- -- -- -- --
    -- C1 C1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- C2 X1 -- --
    -- -- -- -- -- -- -- -- -- C2
    S2 S2 S2 -- -- X1 C2 -- -- X1
    """

    When el jugador "dos" dispara a la posición "C2"
    Then el modelo confirma el impacto en la posición "C2"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- X2 C1 -- C1 -- S1 S1 X2 WW
    -- -- -- -- C1 -- -- -- -- --
    -- C1 C1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- C2 X1 -- --
    -- -- -- -- -- -- -- -- -- C2
    S2 S2 S2 -- -- X1 C2 -- -- X1
    """

    When el jugador "uno" dispara a la posición "i10"
    Then el modelo confirma el impacto en la posición "i10"
    And el barco del jugador "dos" se hunde en la posición "i10"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- X2 C1 -- C1 -- S1 S1 X2 WW
    -- -- -- -- C1 -- -- -- -- --
    -- C1 C1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- C2 X1 -- --
    -- -- -- -- -- -- -- -- -- HH
    S2 S2 S2 -- -- X1 C2 -- -- HH
    """

    When el jugador "dos" dispara a la posición "A1"
    Then el modelo descarta el impacto en la posición "A1"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    WW -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- X2 C1 -- C1 -- S1 S1 X2 WW
    -- -- -- -- C1 -- -- -- -- --
    -- C1 C1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- C2 X1 -- --
    -- -- -- -- -- -- -- -- -- HH
    S2 S2 S2 -- -- X1 C2 -- -- HH
    """

    When el jugador "uno" dispara a la posición "H7"
    Then el modelo confirma el impacto en la posición "H7"
    And el barco del jugador "dos" se hunde en la posición "H7"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    WW -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- X2 C1 -- C1 -- S1 S1 X2 WW
    -- -- -- -- C1 -- -- -- -- --
    -- C1 C1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- HH HH -- --
    -- -- -- -- -- -- -- -- -- HH
    S2 S2 S2 -- -- X1 C2 -- -- HH
    """

    When el jugador "dos" dispara a la posición "A2"
    Then el modelo descarta el impacto en la posición "A2"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    WW WW -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- X2 C1 -- C1 -- S1 S1 X2 WW
    -- -- -- -- C1 -- -- -- -- --
    -- C1 C1 -- -- -- S1 S1 S1 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S2 S2 S2 -- -- HH HH -- --
    -- -- -- -- -- -- -- -- -- HH
    S2 S2 S2 -- -- X1 C2 -- -- HH
    """

    When el jugador "uno" dispara a la posición "J7"
    Then el modelo confirma el impacto en la posición "J7"
    And el barco del jugador "dos" se hunde en la posición "J7"
    And el juego termina con el jugador "uno" como ganador
    And el juego pasa a la fase FINISHED

