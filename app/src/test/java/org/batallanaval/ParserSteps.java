package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ParserSteps {
    
    private InputParser parser;
    private String parsedInput;
    private Exception error;

    @Given("el juego requiere validar la versión según la entrada del usuario")
    public void el_juego_requiere_validar() {
        this.parser = new InputParser();
    }

    @Given("el juego requiere validar la coordenada que dió el usuario")
    public void el_juego_requiere_validar_la_coordenada_que_dió_el_usuario() {
        this.parser = new InputParser();
    }

    @Given("el juego requiere validar la orientación indicada por el usuario")
    public void el_juego_requiere_validar_la_orientación_indicada_por_el_usuario() {
        this.parser = new InputParser();
    }

    @When("el jugador ingresa {string} en la selección de versiones")
    public void el_jugador_ingresa_en_la_seleccion_de_versiones(String input) {
        if (input.equals("null")) {
            input = null;
        }
        try {
            this.parsedInput = parser.parseVersion(input);
        } catch (Exception e) {
            error = e;
        }

        if (error != null) {
            this.parsedInput = error.getMessage();
        }
    }

    @When("el jugador ingresa {string} cuando se le pide una coordenada")
    public void el_jugador_ingresa_cuando_se_le_pide_una_coordenada(String string) {
        if (string.equals("null")) {
            string = null;
        }
        Coordinate parsedCoord = null;
        try {
            parsedCoord = parser.parseCoordinate(string);
        } catch (Exception e){
            error = e;
        }

        if (error != null) {
            this.parsedInput = error.getMessage();
        } else {
            this.parsedInput = parsedCoord.toString();
        }
    }

    @When("el jugador ingresa {string} cuando se le pide una orientación")
    public void el_jugador_ingresa_cuando_se_le_pide_una_orientación(String string) {
        if (string.equals("null")) {
            string = null;
        }
        Orientation parsedOrientation = null;
        try {
            parsedOrientation = parser.parseOrientation(string);
        } catch (Exception e) {
            error = e;
        }

        if (error != null) {
            this.parsedInput = error.getMessage();
        } else {
            this.parsedInput = parsedOrientation.toString();
        }
    }

    @Then("la versión es {string}")
    public void la_validación_resulta_en_one(String output) {
        assertEquals(parsedInput, output);
    }

    @Then("la coordenada es {string}")
    public void la_coordenada_es(String string) {
        assertEquals(parsedInput, string);
    }

    @Then("la orientación es {string}")
    public void la_orientación_es(String string) {
        assertEquals(parsedInput, string);
    }

}
