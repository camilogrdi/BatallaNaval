package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.batallanaval.resources.TestFactoryOne;
import org.batallanaval.resources.TestHelper;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FireBaseChoiceSteps {

    GameModel model;
    Coordinate attackPos;

    boolean res;
    Exception error;

    @Before 
    public void set_up() {
        this.model = new GameModel(new StandardBoard());
        this.model.setVersion(new TestFactoryOne());
    }

    @Given("el estado del tablero es:")
    public void el_estado_del_tablero_es(String docString) {
        TestHelper.setBoardFromString(model, docString);
    }

    @Given("el juego se encuentra en fase PLAYING")
    public void el_juego_se_encuentra_en_fase_playing() {
        assertEquals(model.getPhase(), GamePhase.PLAYING);
    }
        
    @Given("el juego no se encuentra en fase PLAYING")
    public void el_juego_no_se_encuentra_en_fase_playing() {
        assertNotEquals(model.getPhase(), GamePhase.PLAYING);
    }

    @When("el jugador {string} dispara un proyectil a {string}")
    public void el_jugador_dispara_un_proyectil_a(String string, String string2) {
        attackPos = InputParser.parseCoordinate(string2);
        try {
            res = model.fireProjectile(attackPos);
        } catch (Exception e) {
            error = e;
        }
    }

    @Then("la jugada lanza una excepción con el siguiente mensaje:")
    public void la_jugada_lanza_una_excepción_con_el_siguiente_mensaje(String docString) {
        if (error != null) {
            assertEquals(error.getMessage(), docString);
        }
    }

    @Then("se produce un impacto que finaliza la partida")
    public void se_produce_un_impacto_que_finaliza_la_partida() {
        assertTrue(res);
        assertEquals(model.getPhase(), GamePhase.FINISHED);
    }

    @Then("no hay impacto, la posición esta ocupada por un aliado")
    public void no_hay_impacto_la_posición_esta_ocupada_por_un_aliado() {
        assertFalse(res);
        assertEquals(model.getSymbolTesting(attackPos), "B1");
    }

    @Then("no hay impacto, solo hay agua en la celda")
    public void no_hay_impacto_solo_hay_agua_en_la_celda() {
        assertFalse(res);
        assertEquals(model.getSymbolTesting(attackPos), "WW");
    }

    @Then("el estado del tablero queda así:")
    public void el_estado_del_tablero_queda_así(String docString) {
        assertEquals(docString, TestHelper.generateStringFromModel(model));
    }

    @Then("el juego sigue")
    public void el_juego_sigue() {
        assertNotEquals(model.getPhase(), GamePhase.FINISHED);
    }

}
