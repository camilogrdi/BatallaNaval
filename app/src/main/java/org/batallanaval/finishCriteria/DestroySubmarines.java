package org.batallanaval.finishCriteria;

import org.batallanaval.fleet.Fleet;
import org.batallanaval.ship.Ship;
import org.batallanaval.ship.ShipType;

/**
 * Implements one of the fourth version's finish criterias
 * The player who destroys every enemy Submarine wins
 */
public class DestroySubmarines implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
            .stream()
            .filter(ship -> ship.getType() == ShipType.SUBMARINE)
            .allMatch(Ship::isSunk);
    }
    
}
