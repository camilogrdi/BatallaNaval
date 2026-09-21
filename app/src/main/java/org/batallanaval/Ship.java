package org.batallanaval;

import java.util.List;

public interface Ship {
    int size();
    String description();
    String piece();
    List<Coordinate> getOcuppiedPositions();

    boolean recordHit(Coordinate position);

    boolean isSunk();
}
