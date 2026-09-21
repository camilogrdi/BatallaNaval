package org.batallanaval;

import java.util.List;

public interface Fleet {
    List<Ship> getShips();

    boolean contains(Ship ship);

    boolean recordAttack(Coordinate position);

    boolean hasPendingShips();

    Ship getNextPendingShip();
}
