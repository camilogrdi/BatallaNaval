package org.batallanaval.finishCriteria;

import java.util.List;
import org.batallanaval.ship.Ship;

public interface FinishCriteria {
    boolean isLoser(List<Ship> fleet);
}
