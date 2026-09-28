package org.batallanaval;

import java.util.List;

public class DestroyAllOrCapital implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        List<Ship> ships = fleet.getShips();
        int sinkCount = 0;

        for (Ship s : ships) {
            if (s.isSunk()) {
                sinkCount++;
                if (s.size() == 4) return true;
            }
        }

        if (sinkCount == ships.size() - 1) return true;

        return false;
    }
    
}
