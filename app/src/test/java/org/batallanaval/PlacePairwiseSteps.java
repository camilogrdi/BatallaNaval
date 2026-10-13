package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.batallanaval.resources.EmptyFactory;
import org.batallanaval.resources.TestFactoryFour;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PlacePairwiseSteps {
    
    GameModel model = new GameModel(new StandardBoard());
    GamePhase phase;
    boolean result;
    Exception error;

    @Given("el juego se encuentra en fase {string}")
    public void el_juego_se_encuentra_en_fase(String string) {
        if (!string.equals("Setup")) {
            model.setPhase(GamePhase.PLAYING);
        } else {
            model.setPhase(GamePhase.SETUP);
        }
    }

    @Given("la flota del jugador se encuentra {string}")
    public void la_flota_del_jugador_se_encuentra(String string) {
        if (string.equals("Con barcos")) {
            model.setVersion(new TestFactoryFour());
        } else {
            model.setVersion(new EmptyFactory());
        }
    }

    @When("el modelo registra un posicionamiento en una celda {string}")
    public void el_modelo_debe_registrar_un_posicionamiento_en_una_celda(String string) {
        Coordinate coord = new Coordinate(0, 5);
        if (string.equals("Ocupada amigo")) {
            try {
                model.placeShip(coord, Orientation.HORIZONTAL);
                model.setTurn(true);
            } catch (Exception e) {
                error = e;
            }
        } else if (string.equals("Ocupada enemigo")) {
            try {
                model.setTurn(false);
                model.placeShip(coord, Orientation.HORIZONTAL);
            } catch (Exception e) {
                error = e;
            }
        }
    }

    @When("el barco se ubica {string}")
    public void el_barco_se_ubica(String string) {
        if (string.equals("Fuera del tablero")) {
            try {
                result = model.placeShip(new Coordinate(0, 10), Orientation.HORIZONTAL);
            } catch (Exception e) {
                error = e;
            }
        } else {
            try {
                result = model.placeShip(new Coordinate(0, 5), Orientation.HORIZONTAL);
            } catch (Exception e) {
                error = e;
            }
        }
    }

    @Then("la operación da como resultado {string}")
    public void la_operación_da_como_resultado(String string) {
        if (string.equals("true")) {
            assertTrue(result);
        } else if (string.equals("false")) {
            assertFalse(result);
        } else if (string.equals("Exception")) {
            assertEquals("No se puede posicionar un barco en una fase distinta a SETUP", error.getMessage());
        }
    }

}
