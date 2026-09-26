package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BoatCombatStepsScenarioThree {
    
    GameModel model = new GameModel(new StandardBoard(), new FirstVersion());
    Coordinate e5 = new Coordinate(4, 4);

    @Given("el juego se encuentra en fase de PLAYING")
    public void que_el_juego_se_encuentra_en_fase_de_playing() {
        model.forcePlayingPhaseForTesting();
    }

    @Given("Un tablero del juego con un barco del jugador dos en la posición E5 y un barco del jugador uno en la posición E3")
    public void un_tablero_del_juego_con_un_barco_del_jugador_dos_en_la_posición_e5_y_un_barco_del_jugador_uno_en_la_posición_e3(String docString) {
        TestHelper.configurarTableroDesdeString(model, docString);
    }

    @Given("turno del jugador uno")
    public void turno_del_jugador_uno() {
        assertTrue(model.isTurnPlayerOne());
    }
    
    @When("El jugador uno dispara a la posición E5")
    public void el_jugador_uno_dispara_a_la_posición_e5() {
        model.fireProjectile(e5);
    }
    
    @Then("el modelo confirma un impacto")
    public void el_modelo_confirma_un_impacto() {
        assertTrue(model.hitIn(e5));
    }

    @Then("el barco de jugador dos se hunde")
    public void el_barco_del_jugador_se_hunde() {
        assertTrue(model.sunkIn(e5));
    }
    
    @Then("el juego termina con el jugador uno como ganador")
    public void el_juego_termina_con_el_jugador_uno_como_ganador() {
        assertTrue(model.isTurnPlayerOne());
    }
    
    @Then("el juego pasa a la fase FINISHED")
    public void el_juego_pasa_a_la_fase_finished() {
        assertEquals(GamePhase.FINISHED, model.getPhase());
    }
}
