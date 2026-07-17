package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import actions.ElementActions;
import utilities.DriverFactory;

public class HomePage {

    ElementActions actions = new ElementActions();

    public HomePage() {

        PageFactory.initElements(
                DriverFactory.getDriver(), this);

    }

    @FindBy(className = "title")
    private WebElement lblProducts;

    public boolean isHomePageDisplayed() {

        return actions.isDisplayed(lblProducts);

    }

}