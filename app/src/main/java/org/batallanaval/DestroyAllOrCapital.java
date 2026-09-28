package org.batallanaval;

public class DestroyAllOrCapital implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        boolean capitalSunk = fleet.getShips().stream()
            .anyMatch(s -> s.size() == 4 && s.isSunk());

        return capitalSunk || fleet.getShips().stream()
            .filter(s -> s.size() != 4)
            .allMatch(Ship::isSunk);
    }
    
}
