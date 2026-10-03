Feature: Funcionamiento del controlador

Scenario: El controlador rechaza un input inválido y acepta uno válido tras el reintento
    Given un modelo del juego sin ninguna versión seleccionada
    When el jugador ingresa "0" seguido de "1" en el menú de versiones
    Then la vista debe mostrar un mensaje de "[ERROR] Versión no disponible."
    And el juego inicia en la versión "1"

Scenario: El controlador rechaza una coordenada y pide otra
    Given un modelo del juego versión "uno" en fase SETUP
    When el jugador "uno" intenta colocar "lancha" en la posición "A  20" con orientación "H"
    Then la vista debe mostrar un mensaje de "[ERROR] Formato inválido. Usa Letra+Número (ej: A5)."
    When el jugador "uno" intenta colocar "lancha" en la posición "A1" con orientación "H"
    Then el modelo ubica una lancha del jugador "uno" en la posición "A1"

Scenario: El controlador rechaza una coordenada porque está ocupada
    Given un modelo del juego versión "uno" en fase SETUP
    When el jugador "uno" intenta colocar "lancha" en la posición "A1" con orientación "H"
    Then el modelo ubica una lancha del jugador "uno" en la posición "A1"

    When el jugador "dos" intenta colocar "lancha" en la posición "A1" con orientación "H"
    Then la vista debe mostrar un mensaje de "Posición inválida. El barco choca con otro o se sale del tablero."


Scenario: El controlador rechaza una coordenada porque el submarino se sale del tablero
    Given un modelo del juego versión "cuatro-submarino" en fase SETUP
    When el jugador "uno" intenta colocar "lancha" en la posición "A1" con orientación "H"
    Then el modelo ubica una lancha del jugador "uno" en la posición "A1"

    When el jugador "dos" intenta colocar "lancha" en la posición "J1" con orientación "V"
    Then el modelo ubica una lancha del jugador "dos" en la posición "J1"
    And el tablero se encuentra en el siguiente estado:
    """
    B1 -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    B2 -- -- -- -- -- -- -- -- --
    """

    When el jugador "uno" intenta colocar "lancha" en la posición "C1" con orientación "V"
    Then el modelo ubica una lancha del jugador "uno" en la posición "C1"

    When el jugador "dos" intenta colocar "lancha" en la posición "J3" con orientación "V"
    Then el modelo ubica una lancha del jugador "dos" en la posición "J3"
    And el tablero se encuentra en el siguiente estado:
        """
    B1 -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    B1 -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    B2 -- B2 -- -- -- -- -- -- --
    """

    When el jugador "uno" intenta colocar "lancha" en la posición "A4" con orientación "H"
    Then el modelo ubica una lancha del jugador "uno" en la posición "A4"

    When el jugador "dos" intenta colocar "lancha" en la posición "J5" con orientación "H"
    Then el modelo ubica una lancha del jugador "dos" en la posición "J5"
    And el tablero se encuentra en el siguiente estado:
    """
    B1 -- -- B1 -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    B1 -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    B2 -- B2 -- B2 -- -- -- -- --
    """

    When el jugador "uno" intenta colocar "submarino" en la posición "A6" con orientación "V"
    Then el modelo ubica un submarino del jugador "uno" en la posición "A6"

    When el jugador "dos" intenta colocar "submarino" en la posición "J6" con orientación "V"
    Then la vista debe mostrar un mensaje de "Posición inválida. El barco choca con otro o se sale del tablero."
    And el tablero se encuentra en el siguiente estado:
    """
    B1 -- -- B1 -- S1 -- -- -- --
    -- -- -- -- -- S1 -- -- -- --
    B1 -- -- -- -- S1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    B2 -- B2 -- B2 -- -- -- -- --
    """
