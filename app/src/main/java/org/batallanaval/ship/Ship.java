package org.batallanaval.ship;

import java.util.HashSet;
import java.util.Set;

import org.batallanaval.Coordinate;

public class Ship {

    private ShipType type;
    private Set<Coordinate> ocuppiedPositions = new HashSet<>();
    private Set<Coordinate> damagedParts = new HashSet<>();

    public Ship(ShipType type) {
        this.type = type;
    }

    public int size() { return type.size; }
    public String description() { return type.description; }
    public String piece() { return type.piece; }
    public ShipType getType() { return this.type; }

    public void setPositions(Set<Coordinate> positions) {
        this.ocuppiedPositions = positions;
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
        return ocuppiedPositions.size() == damagedParts.size();
    }

    public boolean isPlaced() {
        return !ocuppiedPositions.isEmpty();
    }

}
