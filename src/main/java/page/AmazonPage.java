package page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import configuration.DriverConfiguration;

public class AmazonPage extends DriverConfiguration {

    public AmazonPage() {

        PageFactory.initElements(getDriver(), this);
    }

    @FindBy(xpath = "//a[@href=\"https://www.amazon.co.uk/\"]")
    private WebElement firstResult;
    @FindBy(xpath = "//*[@id=\"twotabsearchtextbox\"]")
    private WebElement searchBox;
    @FindBy (xpath = "//*[@id=\"sp-cc-rejectall-link\"]")
    private WebElement rejectMessage;
    @FindBy(xpath = "//*[@id=\"nav-search-submit-button\"]")
    private WebElement searchButton;
    @FindBy(xpath = "//a[contains(@href, \"Java-All-One-Dummies-Doug\")]")
    private WebElement searchedBook;
    @FindBy(xpath = "//*[@id=\"add-to-cart-button\"]")
    private WebElement addToCart;

    public AmazonPage navigateToAmazonViaGoogle(String desiredText) {
        new GooglePage().goToHomepage().insertGoogleText(desiredText).searchAction();
        firstResult.click();
        rejectMessage.click();
        return this;
    }

    public AmazonPage insertAmazonText(String desiredText) {
        searchBox.sendKeys(desiredText);
        return this;
    }

    public AmazonPage searchForBook() {
        searchButton.click();
        return this;
    }

    public AmazonPage addToBasket() {
        searchedBook.click();
        addToCart.isDisplayed();
        addToCart.click();
        return this;
    }

}
