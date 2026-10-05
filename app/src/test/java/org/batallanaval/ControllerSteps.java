package org.batallanaval;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;

import org.batallanaval.versionFactory.FirstVersion;
import org.batallanaval.versionFactory.FourthVersion;
import org.batallanaval.versionFactory.SecondVersion;
import org.batallanaval.versionFactory.ThirdVersion;
import org.batallanaval.versionFactory.VersionFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ControllerSteps {

    private GameModel model;
    private GameView view;
    private GameController controller;

    private ByteArrayOutputStream interceptedConsole;

    @Given("un modelo del juego versión {string} en fase SETUP")
    public void un_modelo_del_juego_en_fase_setup(String version) {
        VersionFactory gameVersion = new FirstVersion();
        if (version.equals("cuatro")) {
            gameVersion = new FourthVersion();
        }
        
        model = new GameModel(new StandardBoard());
        model.setFactory( gameVersion);

        interceptedConsole = new ByteArrayOutputStream();
        System.setOut(new PrintStream(interceptedConsole));  

        assertTrue(model.getPhase().equals(GamePhase.SETUP));
    }

    @Given("un modelo del juego sin ninguna versión seleccionada")
    public void un_modelo_del_juego_versión_sin_ninguna_versión_seleccionada() {
        interceptedConsole = new ByteArrayOutputStream();
        System.setOut(new PrintStream(interceptedConsole));  

        model = new GameModel(new StandardBoard());
    }

    @When("el jugador ejecuta la aplicación")
    public void el_jugador_ejecuta_la_aplicación() {

        view = new GameView(model);
        controller = new GameController(model, view);
        
    }

    @When("el jugador ingresa {string} seguido de {string} en el menú de versiones")
    public void el_jugador_ingresa_seguido_de_en_el_menu(String inputInvalido, String inputValido) {
        String simInput = inputInvalido + "\n" + inputValido + "\n";
        InputStream simKeyboard = new ByteArrayInputStream(simInput.getBytes());

        view = new GameView(model, simKeyboard);
        controller = new GameController(model, view);

        GameVersion versionSeleccionada = controller.selectVersion();
        
        model.setVersion(versionSeleccionada); 
    }

    @When("el jugador {string} intenta colocar {string} en la posición {string} con orientación {string}")
    public void el_jugador_intenta_colocar_una_lancha_en_la_posición(String player, String boat,  String input, String orientation) {
        String simInput = input + "\n" + orientation + "\n";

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

    @Then("el juego inicia en la versión {string}")
    public void el_juego_inicia_en_la_version(String string) {
        GameVersion version;
        if (string.equals("1")) {
            version = GameVersion.ONE;
        } else if (string.equals("2")) {
            version = GameVersion.TWO;
        } else if (string.equals("3")) {
            version = GameVersion.THREE;
        } else {
            version = GameVersion.FOUR;
        }

        assertEquals(version, model.getVersion());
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

    @Then("el modelo ubica un submarino del jugador {string} en la posición {string}")
    public void el_modelo_coloca_un_submarino_en_la_posición(String player, String position) {
        String actualSymbol = model.getSymbolsFinished(InputParser.parseCoordinate(position));

        String expectedSymbol;
        if (player.equals("uno")) {
            expectedSymbol = "S1";
        } else {
            expectedSymbol = "S2";
        }
        assertEquals(expectedSymbol, actualSymbol);
    }

    @Then("el modelo ubica un crucero del jugador {string} en la posición {string}")
    public void el_modelo_ubica_un_crucero_del_jugador_en_la_posición(String player, String position) {
        String actualSymbol = model.getSymbolsFinished(InputParser.parseCoordinate(position));

        String expectedSymbol;
        if (player.equals("uno")) {
            expectedSymbol = "C1";
        } else {
            expectedSymbol = "C2";
        }
        assertEquals(expectedSymbol, actualSymbol);
    }

    @Then("el tablero se encuentra en el siguiente estado:")
    public void el_tablero_queda_en_el_siguiente_estado(String docString) {
        assertEquals(docString, TestHelper.generarStringDesdeModelo(model));
    }

    @After
    public void restaurarConsola() {
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out)));
    }

}
