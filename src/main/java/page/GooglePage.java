package page;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import configuration.DriverConfiguration;

public class GooglePage extends DriverConfiguration {

    public GooglePage() {
        PageFactory.initElements(getDriver(), this);
    }

    @FindBy (xpath = "/html/body/div[3]/div[2]/div[3]/span/div/div/div/div[3]/div[1]/button[1]")
    private WebElement rejectMessage;
    @FindBy (xpath = "//*[@name=\"q\"]")
    private WebElement searchBar;
    @FindBy (xpath = "//*[@id=\"rso\"]")
    private WebElement results;

    public GooglePage goToHomepage() {
        driver.get(googleHomepage());
        return this;
    }

    public GooglePage insertGoogleText(String desiredText) {
        rejectMessage.click();
        searchBar.sendKeys(desiredText);
        return this;
    }

    public GooglePage searchAction() {
        searchBar.sendKeys(Keys.ENTER);
        return this;
    }

    public String returnResults() {
        results.isDisplayed();
        return results.getText();
    }
}
