package org.batallanaval;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestHelper {

    public static void configurarTableroDesdeString(GameModel model, String docString) {
        Map<String, List<Coordinate>> barcosEncontrados = new HashMap<>();
        String[] lineas = docString.trim().split("\n");

        for (int row = 0; row < lineas.length; row++) {
            String[] celdas = lineas[row].trim().split("\\s+"); 
            for (int col = 0; col < celdas.length; col++) {
                String simbolo = celdas[col];
                if (!simbolo.equals("--") && !simbolo.equals("WW") && !simbolo.equals("HH")) {
                    barcosEncontrados.putIfAbsent(simbolo, new ArrayList<>());
                    barcosEncontrados.get(simbolo).add(new Coordinate(row, col));
                }
            }
        }

        String[] ordenDeColocacion = {
            "B1", "B2", 
            "C1", "C2", 
            "S1", "S2", 
            "A1", "A2"
        };

        for (String simbolo : ordenDeColocacion) {
            if (!barcosEncontrados.containsKey(simbolo)) {
                continue; 
            }

            List<Coordinate> coords = barcosEncontrados.get(simbolo);

            coords.sort(Comparator.comparingInt(Coordinate::row)
                                .thenComparingInt(Coordinate::col));
            Coordinate origen = coords.get(0);

            OrientationStrategy estrategia;
            if (coords.size() > 1 && coords.get(0).row() == coords.get(1).row()) {
                estrategia = new HorizontalStrategy();
            } else {
                estrategia = new VerticalStrategy(); 
            }

            model.placeShip(origen, estrategia); 
        }
    }

    public static String generarStringDesdeModelo(GameModel model) {
        StringBuilder sb = new StringBuilder();
        int boardSize = 10;

        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                Coordinate actual = new Coordinate(row, col);

                if (model.missedShotIn(actual)) {
                    sb.append("WW ");
                } else if (model.sunkIn(actual)) {
                    sb.append("HH ");
                } else if (model.isOccupied(actual)) {
                    String simbolo = model.getShipSymbolAt(actual); 
                    sb.append(simbolo).append(" ");
                } else {
                    sb.append("-- ");
                }
            }
            sb.setLength(sb.length() - 1);
            sb.append("\n");
        }
        return sb.toString().trim();
    }
}


