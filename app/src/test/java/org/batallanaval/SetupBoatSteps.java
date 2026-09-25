package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SetupBoatSteps {
    
    GameModel model = new GameModel(new StandardBoard(), new FirstVersion());
    boolean success;

    @Given("Un tablero del juego en el estado")
    public void un_tablero_del_juego_en_el_estado(String docString) {
        TestHelper.configurarTableroDesdeString(model, docString);
    }
    
    @When("el jugador intenta colocar un barco horizontalmente en la posicion E5")
    public void el_jugador_intenta_colocar_un_barco_horizontalmente_en_la_posicion_e5() {
        success = model.placeShip(new Coordinate(4, 4), new HorizontalStrategy());
    }
    
    @Then("la posición es válida")
    public void la_posición_es_válida() {
        assertTrue(success);
    }
    
    @Then("el estado del tablero es el siguiente")
    public void el_estado_del_tablero_es_el_siguiente(String docString) {
        assertEquals(docString, TestHelper.generarStringDesdeModelo(model));
    }

}
