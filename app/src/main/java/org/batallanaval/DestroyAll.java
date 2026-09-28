package org.batallanaval;

public class DestroyAll implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
               .stream()
               .allMatch(s -> s.isSunk());
    }
    
}
