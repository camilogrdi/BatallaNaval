package org.batallanaval;

import java.util.ArrayList;
import java.util.List;

public class VerticalStrategy implements OrientationStrategy {

    @Override
    public List<Coordinate> calculatePositions(Coordinate start, int size) {
        List<Coordinate> positions = new ArrayList<>();
        
        int startRow = start.row();
        int startCol = start.col();

        for (int i = startRow; i < size + startRow; i++) {
            positions.add(new Coordinate(i, startCol));
        }

        return positions;
    }
    
}
