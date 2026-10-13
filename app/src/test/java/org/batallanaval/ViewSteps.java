package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.batallanaval.resources.TestFactoryOne;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ViewSteps {
    
    GameModel model;
    GameView view;

    ByteArrayInputStream inputStream;
    ByteArrayOutputStream outputStream;

    PrintStream outTest;

    @Given("Un cliente de la vista")
    public void un_cliente_de_la_vista() {
        model = new GameModel(new StandardBoard());
        model.setVersion(new TestFactoryOne());

        byte[] buf = {};
        inputStream = new ByteArrayInputStream(buf);
        outputStream = new ByteArrayOutputStream();
        outTest = new PrintStream(outputStream);
        view = new GameView(model, inputStream, outTest);
    }
    
    @When("el cliente quiere mostrar {string}")
    public void el_cliente_quiere_mostrar(String string) {
        if (string.equals("bienvenida")) {
            view.showWelcomeMessage();
        } else if (string.equals("salida")) {
            view.showExitMessage();
        } else if (string.equals("menu")) {
            view.showVersionMenu();
        } else if (string.equals("tablero")) {
            view.update();
        }
    }
    
    @Then("la vista imprime {string}")
    public void la_vista_imprime(String string) {
        assertTrue(outputStream.toString().contains(string));
    }
}
