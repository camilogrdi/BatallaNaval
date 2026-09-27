package org.batallanaval;

import java.util.List;

public class DestroyCapital implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        List<Ship> ships = fleet.getShips();

        for (Ship s : ships) {
            if (s.size() == 4 && s.isSunk()) {
                return true;
            } 
        }

        return false;
    }
    

}
