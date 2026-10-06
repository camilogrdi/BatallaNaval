package org.batallanaval.ship;

import java.util.HashSet;
import java.util.Set;

import org.batallanaval.Coordinate;
import org.batallanaval.orientation.OrientationStrategy;

public abstract class Ship {

    private Set<Coordinate> ocuppiedPositions = new HashSet<>();
    private Set<Coordinate> damagedParts = new HashSet<>();
    private OrientationStrategy orientation;

    public abstract int size();
    public abstract String piece();

    public void setOrientation(OrientationStrategy orientation) {
        this.orientation = orientation;
    }

    public void place(Coordinate position) {
        this.ocuppiedPositions = orientation.calculatePositions(position, this.size());
    }

    public Set<Coordinate> getOcuppiedPositions() {
        return new HashSet<>(this.ocuppiedPositions);
    }

    public boolean ocuppies(Coordinate position) {
        return this.ocuppiedPositions.contains(position);
    }

    public boolean damagedIn(Coordinate position) {
        return this.damagedParts.contains(position);
    }

    public void recordHit(Coordinate position) {
        this.damagedParts.add(position);
    }

    public boolean isSunk() {
        return ocuppiedPositions.equals(damagedParts);
    }

    public boolean isPlaced() {
        return !ocuppiedPositions.isEmpty();
    }

}
