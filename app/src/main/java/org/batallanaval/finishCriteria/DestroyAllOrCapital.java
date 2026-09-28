package org.batallanaval.finishCriteria;

import org.batallanaval.fleet.Fleet;
import org.batallanaval.ship.Ship;
import org.batallanaval.ship.ShipType;

public class DestroyAllOrCapital implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        boolean capitalSunk = fleet.getShips()
            .stream()
            .filter(ship -> ship.getType() == ShipType.CAPITAL)
            .anyMatch(Ship::isSunk);

        return capitalSunk || fleet.getShips()
            .stream()
            .filter(ship -> ship.getType() != ShipType.CAPITAL)
            .allMatch(Ship::isSunk);
    }
    
}
