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

    public GameVersion selectVersion() { 
    while (true) {
        view.showVersionMenu(); 
        String input = view.requestInput("Ingresa la versión del juego deseada (ej. 1): "); 

        try { 
    
            return InputParser.parseVersion(input); 
             
        } catch (IllegalArgumentException e) { 
            view.showError(e.getMessage()); 
        } 
    }
}

    public void runSetupTurn() {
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

    public void runCombatTurn() {
        view.showMessage("Turno de ataque del Jugador " + (model.isTurnPlayerOne() ? "1" : "2"));
        String inputCoordinate = view.requestInput("Ingresa la coordenada a atacar (ej. C7): ");

        try {
            Coordinate targetPosition = InputParser.parseCoordinate(inputCoordinate);
            
            boolean impacto = model.fireProjectile(targetPosition);
            
            if (impacto) {
                view.showMessage("Impacto!\n");
            } else {
                view.showMessage("Agua!\n");
            }
        } catch (IllegalArgumentException e) {
            view.showError(e.getMessage());
        }
    }
}
