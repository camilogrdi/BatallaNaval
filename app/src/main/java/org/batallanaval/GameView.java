package org.batallanaval;

import java.util.Scanner;

public class GameView implements Observer {
    
    private final Scanner scanner;
    private final GameModel model; // referencia para consultar el estado

    public GameView(GameModel model) {
        this.scanner = new Scanner(System.in);
        this.model = model;
        
        this.model.registerObserver(this); 
    }

    // métodos de entrada

    public String requestInput(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    // métodos de salida

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showError(String error) {
        System.out.println("\n[ERROR] " + error + "\n");
    }

    public void showWelcomeMessage() {
        System.out.println("===================================");
        System.out.println("            BATALLA NAVAL          ");
        System.out.println("===================================\n");
    }

    public void showExitMessage() {
        System.out.println("\n===================================");
        System.out.println("         FIN DE LA PARTIDA         ");
        System.out.println("===================================");
        scanner.close();
    }

    @Override
    public void update() {
        drawBoard();
    }

    private void drawBoard() {
        System.out.println("\n--- ESTADO DEL TABLERO ---");
        
        // implementar
        
        System.out.println("(Renderizado de la cuadrícula pendiente de implementar...)\n");
    }
}
