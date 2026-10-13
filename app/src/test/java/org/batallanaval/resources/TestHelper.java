package org.batallanaval.resources;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.batallanaval.Coordinate;
import org.batallanaval.GameModel;
import org.batallanaval.Orientation;

public class TestHelper {

    public static void configurarTableroDesdeString(GameModel model, String docString) {
        Set<Coordinate> p1Coords = new HashSet<>();
        Set<Coordinate> p2Coords = new HashSet<>();
        boolean turn = false;
        
        String[] rows = docString.trim().split("\n");
        
        for (int r = 0; r < rows.length; r++) {
            String[] cells = rows[r].trim().split("\\s+");

            for (int c = 0; c < cells.length; c++) {
                String cell = cells[c];
                if (!cell.equals("--")) {
                    int shipSize = model.sizeNextShip();
                    Coordinate coord = new Coordinate(r, c);
                    model.placeShip(coord, Orientation.HORIZONTAL);
                    
                    if (turn) {
                        for (int cc = c; cc < c + shipSize; cc++) {
                            p1Coords.add(new Coordinate(r, cc));
                        }
                    } else {
                        for (int cc = c; cc < c + shipSize; cc++) {
                            p2Coords.add(new Coordinate(r, cc));
                        }
                    }

                    turn = !turn;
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
                if (cell.equals("XX")) {
                    Coordinate x = new Coordinate(r, c);
                    if (p1Coords.contains(x)) {
                        shotsP1.add(x);
                    } else if (p2Coords.contains(x)){
                        shotsP2.add(x);
                    }
                } else if (cell.equals("HH")) {
                    Coordinate h = new Coordinate(r, c);
                    if (p1Coords.contains(h)) {
                        shotsP1.add(h);
                    } else if (p2Coords.contains(h)){
                        shotsP2.add(h);
                    }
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
                String symbol = model.getSymbols(new Coordinate(r, c));
                sb.append(symbol);
                if (c != cols-1) 
                    sb.append(" ");
            }

            if (r != rows-1) sb.append("\n");
        }

        return sb.toString();
    }

}


