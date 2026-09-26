package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BoatCombatStepsScenarioTwo {

    GameModel model = new GameModel(new StandardBoard(), new FirstVersion());
    Coordinate a5 = new Coordinate(0, 4);

    @Given("que el juego se encuentra en la fase de PLAYING")
    public void que_el_juego_se_encuentra_en_fase_de_playing() {
        model.forcePlayingPhaseForTesting();
    }

    @Given("es turno del jugador uno")
    public void es_el_turno_del_jugador() {
        assertTrue(model.isTurnPlayerOne());
    }

    @Given("Un tablero del juego con un barco del jugador uno en la posición E5 y un barco del jugador dos en la posición E8")
    public void un_tablero_del_juego_con_un_barco_del_jugador_uno_en_la_posición_e5_y_un_barco_del_jugador_dos_en_la_posición_e8(String docString) {
        TestHelper.configurarTableroDesdeString(model, docString);
    }

    @When("El jugador uno dispara a la posición A5")
    public void el_jugador_uno_dispara_a_la_posición_a5() {
        model.fireProjectile(a5);
    }

    @Then("El modelo descarta impacto")
    public void el_modelo_descarta_un_impacto() {
        assertFalse(model.hitIn(a5));    
    }

    @Then("Pasa a ser turno de jugador dos")
    public void pasa_a_ser_turno_del_jugador_dos() {
        assertFalse(model.isTurnPlayerOne());
    }

    @Then("El tablero queda con en el siguiente estado")
    public void el_tablero_queda_en_el_siguiente_estado(String docString) {
        assertEquals(docString, TestHelper.generarStringDesdeModelo(model));
    }
}
