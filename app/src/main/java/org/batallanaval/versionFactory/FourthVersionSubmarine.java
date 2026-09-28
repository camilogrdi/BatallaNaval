package org.batallanaval.versionFactory;

import org.batallanaval.finishCriteria.DestroySubmarines;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.fleet.Fleet;
import org.batallanaval.fleet.FleetType;

public class FourthVersionSubmarine implements VersionFactory {

    @Override
    public Fleet createFleet() {
        return new Fleet(FleetType.BOAT_SUB);
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroySubmarines();
    }
    
}
