package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import configuration.DriverConfiguration;
import static org.junit.jupiter.api.Assertions.*;
import page.GooglePage;

public class GooglePageStepDefinitions extends DriverConfiguration {
    private GooglePage googlePage;

    @Before
    public void setUp() {
        googlePage = new GooglePage();
    }

    @Given("I go to the Google search page")
    public void navToGoogle() {
        googlePage.goToHomepage();
    }

    @When("I input {string} in the search box")
    public void insertSomeString(String desiredText) {
        googlePage.insertGoogleText(desiredText);
    }

    @And("I click on the Google Search button")
    public void searchOnGoogle() {
        googlePage.searchAction();
    }

    @Then("The displayed results list contains {string}")
    public void assertResults(String string) {
        assertTrue(googlePage.returnResults().contains(string));
    }

}
