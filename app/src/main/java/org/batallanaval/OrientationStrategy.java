package org.batallanaval;

import java.util.Set;

/**
 * OrientationStrategy
 */
public interface OrientationStrategy {
    Set<Coordinate> calculatePositions(Coordinate start, int size);
}
