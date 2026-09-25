package org.batallanaval;

import java.util.List;
import java.util.Set;

public interface Fleet {
    List<Ship> getShips();

    boolean contains(Ship ship);

    boolean ocuppies(Coordinate position);

    boolean ocuppiesAny(Set<Coordinate> positions);

    boolean recordAttack(Coordinate position);

    boolean hasHit(Coordinate position);

    boolean hasPendingShips();

    Ship getNextPendingShip();

    int cantShipsSetup();

    boolean sunkIn(Coordinate position);
}
