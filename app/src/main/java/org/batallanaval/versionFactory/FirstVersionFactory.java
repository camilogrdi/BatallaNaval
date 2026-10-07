package org.batallanaval.versionFactory;

import java.util.List;

import org.batallanaval.finishCriteria.DestroyAll;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.ship.Boat;
import org.batallanaval.ship.Ship;

public class FirstVersionFactory implements VersionFactory {

    @Override
    public List<Ship> createShips() {
        List<Ship> ships = List.of(
            new Boat(), 
            new Boat(), 
            new Boat(), 
            new Boat(), 
            new Boat()
        );
        return ships;
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyAll();
    }
    
}
