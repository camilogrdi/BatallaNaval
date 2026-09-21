package org.batallanaval;

import java.util.List;

public interface Ship {
    int size();
    String description();
    String piece();
    List<Coordinate> getOcuppiedPositions();

    void setPositions(Coordinate start, OrientationStrategy orientation);

    boolean recordHit(Coordinate position);

    boolean isSunk();

    boolean isPlaced();
}
