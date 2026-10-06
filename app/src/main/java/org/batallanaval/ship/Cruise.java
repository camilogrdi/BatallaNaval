package org.batallanaval.ship;

public class Cruise extends Ship {

    @Override
    public int size() {
        return 2;
    }

    @Override
    public String piece() {
        return "C";
    }
    
}
