package org.batallanaval.versionFactory;

import org.batallanaval.finishCriteria.DestroyCruises;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.fleet.Fleet;
import org.batallanaval.fleet.FleetType;

public class FourthVersion implements VersionFactory {

    @Override
    public Fleet createFleet() {
        return new Fleet(FleetType.CRUISE_SUB);
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyCruises();
    }
    
}
