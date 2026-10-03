package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.batallanaval.versionFactory.FirstVersion;
import org.batallanaval.versionFactory.FourthVersionBoat;
import org.batallanaval.versionFactory.FourthVersionSubmarine;
import org.batallanaval.versionFactory.SecondVersion;
import org.batallanaval.versionFactory.ThirdVersion;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CombatSteps {

    GameModel model;

    @Before("@version_uno")
    public void setupVersionUno() {
        model = new GameModel(new StandardBoard());
        model.setFactory( new FirstVersion());
    }

    @Before("@version_dos")
    public void setupVersionDos() {
        model = new GameModel(new StandardBoard());
        model.setFactory( new SecondVersion());
    }

    @Before("@version_tres")
    public void setupVersionTres() {
        model = new GameModel(new StandardBoard());
        model.setFactory( new ThirdVersion());
    }

    @Before("@version_cuatro_lanchas")
    public void setupVersionCuatroLanchas() {
        model = new GameModel(new StandardBoard());
        model.setFactory( new FourthVersionBoat());
    }

    @Before("@version_cuatro_submarinos")
    public void setupVersionCuatroSubmarinos() {
        model = new GameModel(new StandardBoard());
        model.setFactory( new FourthVersionSubmarine());
    }

    @Given("el juego se encuentra en fase de PLAYING")
    public void el_juego_se_encuentra_en_fase_de_playing() {
        model.forcePlayingPhaseForTesting();
    }

    @Given("es el turno del jugador {string}")
    public void es_el_turno_del_jugador(String jugador) {
        if (jugador.equals("uno")) {
            assertTrue(model.isTurnPlayerOne());
        } else {
            assertFalse(model.isTurnPlayerOne());
        }

    }

    @Given("Un tablero del juego con el siguiente estado:")
    public void un_tablero_del_juego_con_el_siguiente_estado(String docString) {
        TestHelper.configurarTableroDesdeString(model, docString);
    }

    @When("el jugador {string} dispara a la posición {string}")
    public void el_jugador_dispara_a_la_posición_e5(String jugador, String posicion) {
        Coordinate target = InputParser.parseCoordinate(posicion);
        model.fireProjectile(target);
    }

    @Then("el modelo confirma el impacto en la posición {string}")
    public void el_modelo_confirma_el_impacto(String posicion) {
        assertTrue(model.hitIn(InputParser.parseCoordinate(posicion)));
    }

    @Then("el modelo descarta el impacto en la posición {string}")
    public void el_modelo_descarta_el_impacto(String posicion) {
        assertFalse(model.hitIn(InputParser.parseCoordinate(posicion)));
    }

    @Then("el barco del jugador {string} se hunde en la posición {string}")
    public void el_barco_del_jugador_se_hunde(String jugador, String posicion) {
        assertTrue(model.sunkIn(InputParser.parseCoordinate(posicion)));
    }

    @Then("pasa a ser turno del jugador {string}")
    public void pasa_a_ser_turno_del_jugador(String jugador) {
        if (jugador.equals("uno")) {
            assertTrue(model.isTurnPlayerOne());
        } else {
            assertFalse(model.isTurnPlayerOne());
        }
    }

    @Then("el tablero queda en el siguiente estado:")
    public void el_tablero_queda_en_el_siguiente_estado(String docString) {
        assertEquals(docString, TestHelper.generarStringDesdeModelo(model));
    }

    @Then("el juego termina con el jugador {string} como ganador")
    public void el_juego_termina_con_el_jugador_como_ganador(String jugador) {
        if (jugador.equals("uno")) {
            assertTrue(model.isTurnPlayerOne());
        } else {
            assertFalse(model.isTurnPlayerOne());
        }
    }

    @Then("el juego pasa a la fase FINISHED")
    public void el_juego_pasa_a_la_fase_finished() {
        assertEquals(GamePhase.FINISHED, model.getPhase());
    }

}
