package org.batallanaval;

import java.util.ArrayList;
import java.util.List;

public class SubmarineFleet implements Fleet {

    private List<Ship> ships;

    public SubmarineFleet() {
        for (int i = 0; i < 5; i++) {
            ships.add(new Submarine());
        }
    }

    @Override
    public List<Ship> getShips() {
        List<Ship> clone = new ArrayList<>(ships);
        return clone;
    }

    @Override
    public boolean contains(Ship ship) {
        return ships.contains(ship);
    }

    @Override
    public boolean recordAttack(Coordinate position) {
        for (Ship s : this.ships) {
            if (s.getOcuppiedPositions().contains(position)) {
                s.recordHit(position);
                return true;
            }
        }
        return false;
    }

    @Override 
    public boolean hasPendingShips() {
        for (Ship s : ships) {
            if (!s.isPlaced()) 
                return true;
        }
        return false;
    }

    @Override
    public Ship getNextPendingShip() {
        for (Ship s : ships) {
            if (!s.isPlaced()) {
                return s;
            }
        }
        return null;        // REVISAR ESTO
    }
    
}
