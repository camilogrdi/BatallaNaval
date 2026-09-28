package org.batallanaval;

public class FourthVersionBoat implements VersionFactory {

    @Override
    public Fleet createFleet() {
        return new Fleet(FleetType.BOAT_SUB);
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyBoats();
    }
    
}
