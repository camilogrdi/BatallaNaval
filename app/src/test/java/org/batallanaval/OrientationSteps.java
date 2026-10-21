package org.batallanaval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.batallanaval.resources.TestFactoryTwo;
import org.batallanaval.resources.TestHelper;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrientationSteps {

    GameModel model;

    @Before 
    public void set_up() {
        this.model = new GameModel(new StandardBoard());
        this.model.setVersion(new TestFactoryTwo());
    }

    @Given("un tablero vacío:")
    public void un_tablero(String docString) {
        TestHelper.setBoardFromString(model, docString);
    }

    @When("un jugador coloca un barco en {string} con orientación {string}")
    public void un_jugador_coloca_un_barco_en_con_orientación(String string, String string2) {
        Coordinate pos = InputParser.parseCoordinate(string);
        Orientation or = InputParser.parseOrientation(string2);

        model.placeShip(pos, or);
    }

    @Then("el barco se coloca de la siguiente forma:")
    public void el_barco_se_coloca_de_la_siguiente_forma(String docString) {
        assertEquals(docString, TestHelper.generateStringFromModel(model));
    }

}
