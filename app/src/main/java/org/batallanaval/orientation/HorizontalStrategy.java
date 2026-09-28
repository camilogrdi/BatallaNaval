package org.batallanaval.orientation;

import java.util.HashSet;
import java.util.Set;

import org.batallanaval.Coordinate;

public class HorizontalStrategy implements OrientationStrategy {

    @Override
    public Set<Coordinate> calculatePositions(Coordinate start, int size) {
        Set<Coordinate> positions = new HashSet<>();

        int startRow = start.row();
        int startCol = start.col();

        for (int j = startCol; j < size + startCol; j ++) {
            positions.add(new Coordinate(startRow, j));
        }

        return positions;
    }
    
}
