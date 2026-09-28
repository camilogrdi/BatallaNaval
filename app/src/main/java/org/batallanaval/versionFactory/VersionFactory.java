package org.batallanaval.versionFactory;

import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.fleet.Fleet;

public interface VersionFactory {
    
    Fleet createFleet();

    FinishCriteria createFinishCriteria();

}
