package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.batallanaval.versionFactory.FirstVersionFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FireBaseChoiceSteps {

    GameModel model;
    Coordinate attackPos;

    boolean res;
    Exception error;

    @Given("un juego en fase {string}")
    public void un_juego_en_fase(String string) {
        model = new GameModel(new StandardBoard());
        model.setVersion(new FirstVersionFactory());

        model.placeShip(new Coordinate(0, 0), Orientation.HORIZONTAL);
        model.setTurn(true);
        model.placeShip(new Coordinate(0, 1), Orientation.HORIZONTAL);
        //model.setTurn(false);
        model.placeShip(new Coordinate(9, 0), Orientation.HORIZONTAL);
        model.setTurn(false);
        model.placeShip(new Coordinate(9, 1), Orientation.HORIZONTAL);

        if (string.equals("PLAYING")) {
            model.setPhase(GamePhase.PLAYING);
        } else {
            model.setPhase(GamePhase.SETUP);
        }
    }

    @Given("la flota del enemigo está {string}")
    public void la_flota_del_enemigo_está(String string) {
        if (string.equals("Dañada")) {
            model.fireProjectile(new Coordinate(9, 1));
            model.setTurn(true);
        }
    }

    @Given("una posición que contiene {string}")
    public void una_posición_que_contiene(String string) {
        if (string.equals("Enemigo")) {
            attackPos = new Coordinate(9, 0);
        } else if (string.equals("Amigo")) {
            attackPos = new Coordinate(0, 0);
        } else {
            attackPos = new Coordinate(5, 5);
        }
    }

    @When("el jugador dispara a la posición")
    public void el_jugador_dispara_a_la_posición() {
        try {
            res = model.fireProjectile(attackPos);
        } catch (Exception e) {
            error = e;
        }
    }

    @Then("el disparo resulta en {string}")
    public void el_disparo_resulta_en(String string) {
        if (string.equals("Exitoso")) {
            assertTrue(res);
        } else if (string.equals("Fallido")) {
            assertFalse(res);
        } else if (string.equals("Excepcion")) {
            if (error != null) {
                assertEquals(error.getMessage(), "No se puede disparar proyectiles en una fase distinta a PLAYING");
            }
        }
    }

    @Then("la partida {string}")
    public void la_partida(String string) {
        if (string.equals("Sigue")) {
            assertNotEquals(GamePhase.FINISHED, model.getPhase());
        } else if (string.equals("Termina")) {
            assertEquals(GamePhase.FINISHED, model.getPhase());
        } else {
            assertNotNull(error);
        }
    }

}
