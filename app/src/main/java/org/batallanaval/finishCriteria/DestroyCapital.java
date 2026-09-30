package org.batallanaval.finishCriteria;

import org.batallanaval.fleet.Fleet;
import org.batallanaval.ship.Ship;
import org.batallanaval.ship.ShipType;


/**
 * Implements the second version's finish criteria
 * The player who destroys the enemy capital ship wins
 */
public class DestroyCapital implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
            .stream()
            .filter(ship -> ship.getType() == ShipType.CAPITAL)
            .anyMatch(Ship::isSunk);
    }
    

}
