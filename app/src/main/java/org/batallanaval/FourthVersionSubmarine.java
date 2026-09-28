package org.batallanaval;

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
