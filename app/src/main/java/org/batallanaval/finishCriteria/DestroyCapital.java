package org.batallanaval.finishCriteria;

import java.util.List;
import org.batallanaval.ship.Capital;
import org.batallanaval.ship.Ship;

/**
 * Implements the second version's finish criteria
 * The player who destroys the enemy capital ship wins
 */
public class DestroyCapital implements FinishCriteria {

    @Override
    public boolean isLoser(List<Ship> fleet) {
        return fleet
            .stream()
            .filter(ship -> ship instanceof Capital)
            .allMatch(Ship::isSunk);
    }
    

}
