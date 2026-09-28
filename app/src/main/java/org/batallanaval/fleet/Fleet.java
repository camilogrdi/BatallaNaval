package org.batallanaval.fleet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.batallanaval.Coordinate;
import org.batallanaval.ship.Ship;
import org.batallanaval.ship.ShipType;

public class Fleet {
    
    private List<Ship> ships = new ArrayList<>();

    public Fleet(FleetType type) {
        for (ShipType st : type.initialFleet) {
            ships.add(new Ship(st));
        }
    }

    public List<Ship> getShips() {
        List<Ship> clone = new ArrayList<>(ships);
        return clone;
    }

    public boolean contains(Ship ship) {
        return ships.contains(ship);
    }

    public boolean recordAttack(Coordinate position) {
        for (Ship s : this.ships) {
            if (s.getOcuppiedPositions().contains(position)) {
                s.recordHit(position);
                return true;
            }
        }
        return false;
    }

    public boolean hasPendingShips() {
        for (Ship s : ships) {
            if (!s.isPlaced()) 
                return true;
        }
        return false;
    }

    public Ship getNextPendingShip() {
        for (Ship s : ships) {
            if (!s.isPlaced()) {
                return s;
            }
        }
        return null;
    }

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

    public int cantShipsSetup() {
        int cant = 0;
        
        for (Ship s : ships) {
            if (s.isPlaced()) 
                cant ++;
        }
        return cant;
    }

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
