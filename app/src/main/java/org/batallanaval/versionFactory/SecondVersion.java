package org.batallanaval.versionFactory;

import org.batallanaval.finishCriteria.DestroyCapital;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.fleet.Fleet;
import org.batallanaval.fleet.FleetType;

public class SecondVersion implements VersionFactory {

    @Override
    public Fleet createFleet() {
        return new Fleet(FleetType.STANDARD);
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyCapital();
    }
    
}
