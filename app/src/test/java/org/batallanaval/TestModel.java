package org.batallanaval;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.batallanaval.orientation.HorizontalStrategy;
import org.batallanaval.orientation.OrientationStrategy;
import org.batallanaval.orientation.VerticalStrategy;

public class TestModel implements Model {
    
    String version;
    Board board;
    GamePhase phase = GamePhase.SETUP;

    boolean turnPlayerOne = true;

    List<Coordinate> fakeFleetOne = new ArrayList<>();
    List<Coordinate> fakeFleetTwo = new ArrayList<>();

    String shipBuffer;

    public TestModel(Board board) {
        this.board = board;
    }

    public void setTurn(boolean t) {
        this.turnPlayerOne = t;
    }
    
    public void setVersion(String version) {
        this.version = version;
    }

    public void feedShipBuffer(String shipStr) {
        this.shipBuffer = shipStr;
    }

    @Override
    public String getVersion() {
        return this.version;
    }

    public void setPhase(GamePhase phase) {
        this.phase = phase;
    }

    @Override
    public GamePhase getPhase() {
        return this.phase;
    }

    @Override
    public boolean isTurnPlayerOne() {
        return this.turnPlayerOne;
    }

    @Override
    public boolean placeShip(Coordinate position, Orientation strategy) {
        int shipSize = switch(shipBuffer) {
            case "lancha" -> 1;
            case "crucero" -> 2;
            case "submarino " -> 3;
            case "capital" -> 4;
            default -> throw new IllegalArgumentException("this test does not support the buffer");
        };
        
        Set<Coordinate> positions = new HashSet<>();
        OrientationStrategy strat;

        if (strategy.equals(Orientation.HORIZONTAL)) {
            strat = new HorizontalStrategy();
            positions = strat.calculatePositions(position, shipSize);
        } else if (strategy.equals(Orientation.VERTICAL)) {
            strat = new VerticalStrategy();
            positions = strat.calculatePositions(position, shipSize);
        }

        if (!board.containsAll(positions)) {
            return false;
        }
        if (occupiesAny(fakeFleetOne, positions) || occupiesAny(fakeFleetTwo, positions)) {
            return false;
        }

        List<Coordinate> activeFleet = turnPlayerOne ? fakeFleetOne : fakeFleetTwo;
        activeFleet.addAll(positions);
        changeTurn();
        return true;
    }

    private boolean occupiesAny(List<Coordinate> fleet, Set<Coordinate> positions) {
        return !Collections.disjoint(fleet, positions);
    }

    private void changeTurn() {
        if (turnPlayerOne) {
            this.turnPlayerOne = false;
        } else {
            this.turnPlayerOne = true;
        }
    }

    public boolean occupiedByPlayer(String player, Coordinate position) {
        if (player.equals("uno")) {
            return fakeFleetOne.contains(position);
        }
        return fakeFleetTwo.contains(position);
    }

    @Override
    public boolean fireProjectile(Coordinate position) {
        if (fakeFleetOne.contains(position) || fakeFleetTwo.contains(position)) {
            return true;
        }
        return false;
    }

    @Override
    public Board getBoard() {
        return this.board;
    }

    @Override
    public String getSymbolsFinished(Coordinate position) {
        throw new UnsupportedOperationException("Unimplemented method 'getSymbolsFinished'");
    }

    @Override
    public String getSymbolsPlaying(Coordinate position) {
        throw new UnsupportedOperationException("Unimplemented method 'getSymbolsPlaying'");
    }

    
}
