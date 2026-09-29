package org.batallanaval;

import org.batallanaval.orientation.OrientationStrategy;

public class GameController {
    
    private final GameModel model;
    private final GameView view;

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        view.showWelcomeMessage();

        // loop principal
        while (model.getPhase() != GamePhase.FINISHED) {
            
            if (model.getPhase() == GamePhase.SETUP) {
                runSetupTurn();
            } else if (model.getPhase() == GamePhase.PLAYING) {
                runCombatTurn();
            }
        }
        
        view.showExitMessage();
    }

    private void runSetupTurn() {
        view.showMessage("Turno del Jugador " + (model.isTurnPlayerOne() ? "1" : "2") + " para ubicar barcos.");
        
        String inputCoordinate = view.requestInput("Ingresa la coordenada inicial (ej. A5): ");
        String inputOrientation = view.requestInput("Ingresa la orientación (H/V): ");

        try {
            Coordinate targetPosition = InputParser.parseCoordinate(inputCoordinate);
            OrientationStrategy strategy = InputParser.parseOrientation(inputOrientation);
            
            boolean success = model.placeShip(targetPosition, strategy);
            
            if (!success) {
                view.showError("Posición inválida. El barco choca con otro o se sale del tablero.");
            }
            
        } catch (IllegalArgumentException e) {
            view.showError(e.getMessage());
        }
    }

    private void runCombatTurn() {
        view.showMessage("Turno de ataque del Jugador " + (model.isTurnPlayerOne() ? "1" : "2"));
        String inputCoordinate = view.requestInput("Ingresa la coordenada a atacar (ej. C7): ");

        try {
            Coordinate targetPosition = InputParser.parseCoordinate(inputCoordinate);
            
            // El modelo procesa el disparo y avanza el turno si fue válido
            boolean impacto = model.fireProjectile(targetPosition);
            
            if (impacto) {
                view.showMessage("\nImpacto!\n");
            } else {
                view.showMessage("\nAgua!\n");
            }
        } catch (IllegalArgumentException e) {
            view.showError(e.getMessage());
        }
    }
}
