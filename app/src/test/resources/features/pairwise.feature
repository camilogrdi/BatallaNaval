Feature: Extensión de los tests para el modelo del juego utilizando el criterio Pairwise coverage

    # Características:

    # | - - - - - - - - - -|- - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | Característica     | Valor 1    | Valor 2                 | Valor 3                  |
    # | - - - - - - - - - -|- - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | A = Fase           | A1 = Setup | A2 = Distinta a Setup   |                          |
    # | - - - - - - - - - -|- - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | B = Tiene barcos   |            |                         |                          |
    # | pendientes por     | B1 = true  | B2 = false              |                          |
    # | colocar            |            |                         |                          |
    # | - - - - - - - - - -|- - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | C = Estado de la   | C1 = Libre | C2 = Ocupada por aliado | C3 = Ocupada por enemigo |
    # | celda              |            |                         |                          |
    # | - - - - - - - - - -|- - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | D = El barco cae   | D1 = true  | D2 = false              |                          |
    # | dentro del tablero |            |                         |                          |
    # | - - - - - - - - - -|- - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|
    # | E = Resultado      | E1 = true  | E2 = false              | E3 = Exception           |
    # | - - - - - - - - - -|- - - - - - | - - - - - - - - - - - - | - - - - - - - - - - - - -|


    # Pares:
    #
    #  A1 B1  |  A2 B1
    #  A1 B2  |  A2 B2
    #
    #  A1 C1  |  A2 C1  |  B1 C1  |  B2 C1
    #  A1 C2  |  A2 C2  |  B1 C2  |  B2 C2
    #  A1 C3  |  A2 C3  |  B1 C3  |  B2 C3
    #
    #  A1 D1  |  A2 D1  |  B1 D1  |  B2 D1  |  C1 D1  |  C2 D1  |  C3 D1
    #  A1 D2  |  A2 D2  |  B1 D2  |  B2 D2  |  C1 D2  |  C2 D2  |  C3 D2
    #  
    #  A1 E1  |  A2 E1  |  B1 E1  |  B2 E1  |  C1 E1  |  C2 E1  |  C3 E1  |  D1 E1  |  D2 E1
    #  A1 E2  |  A2 E2  |  B1 E2  |  B2 E2  |  C1 E2  |  C2 E2  |  C3 E2  |  D1 E2  |  D2 E2
    #  A1 E3  |  A2 E3  |  B1 E3  |  B2 E3  |  C1 E3  |  C2 E3  |  C3 E3  |  D1 E3  |  D2 E3


    # Pares Irrealizables:
    #
    #  A1 E3  |  A2 E1  |  A2 E2
    #  B1 E3  |  B2 E1  |  A1 B2
    #  C2 E1  |  C2 E3  |  C3 E1
    #  C3 E3  |  D1 E2  |  D2 E1


    # Tests:
    #
    # 1)  A1, B1, C1, D1, E1 
    # 2)  A2, B2, C1, D1, E3
    # 3)  A1, B1, C3, D2, E2
    # 4)  A2, B2, C1, D2, E3
    # 5)  A1, B1, C1, D2, E2
    # 6)  A1, B1, C2, D2, E2


Scenario: Test número 1
    # fase              = SETUP
    # barcos pendientes = true
    # posición          = libre
    # barco cae dentro  = true
    # resultado         = true

    Given el estado de la partida es el siguiente:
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
    And el juego se encuentra en fase SETUP

    When el jugador "uno" posiciona un barco en "E5"
    Then el resultado de la operación es true
    And el tablero resultante es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- C1 C1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Test número 2
    # fase              = distinta a SETUP
    # barcos pendientes = false
    # posición          = libre
    # barco cae dentro  = true
    # resultado         = Exception
    
    Given el estado de la partida es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- C1 C1 -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- C2 C2 --
    -- -- -- -- -- -- -- -- -- --
    -- S1 S1 S1 -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- S2 S2 S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego no se encuentra en fase SETUP

    When el jugador "uno" posiciona un barco en "A10"
    Then la operación lanza la siguiente excepción:

    """
    No se puede posicionar un barco en una fase distinta a SETUP
    """

    And el tablero resultante es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- C1 C1 -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- C2 C2 --
    -- -- -- -- -- -- -- -- -- --
    -- S1 S1 S1 -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- S2 S2 S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Test número 3
    # fase              = SETUP
    # barcos pendientes = true
    # posición          = ocupada por enemigo
    # barco cae dentro  = false
    # resultado         = false

    Given el estado de la partida es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- C1 C1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase SETUP

    When el jugador "dos" posiciona un barco en "E5"
    Then la operación retorna false porque la posición está ocupada
    And el tablero resultante es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- C1 C1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Test número 4
    # fase              = distinta a SETUP
    # barcos pendientes = false
    # posición          = libre
    # barco cae dentro  = false
    # resultado         = Exception
    
    Given el estado de la partida es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- C1 C1 -- -- C2 C2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S1 S1 S1 -- -- S2 S2 S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego no se encuentra en fase SETUP

    When el jugador "uno" posiciona un barco en "A10"
    Then la operación lanza la siguiente excepción:

    """
    No se puede posicionar un barco en una fase distinta a SETUP
    """

    And el tablero resultante es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- C1 C1 -- -- C2 C2 -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- S1 S1 S1 -- -- S2 S2 S2 --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Test número 5
    # fase              = SETUP
    # barcos pendientes = true
    # posición          = libre
    # barco cae dentro  = false
    # resultado         = false

    Given el estado de la partida es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- C1 C1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase SETUP

    When el jugador "dos" posiciona un barco en "J10"
    Then la operación retorna false porque el barco sale del tablero
    And el tablero resultante es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- C1 C1 -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """

Scenario: Test número 6
    # fase              = SETUP
    # barcos pendientes = true
    # posición          = ocupada por aliado
    # barco cae dentro  = false
    # resultado         = false

    Given el estado de la partida es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- C1 C1
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- C2 C2 -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
    And el juego se encuentra en fase SETUP

    When el jugador "uno" posiciona un barco en "C9"
    Then la operación retorna false porque la posición está ocupada y el barco sale del tablero
    And el tablero resultante es el siguiente:
    """
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- C1 C1
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- C2 C2 -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    -- -- -- -- -- -- -- -- -- --
    """
 