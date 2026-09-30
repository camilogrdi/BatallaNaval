package org.batallanaval.finishCriteria;

import org.batallanaval.fleet.Fleet;
import org.batallanaval.ship.Ship;
import org.batallanaval.ship.ShipType;

/**
 * Implements the third version's finish criteria
 * The player who destroys the capital ship or the rest of the
 * enemy fleet wins
 */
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
