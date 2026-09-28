package org.batallanaval.orientation;

import java.util.HashSet;
import java.util.Set;

import org.batallanaval.Coordinate;

public class VerticalStrategy implements OrientationStrategy {

    @Override
    public Set<Coordinate> calculatePositions(Coordinate start, int size) {
        Set<Coordinate> positions = new HashSet<>();
        
        int startRow = start.row();
        int startCol = start.col();

        for (int i = startRow; i < size + startRow; i++) {
            positions.add(new Coordinate(i, startCol));
        }

        return positions;
    }
    
}
