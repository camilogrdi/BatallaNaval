Feature: Mensajes que debe mostrar la vista en diferentes situaciones de juego

Scenario Outline: Despliegue de diferentes mensajes útiles para los jugadores
    Given Un cliente de la vista
    When el cliente quiere mostrar <tipo_mensaje>
    Then la vista imprime <salida>

    Examples:
    | tipo_mensaje   | salida                 |
    | "bienvenida"   | "BATALLA NAVAL"        |
    | "salida"       | "FIN DE LA PARTIDA"    |
    | "menu"         | "SELECCIÓN DE VERSIÓN" |
    | "tablero"      | "ESTADO DEL TABLERO"   |