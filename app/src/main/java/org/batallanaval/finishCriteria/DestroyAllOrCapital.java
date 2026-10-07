package org.batallanaval.finishCriteria;

import java.util.List;
import org.batallanaval.ship.Capital;
import org.batallanaval.ship.Ship;

/**
 * Implements the third version's finish criteria
 * The player who destroys the capital ship or the rest of the
 * enemy fleet wins
 */
public class DestroyAllOrCapital implements FinishCriteria {

    @Override
    public boolean isLoser(List<Ship> fleet) {
        boolean capitalSunk = fleet
            .stream()
            .filter(ship -> ship instanceof Capital)
            .anyMatch(Ship::isSunk);

        return capitalSunk || fleet
            .stream()
            .filter(ship -> !(ship instanceof Capital))
            .allMatch(Ship::isSunk);
    }
    
}
