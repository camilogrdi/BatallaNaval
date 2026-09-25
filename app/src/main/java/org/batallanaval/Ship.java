package org.batallanaval;

import java.util.Set;

public interface Ship {
    int size();
    
    String description();
    
    String piece();
    
    Set<Coordinate> getOcuppiedPositions();

    Set<Coordinate> getDamagedPositions();

    void setPositions(Set<Coordinate> positions);

    boolean recordHit(Coordinate position);

    boolean isSunk();

    boolean isPlaced();
}
