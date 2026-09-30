package org.batallanaval.finishCriteria;

import org.batallanaval.fleet.Fleet;
import org.batallanaval.ship.Ship;

/**
 * Implements the first version's finish criteria.
 * The player who destroys every enemy ship wins
 */
public class DestroyAll implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
            .stream()
            .allMatch(Ship::isSunk);
    }
    
}
