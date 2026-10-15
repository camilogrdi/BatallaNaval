Feature: Funcionamiento del controlador

Scenario: El controlador rechaza una entrada inválida del usuario y acepta una válida tras el reintento
    Given un modelo del juego sin ninguna versión seleccionada
    When el jugador ingresa "0" en el menú de versiones
    Then la vista debe mostrar el siguiente error:
        
    """ 
    [ERROR] Versión no disponible.
    """
    
    When el jugador ingresa "1" en el menú de versiones
    Then el juego inicia en la versión uno


Scenario: El controlador rechaza una coordenada ingresada por el usuario y pide otra
    Given un modelo del juego versión uno en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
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

    When el jugador "uno" intenta colocar un barco en la posición "E--5" con orientación "H"
    Then la vista debe mostrar el siguiente error:
        
    """
    Formato inválido. Usa Letra+Número (ej: A5).
    """
    
    When el jugador "uno" intenta colocar un barco en la posición "E5" con orientación "H"
    Then el estado del juego es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- B1 -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """


Scenario: El controlador rechaza una coordenada porque está ocupada
    Given un modelo del juego versión uno en el siguiente estado:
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
    -- -- -- -- -- -- -- -- -- --
    """
    
    When el jugador "dos" intenta colocar un barco en la posición "A1" con orientación "H"
    Then la vista debe mostrar el siguiente error:
    
    """
    Posición inválida. El barco choca con otro o se sale del tablero.
    """

    And el estado del juego es el siguiente:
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
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: El controlador rechaza una coordenada porque el crucero se sale del tablero
    Given un modelo del juego versión cuatro en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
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

    When el jugador "uno" intenta colocar un barco en la posición "A10" con orientación "H"
    Then la vista debe mostrar el siguiente error:
    
    """
    Posición inválida. El barco choca con otro o se sale del tablero.
    """
    
    And el estado del juego es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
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

Scenario: El controlador encarga un disparo que no produce un impacto
    Given un modelo del juego versión uno en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- -- -- --
    -- -- -- -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- -- -- --
    -- -- -- -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "uno" dispara a la posición: "E5"
    Then la vista debe mostrar el siguiente mensaje:

    """
    Agua!
    """

    And el estado del juego es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- -- -- --
    -- -- -- -- -- -- -- B2 -- --
    -- -- -- -- WW -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- -- -- --
    -- -- -- -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: El controlador encarga un disparo que produce un impacto
    Given un modelo del juego versión uno en el siguiente estado:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- -- -- --
    -- -- -- -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- -- -- --
    -- -- -- -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

    When el jugador "uno" dispara a la posición: "D8"
    Then la vista debe mostrar el siguiente mensaje:
    
    """
    Impacto!
    """

    And el estado del juego es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- -- -- --
    -- -- -- -- -- -- -- HH -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- -- -- --
    -- -- -- -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """