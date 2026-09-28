package org.batallanaval;

public class DestroyCapital implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
            .stream()
            .filter(ship -> ship.getType() == ShipType.CAPITAL)
            .anyMatch(Ship::isSunk);
    }
    

}
