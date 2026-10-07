package org.batallanaval.finishCriteria;

import java.util.List;
import org.batallanaval.ship.Ship;

/**
 * Implements the first version's finish criteria.
 * The player who destroys every enemy ship wins
 */
public class DestroyAll implements FinishCriteria {

    @Override
    public boolean isLoser(List<Ship> fleet) {
        return fleet
            .stream()
            .allMatch(Ship::isSunk);
    }
    
}
