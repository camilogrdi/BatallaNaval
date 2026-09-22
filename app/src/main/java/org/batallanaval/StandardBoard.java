package org.batallanaval;

import java.util.Set;

public class StandardBoard implements Board {

    @Override
    public int getRows() {
        return 10;
    }

    @Override
    public int getColumns() {
        return 10;
    }

    @Override
    public boolean isValidPosition(Coordinate position) {
        int row = position.row();
        int col = position.col();
        
        return (row >= 0 && row <= 9) && (col >= 0 && col <= 9);
    }

    @Override
    public boolean containsAll(Set<Coordinate> positions) {
        for (Coordinate p : positions) {
            if (!isValidPosition(p)) {
                return false;
            }
        }
        return true;
    }
    
}
