package org.batallanaval.fleet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.batallanaval.Coordinate;
import org.batallanaval.ship.Ship;
import org.batallanaval.ship.ShipType;

/**
 * Represents the roster of boats for each player
 */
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

    /**
     *  if a ship ocuppies a certain position, returns it
     */
    public Ship getShipAt(Coordinate position) {
        for (Ship s : ships) {
            if (s.ocuppies(position)) return s;
        }
        throw new IllegalArgumentException("No existe un barco en la posición solicitada");
    }

    /**
     *  register an attack at a certain positions
     */
    public boolean recordAttack(Coordinate position) {
        for (Ship s : this.ships) {
            if (s.ocuppies(position)) {
                s.recordHit(position);
                return true;
            }
        }
        return false;
    }

    /**
     * whether the fleet has ships without allocated positions or not
     */
    public boolean hasPendingShips() {
        for (Ship s : ships) {
            if (!s.isPlaced()) 
                return true;
        }
        return false;
    }

    /**
     * get the next ship without allocated positions on the list
     */
    public Ship getNextPendingShip() {
        for (Ship s : ships) {
            if (!s.isPlaced()) {
                return s;
            }
        }
        throw new IllegalStateException("Se intentó obtener un barco pendiente cuando ya no hay.");
    }

    /**
     * Given a set of positions, determine if any of the ships
     * on the fleet ocuppies any of the positions
     */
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

    /**
     * Given a single position, determine if any of the ships
     * on the fleet is placed on it
     */
    public boolean ocuppies(Coordinate position) {
        for (Ship s : ships) {
            if (s.ocuppies(position)) {
                return true;
            }
        }
        return false;
    }

    /**
     * determine if any of the ships on the fleet has been
     * hit on a certain position
     */
    public boolean hasHitIn(Coordinate position) {
        for (Ship s : ships) {
            if (s.damagedIn(position)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Number of ships with allocated positions
     */
    public int cantShipsSetup() {
        int cant = 0;
        
        for (Ship s : ships) {
            if (s.isPlaced()) 
                cant ++;
        }
        return cant;
    }

    /**
     * Determines if a ship from the fleet is sunk in
     * a certain position
     */
    public boolean sunkIn(Coordinate position) {
        for (Ship s : ships) {
            if (s.ocuppies(position) && s.isSunk()) {
                return true;
            }
        }
        return false;
    }

}
