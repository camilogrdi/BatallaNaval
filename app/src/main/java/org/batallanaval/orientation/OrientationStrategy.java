package org.batallanaval.orientation;

import java.util.Set;

import org.batallanaval.Coordinate;

/**
 * OrientationStrategy
 */
public interface OrientationStrategy {
    Set<Coordinate> calculatePositions(Coordinate start, int size);
}
