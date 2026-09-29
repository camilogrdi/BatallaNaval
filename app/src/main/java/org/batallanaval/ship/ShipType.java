package org.batallanaval.ship;

public enum ShipType {
    BOAT(1, "Lancha", "B"),
    CRUISE(2, "Crucero", "C"),
    SUBMARINE(3, "Submarino", "S"),
    CAPITAL(4, "Capital", "A");

    public final int size;
    public final String description;
    public final String piece;

    ShipType(int size, String description, String piece) {
        this.size = size;
        this.description = description;
        this.piece = piece;
    }
}
