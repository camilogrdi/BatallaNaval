package org.batallanaval.finishCriteria;

import org.batallanaval.Ship;
import org.batallanaval.fleet.Fleet;

public class DestroyAll implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
            .stream()
            .allMatch(Ship::isSunk);
    }
    
}
