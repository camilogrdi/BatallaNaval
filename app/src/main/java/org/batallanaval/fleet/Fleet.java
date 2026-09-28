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
        return List.copyOf(ships);
    }

    public Ship getShipAt(Coordinate position) {
        for (Ship s : ships) {
            if (s.ocuppies(position)) return s;
        }
        throw new IllegalArgumentException("No existe un barco en la posición solicitada");
    }

    public boolean contains(Ship ship) {
        return ships.contains(ship);
    }

    public boolean recordAttack(Coordinate position) {
        for (Ship s : this.ships) {
            if (s.ocuppies(position)) {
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
        throw new IllegalStateException("Se intentó obtener un barco pendiente cuando ya no hay.");
    }

    public boolean ocuppiesAny(Set<Coordinate> positions) {
        for (Ship s : ships) {
            Set<Coordinate> shipPositions = s.getOcuppiedPositions();
            
            // false si no tienen nada en común
            boolean ocuppiesAny = !Collections.disjoint(shipPositions, positions);
            if (ocuppiesAny) {
                return true;
            }
        }
        return false;
    }

    public boolean ocuppies(Coordinate position) {
        for (Ship s : ships) {
            if (s.ocuppies(position)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasHitIn(Coordinate position) {
        for (Ship s : ships) {
            if (s.damagedIn(position)) {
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
            if (s.ocuppies(position) && s.isSunk()) {
                return true;
            }
        }
        return false;
    }

}
