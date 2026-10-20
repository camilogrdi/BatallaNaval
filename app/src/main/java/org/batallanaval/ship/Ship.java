package org.batallanaval.ship;

import java.util.HashSet;
import java.util.Set;

import org.batallanaval.Coordinate;
import org.batallanaval.Orientation;
import org.batallanaval.orientation.HorizontalStrategy;
import org.batallanaval.orientation.OrientationStrategy;
import org.batallanaval.orientation.VerticalStrategy;

public abstract class Ship {

    private Set<Coordinate> occupiedPositions = new HashSet<>();
    private Set<Coordinate> damagedParts = new HashSet<>();
    private OrientationStrategy orientation;

    public abstract int size();
    public abstract String piece();

    public void setOrientation(Orientation orientation) {
        this.orientation = switch (orientation) {
            case VERTICAL -> new VerticalStrategy();
            case HORIZONTAL -> new HorizontalStrategy();
            default -> throw new IllegalArgumentException("Invalid orientation in Ship");
        };
    }

    public Set<Coordinate> calculatePositions(Coordinate position) {
        return this.orientation.calculatePositions(position, this.size());
    }

    public void place(Coordinate position) {
        this.occupiedPositions = orientation.calculatePositions(position, this.size());
    }

    public Set<Coordinate> getOccupiedPositions() {
        return new HashSet<>(this.occupiedPositions);
    }

    public boolean occupies(Coordinate position) {
        return this.occupiedPositions.contains(position);
    }

    public boolean damagedIn(Coordinate position) {
        return this.damagedParts.contains(position);
    }

    public void recordHit(Coordinate position) {
        this.damagedParts.add(position);
    }

    public boolean isSunk() {
        return occupiedPositions.equals(damagedParts);
    }

    public boolean isPlaced() {
        return !occupiedPositions.isEmpty();
    }

}
