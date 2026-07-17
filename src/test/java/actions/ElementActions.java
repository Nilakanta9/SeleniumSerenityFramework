package actions;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.DriverFactory;

public class ElementActions {

    private WebDriverWait wait = new WebDriverWait(
            DriverFactory.getDriver(),
            Duration.ofSeconds(20));

    public void click(WebElement element) {

        wait.until(ExpectedConditions.elementToBeClickable(element));

        element.click();

    }

    public void type(WebElement element, String value) {

        wait.until(ExpectedConditions.visibilityOf(element));

        element.clear();

        element.sendKeys(value);

    }

    public String getText(WebElement element) {

        wait.until(ExpectedConditions.visibilityOf(element));

        return element.getText();

    }

    public boolean isDisplayed(WebElement element) {

        wait.until(ExpectedConditions.visibilityOf(element));

        return element.isDisplayed();

    }

    public void scrollIntoView(WebElement element) {

        JavascriptExecutor js =
                (JavascriptExecutor) DriverFactory.getDriver();

        js.executeScript("arguments[0].scrollIntoView(true);", element);

    }

}