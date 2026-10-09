Feature: Funcionamiento del controlador

Scenario: El controlador rechaza un input inválido y acepta uno válido tras el reintento
    Given un modelo del juego sin ninguna versión seleccionada
    When el jugador ingresa "0" en el menú de versiones
    Then la vista debe mostrar un error de "[ERROR] Versión no disponible."
    
    When el jugador ingresa "1" en el menú de versiones
    Then el juego inicia en la versión "ONE"


Scenario: El controlador rechaza una coordenada y pide otra
    Given un modelo del juego versión "ONE" en fase SETUP
    When el jugador "uno" intenta colocar "lancha" en la posición "A  20" con orientación "H"
    Then la vista debe mostrar un error de "Formato inválido. Usa Letra+Número (ej: A5)."
    When el jugador "uno" intenta colocar "lancha" en la posición "A1" con orientación "H"
    Then el modelo ubica una lancha del jugador "uno" en la posición "A1"


Scenario: El controlador rechaza una coordenada porque está ocupada
    Given un modelo del juego versión "ONE" en fase SETUP
    When el jugador "uno" intenta colocar "lancha" en la posición "A1" con orientación "H"
    Then el modelo ubica una lancha del jugador "uno" en la posición "A1"

    When el jugador "dos" intenta colocar "lancha" en la posición "A1" con orientación "H"
    Then la vista debe mostrar un error de "Posición inválida. El barco choca con otro o se sale del tablero."


Scenario: El controlador rechaza una coordenada porque el crucero se sale del tablero
    Given un modelo del juego versión "FOUR" en fase SETUP
    When el jugador "uno" intenta colocar "crucero" en la posición "A10" con orientación "H"
    Then la vista debe mostrar un error de "Posición inválida. El barco choca con otro o se sale del tablero."


Scenario: El controlador encarga un disparo que no produce un impacto
    Given un modelo del juego versión "ONE" en fase PLAYING
    When el jugador "uno" dispara a una posición vacía
    Then la vista debe mostrar un mensaje de "Agua!"

Scenario: El controlador encarga un disparo que produce un impacto
    Given un modelo del juego versión "ONE" en fase PLAYING
    When el jugador "dos" dispara a una posición ocupada
    Then la vista debe mostrar un mensaje de "Impacto!"