package org.batallanaval;

/**
 * Coordinate
 */
public record Coordinate(int row, int col) {

    @Override 
    public String toString() {
        return "(" + this.row + ", " + this.col + ")";
    }

}
