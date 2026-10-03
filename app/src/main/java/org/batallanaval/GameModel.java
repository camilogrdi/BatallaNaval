package org.batallanaval;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.batallanaval.finishCriteria.DestroyAll;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.fleet.Fleet;
import org.batallanaval.orientation.OrientationStrategy;
import org.batallanaval.ship.Ship;
import org.batallanaval.versionFactory.FirstVersion;
import org.batallanaval.versionFactory.VersionFactory;

public class GameModel implements Subject {
    
    private Board board;
    private GamePhase phase = GamePhase.SETUP;
    private boolean turnPlayerOne = true;
    private Set<Coordinate> missedShots = new HashSet<>();
    
    private GameVersion version;
    private FinishCriteria finishCriteria;
    private Fleet fleetPlayerOne;
    private Fleet fleetPlayerTwo;

    private List<Observer> observers = new ArrayList<>();


    public GameModel(Board board) {
        this.board = board;
    }

    @Override
    public void registerObserver(Observer o) {
        this.observers.add(o);
    }

    @Override
    public void notifyObserver() {
        for (Observer o : observers) {
            o.update();
        }
    }

    public void setFactory(VersionFactory factory) {
        this.finishCriteria = factory.createFinishCriteria();
        this.fleetPlayerOne = factory.createFleet();
        this.fleetPlayerTwo = factory.createFleet();
    }

    public void setVersion(GameVersion version) {
        this.version = version;
    }

    public GamePhase getPhase() {
        return this.phase;
    }

    public GameVersion getVersion() {
        return this.version;
    }

    public boolean isTurnPlayerOne() {
        return this.turnPlayerOne;
    }

    public boolean placeShip(Coordinate position, OrientationStrategy orientation) {
        if (phase != GamePhase.SETUP) {
            throw new IllegalStateException("No se puede posicionar un barco en una fase distinta a SETUP");
        }

        Fleet activeFleet = turnPlayerOne ? fleetPlayerOne : fleetPlayerTwo;

        if (!activeFleet.hasPendingShips()) {
            return false;
        }

        Ship ship = activeFleet.getNextPendingShip();
        Set<Coordinate> positions = orientation.calculatePositions(position, ship.size());
        if (!board.containsAll(positions)) {
            return false;
        }

        // colisiones
        if (fleetPlayerOne.ocuppiesAny(positions) || fleetPlayerTwo.ocuppiesAny(positions)) {
            return false;
        }

        ship.setPositions(positions);

        // no más barcos para posicionar
        if (!fleetPlayerOne.hasPendingShips() && !fleetPlayerTwo.hasPendingShips()) {
            phase = GamePhase.PLAYING;
        }

        changeTurn();
        notifyObserver();
        return true;
    }

    private void changeTurn() {
        turnPlayerOne = turnPlayerOne ? false : true;
    }

    public boolean fireProjectile(Coordinate position) {
        if (phase != GamePhase.PLAYING) {
            throw new IllegalStateException("No se puede disparar proyectiles en una fase distinta a PLAYING");
        }
        if (!board.isValidPosition(position)) {
            throw new IllegalArgumentException("Posición ilegal");
        }

        Fleet attackedFleet = turnPlayerOne ? fleetPlayerTwo : fleetPlayerOne;

        boolean hit = attackedFleet.recordAttack(position);
        
        if (!hit) {
            if (!isOccupied(position)) { //fuego amigo
                this.missedShots.add(position);
            }
            changeTurn();
            notifyObserver();
            return false;
        }

        if (finishCriteria.isLoser(attackedFleet)) {
            phase = GamePhase.FINISHED;
        } else {
            changeTurn();
        }

        notifyObserver();
        return true;
    }

    public boolean hitIn(Coordinate position) {
        return fleetPlayerOne.hasHitIn(position) || fleetPlayerTwo.hasHitIn(position);
    }

    private boolean missedShotIn(Coordinate position) {
        return missedShots.contains(position);
    }

    private boolean isOccupied(Coordinate position) {
        return fleetPlayerOne.ocuppies(position) || fleetPlayerTwo.ocuppies(position);
    }

    public String getSymbolsFinished(Coordinate position) {
        if (missedShotIn(position)) return "WW";

        if (!isOccupied(position)) return "--";

        if (sunkIn(position)) return "HH";

        if (fleetPlayerOne.ocuppies(position)) {
            if (fleetPlayerOne.hasHitIn(position)) {
                return "X2";
            }
            Ship ship = fleetPlayerOne.getShipAt(position);
            return ship.piece() + "1";
        }

        if (fleetPlayerTwo.hasHitIn(position)) {
            return "X1";
        }
        Ship ship = fleetPlayerTwo.getShipAt(position);
        return ship.piece() + "2";
        
    }

    public String getSymbolsPlaying(Coordinate position) {
        if (missedShotIn(position)) return "WW";

        if (sunkIn(position)) return "HH";

        if (fleetPlayerOne.ocuppies(position)) {
            if (fleetPlayerOne.hasHitIn(position)) {
                return "X2";
            }
        }

        if (fleetPlayerTwo.hasHitIn(position)) {
            return "X1";
        }

        return "--";
    }

    public int cantShipsLeftPlayerOne() {
        return fleetPlayerOne.cantShipsSetup();
    }

    public int cantShipsLeftPlayerTwo() {
        return fleetPlayerTwo.cantShipsSetup();
    }

    public boolean sunkIn(Coordinate position) {
        return (fleetPlayerOne.sunkIn(position) || fleetPlayerTwo.sunkIn(position));
    }

    void forcePlayingPhaseForTesting() {
        this.phase = GamePhase.PLAYING;
    }

    public Board getBoard() {
        return this.board;
    }
}
