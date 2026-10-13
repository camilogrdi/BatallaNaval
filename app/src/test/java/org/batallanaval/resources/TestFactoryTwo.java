package org.batallanaval.resources;

import java.util.List;

import org.batallanaval.finishCriteria.DestroyCapital;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.ship.Capital;
import org.batallanaval.ship.Ship;
import org.batallanaval.versionFactory.VersionFactory;

public class TestFactoryTwo implements VersionFactory {

    @Override
    public List<Ship> createShips() {
        return List.of(new Capital());
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyCapital();
    }
    
}
