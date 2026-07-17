package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTest extends BaseTest {

    @Test(description = "Verify successful login")

    public void verifyLogin() {

        LoginPage loginPage = new LoginPage();

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));

        HomePage homePage = new HomePage();

        Assert.assertTrue(homePage.isHomePageDisplayed(),
                "Login Failed");

    }

}