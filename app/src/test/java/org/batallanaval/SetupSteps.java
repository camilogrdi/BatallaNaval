package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.batallanaval.resources.TestFactoryOne;
import org.batallanaval.resources.TestFactoryTwo;
import org.batallanaval.resources.TestHelper;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SetupSteps {
    
    GameModel model;
    boolean success;

    @Before("@setup_one")
    public void setUp() {
        model = new GameModel(new StandardBoard());
        model.setVersion(new TestFactoryOne());
    }

    @Before("@setup_two")
    public void setUpTwo() {
        model = new GameModel(new StandardBoard());
        model.setVersion(new TestFactoryTwo());
    }

    @Given("Un tablero del juego en el estado:")
    public void un_tablero_del_juego_en_el_estado(String docString) {
        TestHelper.configurarTableroDesdeString(model, docString);
    }
    
    @When("el jugador {string} intenta colocar un barco en la posición {string}")
    public void el_jugador_intenta_colocar_un_barco_en_la_posicion(String jugador, String posicion) {
        Coordinate pos = InputParser.parseCoordinate(posicion);
        success = model.placeShip(pos, Orientation.HORIZONTAL);       
    }
    
    @Then("el modelo confirma la posición {string} como válida")
    public void la_posición_es_válida(String posicion) {
        assertTrue(success);
    }
    
    @Then("el estado del tablero es el siguiente")
    public void el_estado_del_tablero_es_el_siguiente(String docString) {        
        model.setPhase(GamePhase.FINISHED);
        assertEquals(docString, TestHelper.generarStringDesdeModelo(model));
    }

    @Then("el modelo rechaza la posición {string} por colisión")
    public void el_modelo_rechaza_la_posición_por_colisión(String posicion) {
        assertFalse(success);
    }

    @Then("el modelo rechaza la posición {string} porque el barco sale del tablero")
    public void rechaza(String possition) {
        assertFalse(success);
    }
    
    @Then("el turno sigue correspondiendo al jugador {string}")
    public void el_turno_sigue_correspondiendo(String jugador) {
        if (jugador.equals("uno")) {
            assertTrue(model.isTurnPlayerOne());
        } else {
            assertFalse(model.isTurnPlayerOne());
        }
    }

}
