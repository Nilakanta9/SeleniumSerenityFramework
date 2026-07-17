package utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static void initializeDriver(String browser) {

		switch (browser.toLowerCase()) {

		case "chrome":

			WebDriverManager.chromedriver().setup();
			driver.set(new ChromeDriver());
			break;

		case "edge":

			WebDriverManager.edgedriver().setup();
			driver.set(new EdgeDriver());
			break;

		default:

			throw new RuntimeException("Browser Not Supported : " + browser);

		}

		getDriver().manage().window().maximize();

		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	public static WebDriver getDriver() {

		return driver.get();

	}

	public static void quitDriver() {

		if (driver.get() != null) {

			driver.get().quit();

			driver.remove();

		}

	}

}