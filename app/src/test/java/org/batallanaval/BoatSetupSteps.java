package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BoatSetupSteps {
    
    GameModel model = new GameModel(new StandardBoard(), new FirstVersion());
    boolean success;
    boolean success_2;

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

    @Given("Un tablero de juego en el estado")
    public void un_tablero_de_juego_en_el_estado(String docString) {
        TestHelper.configurarTableroDesdeString(model, docString);
    }

    @When("el jugador intenta colocar un barco horizontalmente en la posicion E4")
    public void el_jugador_intenta_colocar_un_barco_horizontalmente_en_la_posicion_e4() {
        success_2 = model.placeShip(new Coordinate(4, 3), new HorizontalStrategy());
    }

    @Then("el modelo rechaza la posición por colisión")
    public void el_modelo_rechaza_la_posición_por_colisión() {
        assertFalse(success_2);
    }
    
    @Then("el barco no se descuenta de la flota pendiente a ubicar")
    public void el_barco_no_se_descuenta_de_la_flota_pendiente_a_ubicar() {
        assertEquals(0, model.cantShipsLeftPlayerTwo());
    }

}
