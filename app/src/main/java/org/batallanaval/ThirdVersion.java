package org.batallanaval;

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
