package org.batallanaval;

import java.io.InputStream;
import java.util.Scanner;

public class GameView implements Observer {
    
    private final Scanner scanner;
    private final GameModel model; // referencia para consultar el estado

    public GameView(GameModel model) {
        this(model, System.in);
    }

    // constructor para tests
    public GameView(GameModel model, InputStream inputStream) {
        this.scanner = new Scanner(inputStream);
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

    public void showVersionMenu() {
        System.out.println("\n===================================");
        System.out.println("         SELECCIÓN DE VERSIÓN         ");
        System.out.println("===================================\n");
        System.out.println("[1] Flotas: 4x Lancha (B)" + 
            "\n    Gana el primero en destruir todos los barcos del enemigo\n");
        System.out.println("[2] Flotas: 1x Lancha (B), 1x Crucero (CC), 1x Submarino (SSS), 1x Capital(AAAA)" + 
            "\n    Gana el primero en destruir el barco capital enemigo\n");
        System.out.println("[3] Flotas: 1x Lancha (B), 1x Crucero (CC), 1x Submarino (SSS), 1x Capital(AAAA)" + 
            "\n    Gana el primero en destruir el barco capital del enemigo, o el primero en destruir el resto de los barcos del enemigo\n" );
        System.out.println("[4A] Flotas: 3x Lancha (B), 2x Submarino (SSS)" + 
            "\n    Gana el primero en destruir todas las lanchas del rival\n");
        System.out.println("[4B] Flotas: 3x Lancha (B), 2x Submarino (SSS)" + 
            "\n    Gana el primero en destruir todos los submarinos del rival\n");
    }

    @Override
    public void update() {
        drawBoard();
    }

    private void drawBoard() {
        System.out.println("\n--- ESTADO DEL TABLERO ---");
        StringBuilder sb = new StringBuilder();

        int rows = model.getBoard().getRows();
        int cols = model.getBoard().getColumns();

        int rowChar = 65;

        for (int row = 0; row <= rows; row++) {
            for (int col = 0; col <= cols; col++) {
                if (row == 0 && col == 0) {
                    sb.append("  ");
                } else if (col == 0) {
                    sb.append((char) rowChar + "  ");
                    rowChar++;
                } else if (row == 0) {
                    sb.append(String.format("%2d ", col));
                } else {
                    Coordinate coord = new Coordinate(row - 1, col - 1);
                    if (model.getPhase() == GamePhase.FINISHED) {
                        sb.append(model.getSymbolsFinished(coord)).append(" ");
                    } else {
                        sb.append(model.getSymbolsPlaying(coord)).append(" ");
                    }
                }
                
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }
}
