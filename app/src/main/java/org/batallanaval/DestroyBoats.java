package org.batallanaval;


public class DestroyBoats implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
            .stream()
            .filter(ship -> ship.getType() == ShipType.BOAT)
            .allMatch(Ship::isSunk);
    }
    
}
