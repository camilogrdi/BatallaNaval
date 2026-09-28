package org.batallanaval;

public class DestroySubmarines implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
            .stream()
            .filter(ship -> ship.getType() == ShipType.SUBMARINE)
            .allMatch(Ship::isSunk);
    }
    
}
