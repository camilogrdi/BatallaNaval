package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.batallanaval.resources.TestFactoryFour;
import org.batallanaval.resources.TestHelper;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PlacePairwiseSteps {
    
    GameModel model;
    GamePhase phase;
    boolean result;
    Exception error;
    Coordinate pos;

    @Before
    public void set_version() {
        this.model = new GameModel(new StandardBoard());
        this.model.setVersion(new TestFactoryFour());
    }

    @Given("el juego se encuentra en fase SETUP")
    public void el_juego_se_encuentra_en_fase() {
        assertEquals(model.getPhase(), GamePhase.SETUP);
    }

    @Given("el juego no se encuentra en fase SETUP")
    public void el_juego_no_se_encuentra_en_fase_setup() {
        assertNotEquals(model.getPhase(), GamePhase.SETUP);
    }

    @Given("el estado de la partida es el siguiente:")
    public void el_estado_de_la_partida_es_el_siguiente(String docString) {
        TestHelper.setBoardFromString(model, docString);
    }

    @When("el jugador {string} posiciona un barco en {string}")
    public void el_jugador_posiciona_un_barco_en(String string, String string2) {
        pos = InputParser.parseCoordinate(string2);
        try {
            this.result = model.placeShip(pos, Orientation.HORIZONTAL);
        } catch (Exception e) {
            error = e;
        }
    }

    @Then("el resultado de la operación es true")
    public void el_resultado_de_la_operación_es_true() {
        assertTrue(result);
    }

    @Then("la operación lanza la siguiente excepción:")
    public void la_operación_lanza_la_siguiente_excepción(String docString) {
        String excStr = error.getMessage();
        assertEquals(docString, excStr);
    }

    @Then("la operación retorna false porque la posición está ocupada")
    public void la_operación_retorna_false_porque_la_posición_está_ocupada() {
        assertFalse(result);
    }

    @Then("la operación retorna false porque el barco sale del tablero")
    public void la_operación_retorna_false_porque_el_barco_sale_del_tablero() {
        assertFalse(result);
    }

    @Then("la operación retorna false porque la posición está ocupada y el barco sale del tablero")
    public void la_operación_retorna_false_porque_la_posición_está_ocupada_y_el_barco_sale_del_tablero() {
        assertFalse(result);
    }

    @Then("el tablero resultante es el siguiente:")
    public void el_tablero_resultante_es_el_siguiente(String docString) {
        assertEquals(docString, TestHelper.generateStringFromModel(model));
    }

}
