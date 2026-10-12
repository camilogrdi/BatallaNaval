package org.batallanaval;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

public class GameView implements Observer, View {
    
    private final Scanner scanner;
    private final PrintStream out;
    private final GameModel model; // referencia para consultar el estado

    public GameView(GameModel model) {
        this(model, System.in, System.out);
    }

    // constructor para tests
    public GameView(GameModel model, InputStream inputStream, PrintStream out) {
        this.scanner = new Scanner(inputStream);
        this.out = out;
        this.model = model;
        
        this.model.registerObserver(this); 
    }

    public String requestInput(String message) {
        out.print(message);
        return scanner.nextLine();
    }

    public void showMessage(String message) {
        out.println(message);
    }

    public void showError(String error) {
        out.println("\n[ERROR] " + error + "\n");
    }

    public void showWelcomeMessage() {
        out.println("===================================");
        out.println("            BATALLA NAVAL          ");
        out.println("===================================\n");
    }

    public void showExitMessage() {
        out.println("\n===================================");
        out.println("         FIN DE LA PARTIDA         ");
        out.println("===================================");
        scanner.close();
    }

    public void showVersionMenu() {
        out.println("\n===================================");
        out.println("         SELECCIÓN DE VERSIÓN         ");
        out.println("===================================\n");
        out.println("[1] Flotas: 4x Lancha (B)" + 
            "\n    Gana el primero en destruir todos los barcos del enemigo\n");
        out.println("[2] Flotas: 1x Lancha (B), 1x Crucero (CC), 1x Submarino (SSS), 1x Capital(AAAA)" + 
            "\n    Gana el primero en destruir el barco capital enemigo\n");
        out.println("[3] Flotas: 1x Lancha (B), 1x Crucero (CC), 1x Submarino (SSS), 1x Capital(AAAA)" + 
            "\n    Gana el primero en destruir el barco capital del enemigo, o el primero en destruir el resto de los barcos del enemigo\n" );
        out.println("[4] Flotas: 3x Crucero (CC), 2x Submarino (SSS)" + 
            "\n    Gana el primero en destruir todos los cruceros del rival\n");
    }

    public void update() {
        drawBoard();
    }

    private void drawBoard() {
        out.println("\n--- ESTADO DEL TABLERO ---");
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
                    sb.append(model.getSymbols(coord)).append(" ");
                }
                
            }
            sb.append("\n");
        }
        out.println(sb);
    }
}
