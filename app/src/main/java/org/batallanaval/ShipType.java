package org.batallanaval;

public enum ShipType {
    BOAT(1, "Barco", "B"),
    CRUISE(2, "Crucero", "C");

    public final int size;
    public final String description;
    public final String piece;

    ShipType(int size, String description, String piece) {
        this.size = size;
        this.description = description;
        this.piece = piece;
    }
}
