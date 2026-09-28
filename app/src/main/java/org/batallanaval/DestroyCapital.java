package org.batallanaval;

public class DestroyCapital implements FinishCriteria {

    @Override
    public boolean isLoser(Fleet fleet) {
        return fleet.getShips()
               .stream()
               .anyMatch(s -> s.size() == 4 && s.isSunk());
    }
    

}
