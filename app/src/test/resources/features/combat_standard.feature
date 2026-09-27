@version_dos
Feature: Combate entre barcos de distintos tipos

Scenario: Disparo que hunde un crucero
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

    When el jugador "uno" dispara a la posición "G3"
    Then el modelo confirma el impacto en la posición "G3"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- C1
    -- A1 A1 A1 A1 -- -- B1 -- C1
    -- -- -- -- -- -- -- -- -- --
    B2 -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- X1 C2 -- -- -- -- -- --
    -- -- -- -- -- -- A2 A2 A2 A2
    -- -- -- S1 S1 S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "dos" dispara a la posición "B10"
    Then el modelo confirma el impacto en la posición "B10"
    And pasa a ser turno del jugador "uno"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- C1
    -- A1 A1 A1 A1 -- -- B1 -- X2
    -- -- -- -- -- -- -- -- -- --
    B2 -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- X1 C2 -- -- -- -- -- --
    -- -- -- -- -- -- A2 A2 A2 A2
    -- -- -- S1 S1 S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "uno" dispara a la posición "G4"
    Then el modelo confirma el impacto en la posición "G4"
    And el barco del jugador "dos" se hunde en la posición "G4"
    And pasa a ser turno del jugador "dos"
    And el tablero queda en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- C1
    -- A1 A1 A1 A1 -- -- B1 -- X2
    -- -- -- -- -- -- -- -- -- --
    B2 -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- -- -- -- -- S2 -- -- --
    -- -- HH HH -- -- -- -- -- --
    -- -- -- -- -- -- A2 A2 A2 A2
    -- -- -- S1 S1 S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

