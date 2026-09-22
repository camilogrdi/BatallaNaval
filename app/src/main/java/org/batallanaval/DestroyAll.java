package org.batallanaval;

import java.util.List;

public class DestroyAll implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        boolean loser = false;

        List<Ship> ships = fleet.getShips();
    
        int sinkCount = 0;
        for (Ship s : ships) {
            if (s.isSunk()) {
                sinkCount++;
            }
        }
        if (sinkCount == ships.size()) loser = true;

        return loser;
    }
    
}
