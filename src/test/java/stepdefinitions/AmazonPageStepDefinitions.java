package stepdefinitions;

import configuration.DriverConfiguration;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.AmazonPage;

public class AmazonPageStepDefinitions extends DriverConfiguration {
    private AmazonPage amazonPage;

    @Before
    public void setUp() {
        amazonPage = new AmazonPage();
    }

    @Given("I navigate to the {string} page")
    public void navigateToAmazon(String desiredText) {
        amazonPage.navigateToAmazonViaGoogle(desiredText);
    }

    @When("I search for {string} book")
    public void searchForBook(String desiredText) {
        amazonPage.insertAmazonText(desiredText);
    }

    @And("I click on Amazon's search element")
    public void searchOnAmazon() {
        amazonPage.searchForBook();
    }

    @Then("I add the book to my basket")
    public void addToBasket() {
        amazonPage.addToBasket();
    }

}
