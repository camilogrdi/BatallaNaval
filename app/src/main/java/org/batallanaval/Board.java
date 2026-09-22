package org.batallanaval;

import java.util.Set;

public interface Board {
    
    int getRows();

    int getColumns();

    boolean isValidPosition(Coordinate position);

    boolean containsAll(Set<Coordinate> positions);

}
