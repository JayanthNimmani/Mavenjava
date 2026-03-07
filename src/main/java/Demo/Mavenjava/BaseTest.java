package Demo.Mavenjava;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utils.DriverFactory;
import utils.ExtentManager;

public class BaseTest {

	protected WebDriver driver;
	protected ExtentReports extent;
	protected ExtentTest test;

	@BeforeSuite
	public void initiateReport() {
		extent = ExtentManager.getInstance();
		test = extent.createTest("Selenium Java Test Report");
	}

	@AfterSuite
	public void flushReport() {
		extent.flush();
	}

	@BeforeMethod
	public void stratup() {
		driver = DriverFactory.initDriver();
		driver.get("https://the-internet.herokuapp.com");
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}