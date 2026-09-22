package org.batallanaval;

public class StandardBoard implements Board {

    @Override
    public int getRows() {
        return 10;
    }

    @Override
    public int gelColumns() {
        return 10;
    }

    @Override
    public boolean isValidPosition(Coordinate position) {
        int row = position.row();
        int col = position.col();
        
        return (row >= 0 && row <= 9) && (col >= 0 && col <= 9);
    }
    
}
