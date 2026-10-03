package org.batallanaval;

import org.batallanaval.orientation.HorizontalStrategy;
import org.batallanaval.orientation.OrientationStrategy;
import org.batallanaval.orientation.VerticalStrategy;

public class InputParser {

    public static GameVersion parseVersion(String input) {
        if (input == null || input.trim().isEmpty() || input.length() > 2) {
            throw new IllegalArgumentException("Formato inválido");
        }

        String cleanInput = input.trim().toUpperCase();
        char number = cleanInput.charAt(0);

        if (cleanInput.length() >= 2) {
            char secondNumber = cleanInput.charAt(1);

            if (number == '4') {
                if (secondNumber != 'A' || secondNumber != 'B') {
                    throw new IllegalArgumentException("La versión solicitada no está disponible.");
                }

                if (secondNumber == 'A') {
                    return GameVersion.FOUR_I;
                } else if (secondNumber == 'B') {
                    return GameVersion.FOUR_II;
                }
            }

            
        }
        
        if (number == '1') {
            return GameVersion.ONE;
        } else if (number == '2') {
            return GameVersion.TWO;
        } else if (number == '3') {
            return GameVersion.THREE;
        } else {
            throw new IllegalArgumentException("Versión no disponible.");
        }
    }
    
    public static Coordinate parseCoordinate(String input) {
        if (input == null || input.length() < 2 || input.length() > 3) {
            throw new IllegalArgumentException("Formato inválido. Usa Letra+Número (ej: A5).");
        }

        String inputUpper = input.toUpperCase();
        char rowChar = inputUpper.charAt(0);
        
        if (rowChar < 'A' || rowChar > 'J') {
            throw new IllegalArgumentException("La fila debe ser una letra entre A y J.");
        }

        try {
            // 'A' = 65
            int row = rowChar - 'A'; 
            
            int col = Integer.parseInt(inputUpper.substring(1)) - 1;
            
            if (col < 0 || col > 9) {
                throw new IllegalArgumentException("La columna debe ser un número entre 1 y 10.");
            }

            return new Coordinate(row, col);
            
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El formato numérico es incorrecto.");
        }
    }

    public static OrientationStrategy parseOrientation(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("La orientación no puede estar vacía.");
        }
        
        String cleanInput = input.trim().toUpperCase();
        if (cleanInput.equals("H")) {
            return new HorizontalStrategy();
        } else if (cleanInput.equals("V")) {
            return new VerticalStrategy();
        } else {
            throw new IllegalArgumentException("Orientación inválida. Ingresa 'H' o 'V'.");
        }
    }
}
