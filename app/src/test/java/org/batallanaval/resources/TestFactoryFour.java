package org.batallanaval.resources;

import java.util.List;

import org.batallanaval.finishCriteria.DestroyCruises;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.ship.Cruise;
import org.batallanaval.ship.Ship;
import org.batallanaval.ship.Submarine;
import org.batallanaval.versionFactory.VersionFactory;

public class TestFactoryFour implements VersionFactory {

    @Override
    public List<Ship> createShips() {
        return List.of(new Cruise(), new Submarine());
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyCruises();
    }

}
