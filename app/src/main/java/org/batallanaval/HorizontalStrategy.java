package org.batallanaval;

import java.util.ArrayList;
import java.util.List;

public class HorizontalStrategy implements OrientationStrategy {

    @Override
    public List<Coordinate> calculatePositions(Coordinate start, int size) {
        List<Coordinate> positions = new ArrayList<>();

        int startRow = start.row();
        int startCol = start.col();

        for (int j = startCol; j < size + startCol; j ++) {
            positions.add(new Coordinate(startRow, j));
        }

        return positions;
    }
    
}
