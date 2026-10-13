package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.batallanaval.resources.TestModel;
import org.batallanaval.resources.TestView;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ControllerSteps {

    private TestModel model;
    private TestView view;
    private GameController controller;

    @Given("un modelo del juego versión {string} en fase SETUP")
    public void un_modelo_del_juego_en_fase_setup(String version) {
        this.model = new TestModel(new StandardBoard());
        this.view = new TestView();
        this.controller = new GameController(model, view);

        model.setVersion( version);
    }

    @Given("un modelo del juego versión {string} en fase PLAYING")
    public void un_modelo_del_juego_versión_en_fase_playing(String string) {
        this.model = new TestModel(new StandardBoard());
        this.view = new TestView();
        this.controller = new GameController(model, view);

        model.setVersion(string);
        model.setPhase(GamePhase.PLAYING);
    }

    @Given("un modelo del juego sin ninguna versión seleccionada")
    public void un_modelo_del_juego_versión_sin_ninguna_versión_seleccionada() {
        this.model = new TestModel(new StandardBoard());
        this.view = new TestView();
        this.controller = new GameController(model, view);
    }

    @When("el jugador ingresa {string} en el menú de versiones")
    public void el_jugador_ingresa_en_el_menu(String input) {
        view.enqueueInput(input);
        view.enqueueInput("1"); // if input is not valid, breaks the loop so the test can finish

        String selectedVersion = controller.selectVersion();
        
        model.setVersion(selectedVersion); 
    }

    @When("el jugador {string} intenta colocar {string} en la posición {string} con orientación {string}")
    public void el_jugador_intenta_colocar_en_la_posición(String player, String boat,  String input, String orientation) {
        view.enqueueInput(input);
        view.enqueueInput(orientation);

        model.feedShipBuffer(boat);

        controller.runSetupTurn();
    }

    @When("el jugador {string} dispara a una posición vacía")
    public void el_jugador_dispara_a_una_posición_vacía(String player) {
        view.enqueueInput("A1");
        if (player.equals("uno")) {
            model.setTurn(true);
        } else {
            model.setTurn(false);
        }

        controller.runCombatTurn();
    }

    @When("el jugador {string} dispara a una posición ocupada")
    public void el_jugador_dispara_a_una_posición_ocupada(String player) {
        if (player.equals("uno")) {
            model.setTurn(true);
        } else {
            model.setTurn(false);
        }
        
        view.enqueueInput("A1");
        model.fakeFleetOne.add(new Coordinate(0, 0));

        controller.runCombatTurn();
    }

    @Then("el juego inicia en la versión {string}")
    public void el_juego_inicia_en_la_version(String string) {
        assertEquals(string, model.getVersion());
    }

    @Then("la vista debe mostrar un error de {string}")
    public void la_vista_debe_mostrar_un_error_de(String expectedMessage) {
        assertTrue(view.capturedError(expectedMessage));
    }

    @Then("la vista debe mostrar un mensaje de {string}")
    public void la_vista_debe_mostrar_un_mensaje_de(String expectedMessage) {
        assertTrue(view.capturedMessage(expectedMessage));
    }

    @Then("el modelo ubica una lancha del jugador {string} en la posición {string}")
    public void el_modelo_coloca_una_lancha_en_la_posición(String player, String position) {
        Coordinate pos = InputParser.parseCoordinate(position);
        assertTrue(model.occupiedByPlayer(player, pos));
    }

}
