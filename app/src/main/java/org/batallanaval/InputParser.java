package org.batallanaval;

public class InputParser {

    public static String parseVersion(String input) {
        if (input == null || input.length() > 2) {
            throw new IllegalArgumentException("Formato inválido");
        }

        String cleanInput = input.trim().toUpperCase();

        switch (cleanInput) {
            case "1":
                return "ONE";
            case "2":
                return "TWO";
            case "3":
                return "THREE";
            case "4":
                return "FOUR";
            default:
                throw new IllegalArgumentException("[ERROR] Versión no disponible.");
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

    public static Orientation parseOrientation(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("La orientación no puede estar vacía.");
        }
        
        String cleanInput = input.trim().toUpperCase();
        
        switch (cleanInput) {
            case "H":
                return Orientation.HORIZONTAL;
            case "V":
                return Orientation.VERTICAL;
            default:
                throw new IllegalArgumentException("Orientación inválida. Ingresa 'H' o 'V'.");
        }
    }
}
