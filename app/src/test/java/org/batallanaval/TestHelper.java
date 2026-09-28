package org.batallanaval;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.batallanaval.orientation.HorizontalStrategy;
import org.batallanaval.orientation.OrientationStrategy;
import org.batallanaval.orientation.VerticalStrategy;

public class TestHelper {

    static class ShipCluster {
        String simbolo;
        Coordinate origen;
        OrientationStrategy estrategia;

        public ShipCluster(String simbolo, Coordinate origen, OrientationStrategy estrategia) {
            this.simbolo = simbolo;
            this.origen = origen;
            this.estrategia = estrategia;
        }
    }

    public static void configurarTableroDesdeString(GameModel model, String docString) {
        String[] lineas = docString.trim().split("\n");
        int rows = lineas.length;
        int cols = lineas[0].trim().split("\\s+").length;
        String[][] matriz = new String[rows][cols];
        boolean[][] visitado = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            matriz[r] = lineas[r].trim().split("\\s+");
        }

        List<ShipCluster> clustersEncontrados = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                String simbolo = matriz[r][c];
                if (!simbolo.equals("--") && !simbolo.equals("WW") && !simbolo.equals("HH") && !visitado[r][c]) {
                    List<Coordinate> casilleros = new ArrayList<>();
                    explorarBarco(matriz, visitado, r, c, simbolo, casilleros);
                    clustersEncontrados.add(analizarCluster(simbolo, casilleros));
                }
            }
        }

        String[] ordenDeColocacion = {
            "B1", "B2", "B1", "B2", "B1", "B2",
            "C1", "C2",
            "S1", "S2", "S1", "S2",
            "A1", "A2"
        };

        for (String simboloEsperado : ordenDeColocacion) {
            ShipCluster cluster = extraerPrimerCluster(clustersEncontrados, simboloEsperado);
            if (cluster != null) {
                model.placeShip(cluster.origen, cluster.estrategia);
            }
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

    private static void explorarBarco(String[][] matriz, boolean[][] visitado, int r, int c, String simboloBuscado, List<Coordinate> casilleros) {
        if (r < 0 || r >= matriz.length || c < 0 || c >= matriz[0].length) return;
        if (visitado[r][c] || !matriz[r][c].equals(simboloBuscado)) return;

        visitado[r][c] = true;
        casilleros.add(new Coordinate(r, c));

        explorarBarco(matriz, visitado, r + 1, c, simboloBuscado, casilleros);
        explorarBarco(matriz, visitado, r - 1, c, simboloBuscado, casilleros);
        explorarBarco(matriz, visitado, r, c + 1, simboloBuscado, casilleros);
        explorarBarco(matriz, visitado, r, c - 1, simboloBuscado, casilleros);
    }

    private static ShipCluster analizarCluster(String simbolo, List<Coordinate> casilleros) {
        casilleros.sort(Comparator.comparingInt(Coordinate::row).thenComparingInt(Coordinate::col));
        Coordinate origen = casilleros.get(0);
        OrientationStrategy estrategia;
        
        if (casilleros.size() > 1 && casilleros.get(0).row() == casilleros.get(1).row()) {
            estrategia = new HorizontalStrategy();
        } else {
            estrategia = new VerticalStrategy();
        }
        return new ShipCluster(simbolo, origen, estrategia);
    }

    private static ShipCluster extraerPrimerCluster(List<ShipCluster> clusters, String simbolo) {
        for (int i = 0; i < clusters.size(); i++) {
            if (clusters.get(i).simbolo.equals(simbolo)) {
                return clusters.remove(i);
            }
        }
        return null;
    }
}


