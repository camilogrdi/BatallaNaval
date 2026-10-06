package org.batallanaval.ship;

public class Submarine extends Ship {

    @Override
    public int size() {
        return 3;
    }

    @Override
    public String piece() {
        return "S";
    }
    
}
