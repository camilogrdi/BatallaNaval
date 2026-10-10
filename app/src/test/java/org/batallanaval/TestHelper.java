package org.batallanaval;

import java.util.ArrayList;
import java.util.List;

public class TestHelper {

    public static void configurarTableroDesdeString(GameModel model, String docString) {
        String[] rows = docString.trim().split("\n");
        
        for (int r = 0; r < rows.length; r++) {
            String[] cells = rows[r].trim().split("\\s+");

            for (int c = 0; c < cells.length; c++) {
                String cell = cells[c];
                if (!cell.equals("--")) {
                    int shipSize = model.sizeNextShip();
                    model.placeShip(new Coordinate(r, c), Orientation.HORIZONTAL);
                    c += shipSize-1;
                }
            }
        }

        List<Coordinate> shotsP1 = new ArrayList<>();
        List<Coordinate> shotsP2 = new ArrayList<>();

        for (int r = 0; r < rows.length; r++) {
            String[] cells = rows[r].trim().split("\\s+");

            for (int c = 0; c < cells.length; c++) {
                String cell = cells[c];
                if (cell.equals("X1")) {
                    shotsP1.add(new Coordinate(r, c));
                } else if (cell.equals("X2")) {
                    shotsP2.add(new Coordinate(r, c));
                }
            }
        }

        for (Coordinate c : shotsP1) {
            model.fireProjectile(c);
            if (!shotsP2.isEmpty()) {
                model.fireProjectile(shotsP2.remove(0));
            }
        }
    }

    public static String generarStringDesdeModelo(GameModel model) {
        StringBuilder sb = new StringBuilder();
        int rows = model.getBoard().getRows();
        int cols = model.getBoard().getColumns();

        for (int r = 0; r < rows; r++) {

            for (int c = 0; c < cols; c++) {
                String symbol = model.getSymbolsFinished(new Coordinate(r, c));
                sb.append(symbol);
                if (c != cols-1) 
                    sb.append(" ");
            }

            if (r != rows-1) sb.append("\n");
        }

        return sb.toString();
    }

}


