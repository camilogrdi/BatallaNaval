package org.batallanaval;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class BoatFleet implements Fleet {

    private List<Ship> ships;

    public BoatFleet() {
        this.ships = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            ships.add(new Boat());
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

    @Override
    public boolean ocuppiesAny(Set<Coordinate> positions) {
        for (Ship s : ships) {
            Set<Coordinate> shipPositions = s.getOcuppiedPositions();
            
            // false si no tienen nada en común
            boolean ocuppiesOne = !Collections.disjoint(shipPositions, positions);
            if (ocuppiesOne) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean ocuppies(Coordinate position) {
        for (Ship s : ships) {
            Set<Coordinate> positions = s.getOcuppiedPositions();

            boolean ocuppies = positions.contains(position);
            if (ocuppies) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean hasHit(Coordinate position) {
        for (Ship s : ships) {
            Set<Coordinate> damagedPositions = s.getDamagedPositions();

            boolean match = damagedPositions.contains(position);
            if (match) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int cantShipsSetup() {
        int cant = 0;
        
        for (Ship s : ships) {
            if (s.isPlaced()) 
                cant ++;
        }
        return cant;
    }

    @Override
    public boolean sunkIn(Coordinate position) {
        for (Ship s : ships) {
            if (s.getOcuppiedPositions().contains(position)) {
                if (s.getDamagedPositions().size() == s.size()) {
                    return true;
                }
            }
        }
        return false;
    }
    
}
