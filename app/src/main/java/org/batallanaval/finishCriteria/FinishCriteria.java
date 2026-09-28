package org.batallanaval.finishCriteria;

import org.batallanaval.fleet.Fleet;

public interface FinishCriteria {
    boolean isLoser(Fleet fleet);
}
