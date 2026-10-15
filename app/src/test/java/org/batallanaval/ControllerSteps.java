package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.batallanaval.resources.TestFactoryFour;
import org.batallanaval.resources.TestFactoryOne;
import org.batallanaval.resources.TestHelper;
import org.batallanaval.resources.TestView;
import org.batallanaval.versionFactory.FirstVersionFactory;
import org.batallanaval.versionFactory.FourthVersionFactory;
import org.batallanaval.versionFactory.SecondVersionFactory;
import org.batallanaval.versionFactory.ThirdVersionFactory;
import org.batallanaval.versionFactory.VersionFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ControllerSteps {

    private TestView view;
    private GameController controller;

    private GameModel model;
    private VersionFactory factory;
    Exception error;

    @Given("un modelo del juego versión uno en el siguiente estado:")
    public void un_modelo_del_juego_versión_uno(String board) {
        this.model = new GameModel(new StandardBoard());
        this.model.setVersion(new TestFactoryOne());
        this.view = new TestView();
        this.controller = new GameController(model, view);
        TestHelper.configurarTableroDesdeString(model, board);
    }

    @Given("un modelo del juego versión cuatro en el siguiente estado:")
    public void un_modelo_del_juego_versión_cuatro(String board) {
        this.model = new GameModel(new StandardBoard());
        this.model.setVersion(new TestFactoryFour());
        this.view = new TestView();
        this.controller = new GameController(model, view);
        TestHelper.configurarTableroDesdeString(model, board);
    }

    @Given("un modelo del juego sin ninguna versión seleccionada")
    public void un_modelo_del_juego_versión_sin_ninguna_versión_seleccionada() {
        this.model = new GameModel(new StandardBoard());
        this.view = new TestView();
        this.controller = new GameController(model, view);
    }

    @When("el jugador ingresa {string} en el menú de versiones")
    public void el_jugador_ingresa_en_el_menu(String input) {
        view.enqueueInput(input);
        view.enqueueInput("1"); // if input is not valid, breaks the loop so the test can finish

        String version = "";
        version = controller.selectVersion();
        this.factory = switch (version) {
            case "ONE" -> new FirstVersionFactory();
            case "TWO" -> new SecondVersionFactory();
            case "THREE" -> new ThirdVersionFactory();
            default -> new FourthVersionFactory();
        };

        model.setVersion(this.factory);
    }

    @When("el jugador {string} intenta colocar un barco en la posición {string} con orientación {string}")
    public void el_jugador_intenta_colocar_en_la_posición(String player, String input, String orientation) {
        view.enqueueInput(input);
        view.enqueueInput(orientation);

        controller.runSetupTurn();
    }

    @When("el jugador {string} dispara a la posición: {string}")
    public void el_jugador_dispara_a_una_posición_vacía(String player, String position) {
        view.enqueueInput(position);
        if (player.equals("uno")) {
            model.setTurn(true);
        } else {
            model.setTurn(false);
        }

        controller.runCombatTurn();
    }

    @Then("el juego inicia en la versión uno")
    public void el_juego_inicia_en_la_version() {
        assertTrue(this.factory instanceof FirstVersionFactory);
    }
    
    @Then("la vista debe mostrar el siguiente error:")
    public void la_vista_debe_mostrar_el_siguiente_error(String expectedMessage) {
        assertTrue(view.capturedError(expectedMessage));
    }

    @Then("la vista debe mostrar el siguiente mensaje:")
    public void la_vista_debe_mostrar_un_mensaje_de(String expectedMessage) {
        assertTrue(view.capturedMessage(expectedMessage));
    }

    @Then("el estado del juego es el siguiente:")
    public void el_estado_del_juego_es_el_siguiente(String board) {
        model.setPhase(GamePhase.FINISHED);
        assertEquals(board, TestHelper.generarStringDesdeModelo(model));
    }

}
