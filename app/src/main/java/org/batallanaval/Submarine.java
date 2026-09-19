package org.batallanaval;

import java.util.ArrayList;
import java.util.List;

public class Submarine implements Ship {

    private OrientationStrategy orientation;

    void setOrientation(OrientationStrategy o) {
        this.orientation = o;
    }

    OrientationStrategy getOrientation() {
        return this.orientation;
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
    public List<Coordinate> getOcuppiedPositions(Coordinate start, int size) {
        List<Coordinate> positions = new ArrayList<>();
        positions.add(start);
        return positions;
    }
    
}
