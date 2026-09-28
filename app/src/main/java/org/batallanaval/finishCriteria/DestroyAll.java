package org.batallanaval.finishCriteria;

import org.batallanaval.fleet.Fleet;
import org.batallanaval.ship.Ship;

public class DestroyAll implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
            .stream()
            .allMatch(Ship::isSunk);
    }
    
}
