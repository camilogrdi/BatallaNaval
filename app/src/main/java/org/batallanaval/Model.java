package org.batallanaval;

public interface Model {
    
    GamePhase getPhase();

    boolean isTurnPlayerOne();

    boolean placeShip(Coordinate position, Orientation strategy);

    boolean fireProjectile(Coordinate position);

    Board getBoard();

    String getSymbols(Coordinate position);

}
