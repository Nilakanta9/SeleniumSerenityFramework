package utilities;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {

    private WebDriverWait wait =
            new WebDriverWait(DriverFactory.getDriver(),
                    Duration.ofSeconds(20));

    public WebElement waitForVisibility(WebElement element) {

        return wait.until(ExpectedConditions.visibilityOf(element));

    }

    public WebElement waitForClickable(WebElement element) {

        return wait.until(ExpectedConditions.elementToBeClickable(element));

    }

}