package org.batallanaval;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Submarine implements Ship {

    private Set<Coordinate> ocuppiedPositions;
    private Set<Coordinate> damagedParts;
    private OrientationStrategy orientation;

    public Submarine(Coordinate start, OrientationStrategy orientation) {
        this.orientation = orientation;
        this.ocuppiedPositions = new HashSet<>(this.orientation.calculatePositions(start, this.size()));
        this.damagedParts = new HashSet<>();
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
    public List<Coordinate> getOcuppiedPositions() {
        return this.getOcuppiedPositions();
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
        return this.ocuppiedPositions.size() == this.damagedParts.size();
    }
    
}
