package org.batallanaval;

public interface Board {
    
    int getRows();

    int getColumns();

    boolean isValidPosition(Coordinate position);

}
