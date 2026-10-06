package org.batallanaval.ship;

public class Boat extends Ship {

    @Override
    public int size() {
        return 1;
    }

    @Override
    public String piece() {
        return "B";
    }
    
}
