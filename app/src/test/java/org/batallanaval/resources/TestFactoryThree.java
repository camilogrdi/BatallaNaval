package org.batallanaval.resources;

import java.util.List;

import org.batallanaval.finishCriteria.DestroyAllOrCapital;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.ship.Capital;
import org.batallanaval.ship.Ship;
import org.batallanaval.ship.Submarine;
import org.batallanaval.versionFactory.VersionFactory;

public class TestFactoryThree implements VersionFactory {

    @Override
    public List<Ship> createShips() {
        return List.of(
            new Submarine(),
            new Submarine(),
            new Capital()
        );
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyAllOrCapital();
    }
    
}
