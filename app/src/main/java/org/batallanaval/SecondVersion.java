package org.batallanaval;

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
