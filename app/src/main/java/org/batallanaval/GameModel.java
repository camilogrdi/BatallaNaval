package org.batallanaval;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.batallanaval.finishCriteria.FinishCriteria;
import org.batallanaval.ship.Ship;
import org.batallanaval.versionFactory.VersionFactory;

public class GameModel implements Subject {
    
    private Board board;
    private GamePhase phase = GamePhase.SETUP;
    private boolean turnPlayerOne = true;
    private Set<Coordinate> missedShots = new HashSet<>();
    
    private GameVersion version;
    private FinishCriteria finishCriteria;
    private List<Ship> fleetPlayerOne;
    private List<Ship> fleetPlayerTwo;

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
        this.fleetPlayerOne = factory.createShips();
        this.fleetPlayerTwo = factory.createShips();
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

    public boolean placeShip(Coordinate position, Orientation orientation) {
        if (phase != GamePhase.SETUP) {
            throw new IllegalStateException("No se puede posicionar un barco en una fase distinta a SETUP");
        }

        List<Ship> activeFleet = turnPlayerOne ? fleetPlayerOne : fleetPlayerTwo;

        if (!hasPendingShips(activeFleet)) {
            return false;
        }

        Ship ship = getNextPendingShip(activeFleet);
        ship.setOrientation(orientation);
        Set<Coordinate> positions = ship.calculatePositions(position);
        if (!board.containsAll(positions)) {
            return false;
        }

        // colisiones
        if (occupiesAny(fleetPlayerOne, positions) || occupiesAny(fleetPlayerTwo, positions)) {
            return false;
        }

        ship.place(position);

        // no más barcos para posicionar
        if (!hasPendingShips(fleetPlayerOne) && !hasPendingShips(fleetPlayerTwo)) {
            phase = GamePhase.PLAYING;
        }

        changeTurn();
        notifyObserver();
        return true;
    }

    private boolean hasPendingShips(List<Ship> fleet) {
        return fleet
            .stream()
            .anyMatch(ship -> !ship.isPlaced());
    }

    private Ship getNextPendingShip(List<Ship> fleet) {
        return fleet
            .stream()
            .filter(ship -> !ship.isPlaced())
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("No se encontró un barco sin ubicar"));
    }

    private boolean occupiesAny(List<Ship> fleet, Set<Coordinate> positions) {
        return fleet
            .stream()
            .map(Ship::getOccupiedPositions)
            .anyMatch(shipPositions -> !Collections.disjoint(shipPositions, positions));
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

        List<Ship> attackedFleet = turnPlayerOne ? fleetPlayerTwo : fleetPlayerOne;
        List<Ship> shootingFleet = turnPlayerOne ? fleetPlayerOne : fleetPlayerTwo;

        boolean hit = recordAttack(attackedFleet, position);
        
        if (!hit) {
            if (!occupies(shootingFleet, position)) { //fuego amigo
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

    private boolean recordAttack(List<Ship> fleet, Coordinate position) {
        for (Ship s : fleet) {
            if (s.occupies(position)) {
                s.recordHit(position);
                return true;
            }
        }
        return false;
    }

    private boolean occupies(List<Ship> fleet, Coordinate position) {
        return fleet
            .stream()
            .anyMatch(ship -> ship.occupies(position));
    }

    public boolean hitIn(Coordinate position) {
        for (int i = 0; i < fleetPlayerOne.size(); i++) {
            if (fleetPlayerOne.get(i).damagedIn(position) || fleetPlayerTwo.get(i).damagedIn(position)) {
                return true;
            }
        }
        return false;
    }

    public String getSymbolsFinished(Coordinate position) {
        if (missedShotIn(position)) return "WW";

        if (!occupies(fleetPlayerOne, position) && !occupies(fleetPlayerTwo, position)) return "--";

        if (sunkIn(position)) return "HH";

        if (occupies(fleetPlayerOne, position)) {
            if (hitIn(position)) {
                return "X2";
            }
            Ship ship = getShipAt(fleetPlayerOne, position);
            return ship.piece() + "1";
        }

        if (occupies(fleetPlayerTwo, position) && hitIn(position)) {
            return "X1";
        }
        Ship ship = getShipAt(fleetPlayerTwo, position);
        return ship.piece() + "2";
        
    }

    private Ship getShipAt(List<Ship> fleet, Coordinate position) {
        return fleet
            .stream()
            .filter(ship -> ship.occupies(position))
            .findAny()
            .orElseThrow(() -> new IllegalStateException("No existe un barco de la flota en la posición indicada"));
    }

    public String getSymbolsPlaying(Coordinate position) {
        if (missedShotIn(position)) return "WW";

        if (sunkIn(position)) return "HH";

        if (occupies(fleetPlayerOne, position) && hitIn(position)) {
                return "X2";
        }

        if (occupies(fleetPlayerTwo, position) && hitIn(position)) {
            return "X1";
        }

        return "--";
    }

    private boolean missedShotIn(Coordinate position) {
        return missedShots.contains(position);
    }

    public int cantShipsLeftPlayerOne() {
        int cant = 0;
        
        for (Ship s : fleetPlayerOne) {
            if (s.isPlaced()) 
                cant ++;
        }
        return cant;
    }

    public int cantShipsLeftPlayerTwo() {
        int cant = 0;
        
        for (Ship s : fleetPlayerTwo) {
            if (s.isPlaced()) 
                cant ++;
        }
        return cant;
    }

    public boolean sunkIn(Coordinate position) {
        for (int i = 0; i < fleetPlayerOne.size(); i++) {
            Ship shipOne = fleetPlayerOne.get(i);
            if (shipOne.occupies(position) && shipOne.isSunk()) {
                return true;
            }

            Ship shipTwo = fleetPlayerTwo.get(i);
            if (shipTwo.occupies(position) && shipTwo.isSunk()) {
                return true;
            }
        }
        return false;
    }

    void forcePlayingPhaseForTesting() {
        this.phase = GamePhase.PLAYING;
    }

    public Board getBoard() {
        return this.board;
    }
}
