package org.batallanaval;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Submarine implements Ship {

    private Set<Coordinate> ocuppiedPositions;
    private Set<Coordinate> damagedParts;

    public Submarine() {
        this.ocuppiedPositions = new HashSet<>();
        this.damagedParts = new HashSet<>();
    }

    @Override
    public void setPositions(Coordinate start, OrientationStrategy orientation) {
        this.ocuppiedPositions.addAll(orientation.calculatePositions(start, this.size()));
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
        return ocuppiedPositions.size() == damagedParts.size();
    }

    @Override 
    public boolean isPlaced() {
        return !ocuppiedPositions.isEmpty();
    }
    
}
