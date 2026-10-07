package org.batallanaval.versionFactory;

import java.util.List;

import org.batallanaval.finishCriteria.DestroyCruises;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.ship.Cruise;
import org.batallanaval.ship.Ship;
import org.batallanaval.ship.Submarine;

public class FourthVersionFactory implements VersionFactory {

    @Override
    public List<Ship> createShips() {
        List<Ship> ships = List.of(
            new Cruise(),
            new Cruise(),
            new Cruise(),
            new Submarine(),
            new Submarine()
        );
        return ships;
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyCruises();
    }
    
}
