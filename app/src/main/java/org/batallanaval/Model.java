package org.batallanaval;

public interface Model {
    
    GamePhase getPhase();

    boolean isTurnPlayerOne();

    boolean placeShip(Coordinate position, Orientation strategy);

    boolean fireProjectile(Coordinate position);

    String getSymbols(Coordinate position);

}
