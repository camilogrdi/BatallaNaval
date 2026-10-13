package org.batallanaval.resources;

import java.util.List;

import org.batallanaval.finishCriteria.DestroyAll;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.ship.Boat;
import org.batallanaval.ship.Ship;
import org.batallanaval.versionFactory.VersionFactory;

public class TestFactoryOne implements VersionFactory {

    @Override
    public List<Ship> createShips() {
        return List.of(new Boat(), new Boat());
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyAll();
    }
    
}
