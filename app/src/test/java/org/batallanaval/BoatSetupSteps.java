package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.batallanaval.orientation.HorizontalStrategy;
import org.batallanaval.orientation.VerticalStrategy;
import org.batallanaval.versionFactory.FirstVersion;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BoatSetupSteps {
    
    GameModel model = new GameModel(new StandardBoard());
    boolean success;

    @Before
    public void setUp() {
        // 2. Dentro del método asignas los valores y llamas a otros métodos
        model = new GameModel(new StandardBoard());
        model.setFactory( new FirstVersion());
    }

    @Given("Un tablero del juego en el estado:")
    public void un_tablero_del_juego_en_el_estado(String docString) {
        TestHelper.configurarTableroDesdeString(model, docString);
    }
    
    @When("el jugador {string} intenta colocar un barco {string} en la posición {string}")
    public void el_jugador_intenta_colocar_un_barco_en_la_posicion(String jugador, String orientacion, String posicion) {
        Coordinate pos = InputParser.parseCoordinate(posicion);
        
        if (orientacion.equals("horizontalmente")) {
            success = model.placeShip(pos, new HorizontalStrategy());
        } else {
            success = model.placeShip(pos, new VerticalStrategy());
        }
        
    }
    
    @Then("el modelo confirma la posición {string} como válida")
    public void la_posición_es_válida(String posicion) {
        assertTrue(success);
    }
    
    @Then("el estado del tablero es el siguiente")
    public void el_estado_del_tablero_es_el_siguiente(String docString) {
        assertEquals(docString, TestHelper.generarStringDesdeModelo(model));
    }

    @Then("el modelo rechaza la posición {string} por colisión")
    public void el_modelo_rechaza_la_posición_por_colisión(String posicion) {
        assertFalse(success);
    }
    
    @Then("el barco no se descuenta de la flota del jugador {string}")
    public void el_barco_no_se_descuenta_de_la_flota_pendiente_a_ubicar(String jugador) {
        if (jugador.equals("uno")) {
            assertEquals(0, model.cantShipsLeftPlayerOne());
        } else {
            assertEquals(0, model.cantShipsLeftPlayerTwo());
        }
    }

}
