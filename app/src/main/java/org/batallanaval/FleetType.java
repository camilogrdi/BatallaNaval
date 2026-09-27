package org.batallanaval;

import java.util.List;

public enum FleetType {
    BOAT_ONLY(List.of(
        ShipType.BOAT,
        ShipType.BOAT,
        ShipType.BOAT,
        ShipType.BOAT,
        ShipType.BOAT
    ));

    public final List<ShipType> initialFleet;

    FleetType(List<ShipType> initialFleet) {
        this.initialFleet = initialFleet;
    }


}
