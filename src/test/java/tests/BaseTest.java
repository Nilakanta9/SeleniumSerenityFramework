package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utilities.ConfigReader;
import utilities.DriverFactory;

public class BaseTest {

	@BeforeMethod

	public void setUp() {

		DriverFactory.initializeDriver(ConfigReader.getProperty("browser"));

		DriverFactory.getDriver().get(ConfigReader.getProperty("url"));

	}

	@AfterMethod

	public void tearDown() {

		DriverFactory.quitDriver();

	}

}