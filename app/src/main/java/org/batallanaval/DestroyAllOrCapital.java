package org.batallanaval;

public class DestroyAllOrCapital implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        boolean capitalSunk = fleet.getShips()
            .stream()
            .filter(ship -> ship.getType() == ShipType.CAPITAL)
            .anyMatch(Ship::isSunk);

        return capitalSunk || fleet.getShips()
            .stream()
            .filter(ship -> ship.getType() != ShipType.CAPITAL)
            .allMatch(Ship::isSunk);
    }
    
}
