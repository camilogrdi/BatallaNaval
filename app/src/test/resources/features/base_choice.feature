Feature: Extensión de los tests para el modelo del juego usando el criterio Base Choice coverage

    # Características:

    # | - - - - - - - - - -|- - - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | Característica     | Valor 1      | Valor 2                 | Valor 3                  |
    # | - - - - - - - - - -|- - - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | A = Fase           | A1 = Playing | A2 = Distinta a Playing |                          |
    # | - - - - - - - - - -|- - - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | B = Estado de la   | B1 = Intacta | B2 = Dañada             |                          |
    # | flota enemiga      |              |                         |                          |
    # | - - - - - - - - - -|- - - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | C = Contenido de   | C1 = Enemigo | C2 = Aliado             | C3 = Agua                |
    # | la celda           |              |                         |                          |
    # | - - - - - - - - - -|- - - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | D = Resultado de   | D1 = Impacto | D2 = Fallido            | D3 = Lanza excepción     |
    # | la jugada          |              |                         |                          |
    # | - - - - - - - - - -|- - - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | E = La partida     | E1 = true    | E2 = false              |                          |
    # | sigue              |              |                         |                          |
    # | - - - - - - - - - -|- - - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|


    # Bloques base:
    #
    #  A1, B1, C1, D1, E1
    
    # Combinaciones irrealizables:
    #
    #  B2, C1, D1, E1
    #  C2, D1
    #  C3, D1
    #  C1, D2
    #  A1, D3

    # Tests:
    #
    # 1) A2, B1, C1, D3, E1
    # 2) A1, B2, C1, D1, E2  
    # 3) A1, B1, C2, D2, E1  
    # 4) A1, B1, C3, D2, E1


Scenario: Test número 1
    # Fase               = distinta a PLAYING
    # Estado del enemigo = intacto
    # Contenido de celda = enemigo
    # Resultado          = Exception
    # Partida sigue      = true
    
    Given el estado del tablero es:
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
    And el juego no se encuentra en fase PLAYING

    When el jugador "dos" dispara un proyectil a "E5"
    Then la jugada lanza una excepción con el siguiente mensaje:

    """
    No se puede disparar proyectiles en una fase distinta a PLAYING
    """

    And el estado del tablero queda así:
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
    And el juego sigue

Scenario: Test número 2
    # Fase               = PLAYING
    # Estado del enemigo = dañado
    # Contenido de celda = enemigo
    # Resultado          = impacto
    # Partida sigue      = false

    Given el estado del tablero es:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- -- -- -- HH -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase PLAYING

    When el jugador "uno" dispara un proyectil a "D8"
    Then se produce un impacto que finaliza la partida
    And el estado del tablero queda así:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- HH -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- HH -- -- -- -- HH -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Test número 3
    # Fase               = PLAYING
    # Estado del enemigo = intacto
    # Contenido de celda = aliado
    # Resultado          = fallido
    # Partida sigue      = true

    Given el estado del tablero es:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase PLAYING

    When el jugador "uno" dispara un proyectil a "D3"
    Then no hay impacto, la posición esta ocupada por un aliado
    And el estado del tablero queda así:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego sigue

Scenario: Test número 4
    # Fase               = PLAYING
    # Estado del enemigo = intacto
    # Contenido de celda = agua
    # Resultado          = fallido
    # Partida sigue      = true

    Given el estado del tablero es:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- HH -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase PLAYING

    When el jugador "dos" dispara un proyectil a "B5"
    Then no hay impacto, solo hay agua en la celda
    And el estado del tablero queda así:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- WW -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- B2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- B1 -- -- -- -- HH -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego sigue