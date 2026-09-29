package org.batallanaval;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.batallanaval.versionFactory.FirstVersion;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ControllerSteps {

    private GameModel model;
    private GameView view;
    private GameController controller;

    private ByteArrayOutputStream interceptedConsole;

    @Given("un modelo del juego en fase SETUP")
    public void un_modelo_del_juego_en_fase_setup() {
        model = new GameModel(new StandardBoard(), new FirstVersion());

        interceptedConsole = new ByteArrayOutputStream();
        System.setOut(new PrintStream(interceptedConsole));
    }

    @When("el jugador {string} intenta colocar una lancha en la posición {string}")
    public void el_jugador_intenta_colocar_una_lancha_en_la_posición(String player, String input) {
        String simInput = input + "\n" + "H" + "\n";

        InputStream simKeyboard = new ByteArrayInputStream(simInput.getBytes());

        view = new GameView(model, simKeyboard);
        controller = new GameController(model, view);

        controller.runSetupTurn();
    }

    @When("el jugador {string} intenta colocar una lancha en la posición {string} seguido de {string}")
    public void el_jugador_intenta_colocar_una_lancha_en_la_posición_seguido_de(String player, String input1, String input2) {
        String simInput = input1 + "\n" + "H" + "\n" + input2 + "\n" + "H" + "\n";

        InputStream simKeyboard = new ByteArrayInputStream(simInput.getBytes());

        view = new GameView(model, simKeyboard);
        controller = new GameController(model, view);

        controller.runSetupTurn();

        controller.runSetupTurn();
    }

    @Then("la vista debe mostrar un mensaje de {string}")
    public void la_vista_debe_mostrar_un_mensaje_de(String expectedMessage) {
        String consoleOutput = interceptedConsole.toString();

        assertTrue(consoleOutput.contains( expectedMessage));
    }

    @Then("el modelo ubica una lancha del jugador {string} en la posición {string}")
    public void el_modelo_coloca_una_lancha_en_la_posición(String player, String position) {
        String symbolAtPos = model.getSymbolsFinished(InputParser.parseCoordinate(position));

        String expectedSymbol;
        if (player.equals("uno")) {
            expectedSymbol = "B1";
        } else {
            expectedSymbol = "B2";
        }
        assertEquals(expectedSymbol, symbolAtPos);
    }

}
