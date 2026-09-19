package org.batallanaval;

import java.util.List;

public class SubmarineFleet implements Fleet {

    private List<Ship> ships;

    public SubmarineFleet() {
        for (int i = 0; i < 5; i++) {
            ships.add(new Submarine());
        }
    }

    @Override
    public List<Ship> getShips() {
        return ships;
    }
    
}
