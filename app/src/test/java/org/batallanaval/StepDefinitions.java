package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.batallanaval.resources.TestFactoryFour;
import org.batallanaval.resources.TestFactoryThree;
import org.batallanaval.resources.TestFactoryTwo;
import org.batallanaval.resources.TestHelper;
import org.batallanaval.versionFactory.FirstVersionFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitions {

    private GameModel model;
    private boolean success;

    // Combat steps
    @Given("un juego sin versión seleccionada")
    public void setupSinVersion() {
        model = new GameModel(new StandardBoard());
    }

    @Given("un juego versión uno")
    public void setupVersionUno() {
        model = new GameModel(new StandardBoard());
        model.setVersion(new FirstVersionFactory());
    }

    @Given("un juego versión dos")
    public void setupVersionDos() {
        model = new GameModel(new StandardBoard());
        model.setVersion(new TestFactoryTwo());
    }

    @Given("un juego versión tres")
    public void setupVersionTres() {
        model = new GameModel(new StandardBoard());
        model.setVersion(new TestFactoryThree());
    }

    @Given("un juego versión cuatro")
    public void setupVersionCuatroLanchas() {
        model = new GameModel(new StandardBoard());
        model.setVersion(new TestFactoryFour());
    }

    @Given("el juego se encuentra en fase de PLAYING")
    public void el_juego_se_encuentra_en_fase_de_playing() {
        model.setPhase(GamePhase.PLAYING);
    }

    @Given("es el turno del jugador uno")
    public void es_el_turno_del_jugador_uno() {
        assertTrue(model.isTurnPlayerOne());
    }

    @Given("es el turno del jugador dos")
    public void es_el_turno_del_jugador_dos() {
        assertFalse(model.isTurnPlayerOne());
    }

    @Given("un tablero en el siguiente estado:")
    public void un_tablero_del_juego_con_el_siguiente_estado(String docString) {
        TestHelper.setBoardFromString(model, docString);
    }

    @When("el jugador uno dispara a la posición {string}")
    public void el_jugador_uno_dispara_a_la_posición_e5(String posicion) {
        Coordinate target = InputParser.parseCoordinate(posicion);
        model.fireProjectile(target);
    }

    @When("el jugador dos dispara a la posición {string}")
    public void el_jugador_dos_dispara_a_la_posición_e5(String posicion) {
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

    @Then("el barco del jugador uno se hunde en la posición {string}")
    public void el_barco_del_jugador_uno_se_hunde(String posicion) {
        assertTrue(model.sunkIn(InputParser.parseCoordinate(posicion)));
    }

    @Then("el barco del jugador dos se hunde en la posición {string}")
    public void el_barco_del_jugador_dos_se_hunde(String posicion) {
        assertTrue(model.sunkIn(InputParser.parseCoordinate(posicion)));
    }

    @Then("pasa a ser turno del jugador uno")
    public void pasa_a_ser_turno_del_jugador_uno() {
        assertTrue(model.isTurnPlayerOne());
    }

    @Then("pasa a ser turno del jugador dos")
    public void pasa_a_ser_turno_del_jugador_dos() {
        assertFalse(model.isTurnPlayerOne());
    }

    @Then("el tablero queda en el siguiente estado:")
    public void el_tablero_queda_en_el_siguiente_estado(String docString) {
        assertEquals(docString, TestHelper.generateStringFromModel(model));
    }

    @Then("el juego termina con el jugador uno como ganador")
    public void el_juego_termina_con_el_jugador_uno_como_ganador() {
        assertTrue(model.isTurnPlayerOne());
        assertEquals(GamePhase.FINISHED, model.getPhase());
    }

    @Then("el juego termina con el jugador dos como ganador")
    public void el_juego_termina_con_el_jugador_dos_como_ganador() {
        assertFalse(model.isTurnPlayerOne());
        assertEquals(GamePhase.FINISHED, model.getPhase());
    }

    // Setup steps
    @When("el jugador uno intenta colocar un barco en la posición {string}")
    public void el_jugador_uno_intenta_colocar_un_barco_en_la_posicion(String posicion) {
        Coordinate pos = InputParser.parseCoordinate(posicion);
        success = model.placeShip(pos, Orientation.HORIZONTAL);       
    }
    
    @When("el jugador dos intenta colocar un barco en la posición {string}")
    public void el_jugador_dos_intenta_colocar_un_barco_en_la_posicion(String posicion) {
        Coordinate pos = InputParser.parseCoordinate(posicion);
        success = model.placeShip(pos, Orientation.HORIZONTAL);       
    }
    
    @Then("el modelo confirma la posición como válida")
    public void la_posición_es_válida() {
        assertTrue(success);
    }

    @Then("el modelo rechaza la posición por colisión")
    public void el_modelo_rechaza_la_posición_por_colisión() {
        assertFalse(success);
    }

    @Then("el modelo rechaza la posición porque el barco sale del tablero")
    public void rechaza() {
        assertFalse(success);
    }

    @Then("el turno sigue correspondiendo al jugador uno")
    public void el_turno_sigue_correspondiendo_uno() {
        assertTrue(model.isTurnPlayerOne());
    }


    @Then("el turno sigue correspondiendo al jugador dos")
    public void el_turno_sigue_correspondiendo_dos() {
        assertFalse(model.isTurnPlayerOne());
    }
}
