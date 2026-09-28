package org.batallanaval.finishCriteria;

import org.batallanaval.Ship;
import org.batallanaval.ShipType;
import org.batallanaval.fleet.Fleet;

public class DestroySubmarines implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
            .stream()
            .filter(ship -> ship.getType() == ShipType.SUBMARINE)
            .allMatch(Ship::isSunk);
    }
    
}
