package org.batallanaval.versionFactory;

import java.util.List;

import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.ship.Ship;

public interface VersionFactory {
    
    List<Ship> createShips();

    FinishCriteria createFinishCriteria();

}
