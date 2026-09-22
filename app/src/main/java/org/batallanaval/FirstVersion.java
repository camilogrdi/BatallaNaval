package org.batallanaval;

public class FirstVersion implements VersionFactory {

    @Override
    public Fleet createFleet() {
        return new SubmarineFleet();
    }

    @Override
    public FinishCriteria createFinishCriteria() {
        return new DestroyAll();
    }
    
}
