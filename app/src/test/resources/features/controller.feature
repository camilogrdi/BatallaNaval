Feature: Funcionamiento del controlador

Scenario: El controlador rechaza una coordenada y pide otra
    Given un modelo del juego en fase SETUP
    When el jugador "uno" intenta colocar una lancha en la posición "A  20" seguido de "A1"
    Then la vista debe mostrar un mensaje de "[ERROR] Formato inválido. Usa Letra+Número (ej: A5)."
    And el modelo ubica una lancha del jugador "uno" en la posición "A1"

Scenario: El controlador rechaza una coordenada porque está ocupada
    Given un modelo del juego en fase SETUP
    When el jugador "uno" intenta colocar una lancha en la posición "A1"
    Then el modelo ubica una lancha del jugador "uno" en la posición "A1"

    When el jugador "dos" intenta colocar una lancha en la posición "A1"
    Then la vista debe mostrar un mensaje de "Posición inválida. El barco choca con otro o se sale del tablero."
