package org.batallanaval.versionFactory;

import java.util.List;

import org.batallanaval.finishCriteria.DestroyAllOrCapital;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.ship.Boat;
import org.batallanaval.ship.Capital;
import org.batallanaval.ship.Cruise;
import org.batallanaval.ship.Ship;
import org.batallanaval.ship.Submarine;

public class ThirdVersionFactory implements VersionFactory {

    @Override
    public List<Ship> createShips() {
        List<Ship> ships = List.of(
            new Boat(),
            new Cruise(),
            new Submarine(),
            new Capital()
        );
        return ships;
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyAllOrCapital();
    }
    
}
