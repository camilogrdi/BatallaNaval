package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BoatCombatSteps {

    GameModel model = new GameModel(new StandardBoard(), new FirstVersion());
    Coordinate e5 = new Coordinate(4, 4);
    

    @Given("que el juego se encuentra en fase de PLAYING")
    public void que_el_juego_se_encuentra_en_fase_de_playing() {
        model.forcePlayingPhaseForTesting();
    }

    @Given("es el turno del jugador uno")
    public void es_el_turno_del_jugador() {
        assertTrue(model.isTurnPlayerOne());
    }

    @Given("un tablero del juego con dos barcos del jugador uno en posiciones E3 y E7 y dos barco del jugador dos en la posición E5 y E9")
    public void un_tablero_del_juego_con_dos_barcos_del_jugador_en_posiciones_e3_y_e7_y_un_barco_del_jugador_en_la_posición_e5(String docString) {
        TestHelper.configurarTableroDesdeString(model, docString);
    }

    @When("el jugador uno dispara a la posición E5")
    public void el_jugador_dispara_a_la_posición_e5() {
        model.fireProjectile(e5);
    }

    @Then("el modelo confirma el impacto")
    public void el_modelo_confirma_el_impacto() {
        assertTrue(model.hitIn(e5));
    }

    @Then("el barco del jugador dos se hunde")
    public void el_barco_del_jugador_se_hunde() {
        assertTrue(model.sunkIn(e5));
    }

    @Then("pasa a ser turno del jugador dos")
    public void pasa_a_ser_turno_del_jugador() {
        assertFalse(model.isTurnPlayerOne());
    }

    @Then("el tablero queda en el siguiente estado")
    public void el_tablero_queda_en_el_siguiente_estado(String docString) {
        assertEquals(docString, TestHelper.generarStringDesdeModelo(model));
    }

}
