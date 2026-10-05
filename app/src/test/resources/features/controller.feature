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
    Given un modelo del juego versión "cuatro" en fase SETUP
    When el jugador "uno" intenta colocar "crucero" en la posición "A1" con orientación "H"
    Then el modelo ubica un crucero del jugador "uno" en la posición "A1"
    And el tablero se encuentra en el siguiente estado:
    """
    C1 C1 -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "dos" intenta colocar "crucero" en la posición "J1" con orientación "V"
    Then la vista debe mostrar un mensaje de "Posición inválida. El barco choca con otro o se sale del tablero."
    And el tablero se encuentra en el siguiente estado:
    """
    C1 C1 -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
