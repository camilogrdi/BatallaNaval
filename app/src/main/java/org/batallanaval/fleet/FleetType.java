package org.batallanaval.fleet;

import java.util.List;

import org.batallanaval.ship.ShipType;

public enum FleetType {
    BOAT_ONLY(List.of(
        ShipType.BOAT,
        ShipType.BOAT,
        ShipType.BOAT,
        ShipType.BOAT,
        ShipType.BOAT
    )),

    STANDARD(List.of(
        ShipType.BOAT,
        ShipType.CRUISE,
        ShipType.SUBMARINE,
        ShipType.CAPITAL
    )),

    BOAT_SUB(List.of(
        ShipType.BOAT,
        ShipType.BOAT,
        ShipType.BOAT,
        ShipType.SUBMARINE,
        ShipType.SUBMARINE
    ));

    public final List<ShipType> initialFleet;

    FleetType(List<ShipType> initialFleet) {
        this.initialFleet = initialFleet;
    }


}
