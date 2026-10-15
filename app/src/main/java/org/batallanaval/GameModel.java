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

    public void setVersion(VersionFactory factory) {
        this.finishCriteria = factory.createFinishCriteria();
        this.fleetPlayerOne = factory.createShips();
        this.fleetPlayerTwo = factory.createShips();
    }

    public void setPhase(GamePhase phase) {
        this.phase = phase;
    }

    public GamePhase getPhase() {
        return this.phase;
    }

    public boolean isTurnPlayerOne() {
        return this.turnPlayerOne;
    }

    public void setTurn(boolean turn) {
        this.turnPlayerOne = turn;
    }

    public boolean placeShip(Coordinate position, Orientation orientation) {
        if (phase != GamePhase.SETUP) {
            throw new IllegalStateException("No se puede posicionar un barco en una fase distinta a SETUP");
        }

        List<Ship> activeFleet = getActiveFleet();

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

    private List<Ship> getActiveFleet() {
        return turnPlayerOne ? fleetPlayerOne : fleetPlayerTwo;
    }

    private List<Ship> getWaitingFleet() {
        return turnPlayerOne ? fleetPlayerTwo : fleetPlayerOne;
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
        turnPlayerOne = !turnPlayerOne;
    }

    public boolean fireProjectile(Coordinate position) {
        if (phase != GamePhase.PLAYING) {
            throw new IllegalStateException("No se puede disparar proyectiles en una fase distinta a PLAYING");
        }

        List<Ship> attackedFleet = getWaitingFleet();
        List<Ship> shootingFleet = getActiveFleet();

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

    public String getBoardString() {
        StringBuilder sb = new StringBuilder();

        int rows = board.getRows();
        int cols = board.getColumns();

        int rowChar = 65;

        for (int row = 0; row <= rows; row++) {
            for (int col = 0; col <= cols; col++) {
                if (row == 0 && col == 0) {
                    sb.append("  ");
                } else if (col == 0) {
                    sb.append((char) rowChar + "  ");
                    rowChar++;
                } else if (row == 0) {
                    sb.append(String.format("%2d ", col));
                } else {
                    Coordinate coord = new Coordinate(row - 1, col - 1);
                    sb.append(getSymbolAt(coord)).append(" ");
                }
                
            }
            sb.append("\n");
        }
        return sb.toString();
    }
    
    private String getSymbolAt(Coordinate position) {
        if (missedShotIn(position)) return "WW";
        
        if (sunkIn(position)) return "HH";
        
        if (hitIn(position)) return "XX";
        
        if (phase.equals(GamePhase.FINISHED)) {
            if (occupies(fleetPlayerOne, position)) {
                Ship ship = getShipAt(fleetPlayerOne, position);
                return ship.piece() + "1";
            }
            
            if (occupies(fleetPlayerTwo, position)) {
                Ship ship = getShipAt(fleetPlayerTwo, position);
                return ship.piece() + "2";
            }
        }
        
        return "--";
    }

    public int getBoardRows() {
        return this.board.getRows();
    }

    public int getBoardColumns() {
        return this.board.getColumns();
    }

    public String getSymbolTesting(Coordinate position) {
        if (missedShotIn(position)) return "WW";
        
        if (sunkIn(position)) return "HH";
        
        if (hitIn(position)) return "XX";
        
        if (occupies(fleetPlayerOne, position)) {
            Ship ship = getShipAt(fleetPlayerOne, position);
            return ship.piece() + "1";
        }
        
        if (occupies(fleetPlayerTwo, position)) {
            Ship ship = getShipAt(fleetPlayerTwo, position);
            return ship.piece() + "2";
        }
            
        return "--";
    }

    private Ship getShipAt(List<Ship> fleet, Coordinate position) {
        return fleet
            .stream()
            .filter(ship -> ship.occupies(position))
            .findAny()
            .orElseThrow(() -> new IllegalStateException("No existe un barco de la flota en la posición indicada"));
    }

    private boolean missedShotIn(Coordinate position) {
        return missedShots.contains(position);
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

    public int sizeNextShip() {
        List<Ship> activeFleet = getActiveFleet();
        Ship next = getNextPendingShip(activeFleet);
        return next.size();
    }
}
