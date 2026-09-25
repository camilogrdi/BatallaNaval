package org.batallanaval;

public class TestHelper {

    public static void configurarTableroDesdeString(GameModel modelo, String dibujo) {
        String[] filas = dibujo.trim().split("\n");
        int alto = filas.length;
        int ancho = filas[0].trim().split("\\s+").length;
        
        String[][] grilla = new String[alto][ancho];
        for (int y = 0; y < alto; y++) {
            grilla[y] = filas[y].trim().split("\\s+");
        }

        boolean[][] procesado = new boolean[alto][ancho];

        for (int y = 0; y < alto; y++) {
            for (int x = 0; x < ancho; x++) {
                
                if (procesado[y][x]) continue;

                String simbolo = grilla[y][x];
                
                if (simbolo.equals("--") || simbolo.equals("WW") || simbolo.equals("HH")) {
                    procesado[y][x] = true;
                    continue;
                }

                Coordinate inicio = new Coordinate(y, x);
                OrientationStrategy estrategia;

                if (x + 1 < ancho && grilla[y][x + 1].equals(simbolo)) {
                    estrategia = new HorizontalStrategy();
                    
                    int cursorX = x;
                    while (cursorX < ancho && grilla[y][cursorX].equals(simbolo)) {
                        procesado[y][cursorX] = true;
                        cursorX++;
                    }
                } 
                else if (y + 1 < alto && grilla[y + 1][x].equals(simbolo)) {
                    estrategia = new VerticalStrategy();
                    
                    int cursorY = y;
                    while (cursorY < alto && grilla[cursorY][x].equals(simbolo)) {
                        procesado[cursorY][x] = true;
                        cursorY++;
                    }
                } 
                else {
                    estrategia = new HorizontalStrategy(); // Por defecto
                    procesado[y][x] = true;
                }

                modelo.placeShip(inicio, estrategia);
            }
        }
    }

    public static String generarStringDesdeModelo(GameModel modelo) {
    StringBuilder builder = new StringBuilder();
    int alto = 10;
    int ancho = 10;
    
    for (int y = 0; y < alto; y++) {
        for (int x = 0; x < ancho; x++) {
            Coordinate coord = new Coordinate(y, x);
            
            if (modelo.missedShotIn(coord)) { // Agua impactada
                builder.append("WW");
            } else if (modelo.hitIn(coord)) { // Barco dañado
                builder.append("HH");
            } else if (modelo.playerOneShipIn(coord)) { // Barco J1 sano
                builder.append("B1");
            } else if (modelo.playerTwoShipIn(coord)) { // Barco J2 sano
                builder.append("B2");
            } else { // Agua vacía
                builder.append("--");
            }
            
            if (x < ancho - 1) {
                builder.append(" ");
            }
        }
        if (y != alto-1)
            builder.append("\n"); // Salto de línea al terminar la fila
    }
    
    return builder.toString();
}
}


