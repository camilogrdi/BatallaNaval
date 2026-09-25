package org.batallanaval;

import java.util.HashSet;
import java.util.Set;

public class Boat implements Ship {

    private Set<Coordinate> ocuppiedPositions;
    private Set<Coordinate> damagedParts;

    public Boat() {
        this.ocuppiedPositions = new HashSet<>();
        this.damagedParts = new HashSet<>();
    }

    @Override
    public void setPositions(Set<Coordinate> positions) {
        this.ocuppiedPositions = positions;
    }

    @Override
    public int size() {
        return 1;
    }

    @Override
    public String description() {
        return "Submarino";
    }

    @Override
    public String piece() {
        return "S1";
    }

    @Override
    public Set<Coordinate> getOcuppiedPositions() {
        return this.ocuppiedPositions;
    }

    @Override
    public boolean recordHit(Coordinate position) {
        if (this.ocuppiedPositions.contains(position)) {
            this.damagedParts.add(position);
            return true;
        }
        return false;
    }

    @Override
    public boolean isSunk() {
        return ocuppiedPositions.size() == damagedParts.size();
    }

    @Override 
    public boolean isPlaced() {
        return !ocuppiedPositions.isEmpty();
    }

    @Override
    public Set<Coordinate> getDamagedPositions() {
        return this.damagedParts;    
    }
    
}
