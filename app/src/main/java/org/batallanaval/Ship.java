package org.batallanaval;

import java.util.Set;

public interface Ship {
    int size();
    String description();
    String piece();
    Set<Coordinate> getOcuppiedPositions();

    void setPositions(Coordinate start, OrientationStrategy orientation);

    boolean recordHit(Coordinate position);

    boolean isSunk();

    boolean isPlaced();
}
