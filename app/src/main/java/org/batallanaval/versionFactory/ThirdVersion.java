package org.batallanaval.versionFactory;

import org.batallanaval.finishCriteria.DestroyAllOrCapital;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.fleet.Fleet;
import org.batallanaval.fleet.FleetType;

public class ThirdVersion implements VersionFactory {

    @Override
    public Fleet createFleet() {
        return new Fleet(FleetType.STANDARD);
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyAllOrCapital();
    }
    
}
