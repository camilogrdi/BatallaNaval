package org.batallanaval.finishCriteria;

import org.batallanaval.fleet.Fleet;
import org.batallanaval.ship.Ship;
import org.batallanaval.ship.ShipType;

public class DestroySubmarines implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
            .stream()
            .filter(ship -> ship.getType() == ShipType.SUBMARINE)
            .allMatch(Ship::isSunk);
    }
    
}
