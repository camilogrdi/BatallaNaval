package org.batallanaval;

import java.util.List;

/**
 * OrientationStrategy
 */
public interface OrientationStrategy {
    List<Coordinate> calculatePositions(Coordinate start, int size);
}
