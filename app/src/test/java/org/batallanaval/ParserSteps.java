package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ParserSteps {
    
    InputParser parser;
    String input;
    Exception error;

    @Given("el juego requiere validar la versión según la entrada del usuario")
    public void el_juego_requiere_validar() {
        this.parser = new InputParser();
    }

    @When("el jugador ingresa {string} en la consola")
    public void el_jugador_ingresa_en_la_consola(String input) {
        try {
            this.input = parser.parseVersion(input);
        } catch (Exception e) {
            error = e;
        }

        if (error != null) {
            this.input = error.getMessage();
        }
    }

    @When("el jugador ingresa null en la consola")
    public void el_jugador_ingresa_null_en_la_consola() {
         try {
            this.input = parser.parseVersion(null);
        } catch (Exception e) {
            error = e;
        }

        if (error != null) {
            this.input = error.getMessage();
        }
    }

    @Then("la validación resulta en {string}")
    public void la_validación_resulta_en_one(String output) {
        assertEquals(input, output);
    }

}
