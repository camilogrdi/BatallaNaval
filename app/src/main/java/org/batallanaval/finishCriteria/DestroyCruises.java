package org.batallanaval.finishCriteria;

import java.util.List;
import org.batallanaval.ship.Cruise;
import org.batallanaval.ship.Ship;

/**
 * Implements one of the fourth version's finish criterias
 * The player who destroys every enemy Cruise wins
 */
public class DestroyCruises implements FinishCriteria {

    @Override
    public boolean isLoser(List<Ship> fleet) {
        return fleet
            .stream()
            .filter(ship -> ship instanceof Cruise)
            .allMatch(Ship::isSunk);
    }
    
}
