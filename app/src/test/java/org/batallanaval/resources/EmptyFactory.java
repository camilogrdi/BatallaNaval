package org.batallanaval.resources;

import java.util.ArrayList;
import java.util.List;

import org.batallanaval.finishCriteria.DestroyCapital;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.ship.Ship;
import org.batallanaval.versionFactory.VersionFactory;

public class EmptyFactory implements VersionFactory {

    @Override
    public List<Ship> createShips() {
        return new ArrayList<>();
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyCapital();
    }
    
}
