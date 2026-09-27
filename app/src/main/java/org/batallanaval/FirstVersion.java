package org.batallanaval;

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
