package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import actions.ElementActions;
import utilities.DriverFactory;

public class LoginPage {

    ElementActions actions = new ElementActions();

    public LoginPage() {

        PageFactory.initElements(
                DriverFactory.getDriver(), this);

    }

    @FindBy(id = "user-name")
    private WebElement txtUsername;

    @FindBy(id = "password")
    private WebElement txtPassword;

    @FindBy(id = "login-button")
    private WebElement btnLogin;

    public void login(String username, String password) {

        actions.type(txtUsername, username);

        actions.type(txtPassword, password);

        actions.click(btnLogin);

    }

}