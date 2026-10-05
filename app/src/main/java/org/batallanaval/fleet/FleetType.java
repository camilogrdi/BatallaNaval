package org.batallanaval.fleet;

import java.util.List;

import org.batallanaval.ship.ShipType;

/**
 * Represents the types of fleets used in different versions of the game
 */
public enum FleetType {
    // consist of 5 basic boats
    BOAT_ONLY(List.of(
        ShipType.BOAT,
        ShipType.BOAT,
        ShipType.BOAT,
        ShipType.BOAT,
        ShipType.BOAT
    )),

    // a ship from every type
    STANDARD(List.of(
        ShipType.BOAT,
        ShipType.CRUISE,
        ShipType.SUBMARINE,
        ShipType.CAPITAL
    )),

    // 3 basic boats and 2 submarines
    CRUISE_SUB(List.of(
        ShipType.CRUISE,
        ShipType.CRUISE,
        ShipType.CRUISE,
        ShipType.SUBMARINE,
        ShipType.SUBMARINE
    ));

    public final List<ShipType> initialFleet;

    FleetType(List<ShipType> initialFleet) {
        this.initialFleet = initialFleet;
    }


}
