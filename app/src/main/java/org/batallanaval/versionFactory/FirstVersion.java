package org.batallanaval.versionFactory;

import org.batallanaval.finishCriteria.DestroyAll;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.fleet.Fleet;
import org.batallanaval.fleet.FleetType;

public class FirstVersion implements VersionFactory {

    @Override
    public Fleet createFleet() {
        return new Fleet(FleetType.BOAT_ONLY);
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyAll();
    }
    
}
