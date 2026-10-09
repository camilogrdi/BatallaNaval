package org.batallanaval;

public interface Model {
    
    String getVersion();

    GamePhase getPhase();

    boolean isTurnPlayerOne();

    boolean placeShip(Coordinate position, Orientation strategy);

    boolean fireProjectile(Coordinate position);

    Board getBoard();

    String getSymbolsFinished(Coordinate position);

    String getSymbolsPlaying(Coordinate position);
}
